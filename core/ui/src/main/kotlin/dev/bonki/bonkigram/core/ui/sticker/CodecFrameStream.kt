package dev.bonki.bonkigram.core.ui.sticker

import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaCodecInfo.CodecCapabilities
import android.media.MediaCodecList
import android.media.MediaFormat
import dev.bonki.bonkigram.core.ui.sticker.VideoFramePixels.Picture
import dev.bonki.bonkigram.core.ui.sticker.VideoFramePixels.PlaneBuffer
import java.io.IOException
import java.nio.BufferOverflowException

/**
 * [VideoFrameStream] on the platform's software VP9 decoder ([DECODER]), the only one
 * `docs/adr/0048-animated-content-plays-in-the-chat.md` allows: hardware decoders differ from phone to phone, and a
 * sticker needs none. Synchronous and blocking, on the thread that renders: each frame is queued, then its picture
 * waited for, at most [FRAME_TIMEOUT_US], so a stuck decoder fails the sticker instead of the thread.
 */
internal class CodecFrameStream private constructor(
    width: Int,
    height: Int,
    decoder: String,
) : VideoFrameStream {
    private val codec =
        MediaCodec.createByCodecName(decoder).apply {
            val format = MediaFormat.createVideoFormat(MediaFormat.MIMETYPE_VIDEO_VP9, width, height)
            format.setInteger(MediaFormat.KEY_COLOR_FORMAT, MediaCodecInfo.CodecCapabilities.COLOR_FormatYUV420Flexible)
            configure(format, null, null, 0)
            start()
        }
    private val info = MediaCodec.BufferInfo()

    override fun restart() = codec.flush()

    override fun decode(
        index: Int,
        data: ByteArray,
        read: ((Picture) -> Unit)?,
    ): Boolean =
        try {
            queue(index, data) && picture(index, read)
        } catch (_: IllegalStateException) {
            // MediaCodec.CodecException is one: the decoder broke on this file.
            false
        } catch (_: BufferOverflowException) {
            // A frame larger than the decoder's input buffer: not a sticker it can play.
            false
        }

    override fun close() {
        try {
            codec.stop()
        } catch (_: IllegalStateException) {
            // A decoder that broke cannot stop; it is released all the same.
        }
        codec.release()
    }

    /** Queues frame [index]; false if the decoder takes no input in time. */
    private fun queue(
        index: Int,
        data: ByteArray,
    ): Boolean {
        val input = codec.dequeueInputBuffer(FRAME_TIMEOUT_US)
        if (input >= 0) {
            val buffer = checkNotNull(codec.getInputBuffer(input)) { "no input buffer $input" }
            buffer.clear()
            buffer.put(data)
            // The frame's index stands for its time: the picture that comes out says which frame it is.
            codec.queueInputBuffer(input, 0, data.size, index.toLong(), 0)
        }
        return input >= 0
    }

    /** Waits for frame [index]'s picture, giving back any earlier one, and hands it to [read]. */
    private fun picture(
        index: Int,
        read: ((Picture) -> Unit)?,
    ): Boolean {
        val start = System.nanoTime()
        val deadline = start + FRAME_TIMEOUT_US * NANOS_PER_MICRO
        // A decoder that changes the timestamps it was given (hardware ones do) still hands out its frames in order,
        // one for every frame queued: a picture with another time is taken once the exact one is clearly not coming.
        val patientUntil = start + FRAME_TIMEOUT_US * NANOS_PER_MICRO / 2
        var shown: Boolean? = null
        var late: Int? = null
        while (shown == null && System.nanoTime() < deadline) {
            val output = codec.dequeueOutputBuffer(info, POLL_US)
            if (output >= 0) {
                if (info.presentationTimeUs == index.toLong()) {
                    shown = read == null || readImage(output, read)
                    codec.releaseOutputBuffer(output, false)
                } else if (late == null) {
                    late = output
                } else {
                    codec.releaseOutputBuffer(output, false)
                }
            } else if (late != null && System.nanoTime() >= patientUntil) {
                shown = read == null || readImage(late, read)
                codec.releaseOutputBuffer(late, false)
                late = null
            }
        }
        late?.let { codec.releaseOutputBuffer(it, false) }
        return shown == true
    }

    /** Hands [read] the picture of [output] at its visible size, its crop rectangle, whatever the format said. */
    private fun readImage(
        output: Int,
        read: (Picture) -> Unit,
    ): Boolean {
        val image = codec.getOutputImage(output) ?: return false
        image.use { frame ->
            val crop = frame.cropRect
            val planes =
                frame.planes.mapIndexed { index, plane ->
                    // Chroma planes hold one sample for every two pixels each way.
                    val shift = if (index == 0) 0 else 1
                    val start = (crop.top shr shift) * plane.rowStride + (crop.left shr shift) * plane.pixelStride
                    PlaneBuffer(plane.buffer, plane.rowStride, plane.pixelStride, start)
                }
            read(Picture(crop.width(), crop.height(), planes))
        }
        return true
    }

    companion object {
        const val DECODER = "c2.android.vp9.decoder"

        /** A sticker's side in pixels (512 × 512), the size the VP9 decoder is asked for. */
        private const val STICKER_SIDE = 512
        private const val FRAME_TIMEOUT_US = 500_000L
        private const val POLL_US = 5_000L
        private const val NANOS_PER_MICRO = 1_000L

        /**
         * A decoder for frames of [width] × [height]; null where the platform gives none, as when every instance it
         * allows is in use.
         */
        fun open(
            width: Int,
            height: Int,
        ): CodecFrameStream? {
            val decoder = decoderName() ?: return null
            return try {
                CodecFrameStream(width, height, decoder)
            } catch (_: IOException) {
                null
            } catch (_: IllegalArgumentException) {
                null
            } catch (_: IllegalStateException) {
                // MediaCodec.CodecException is one: the decoder refused the format.
                null
            }
        }

        /**
         * The VP9 decoder this device plays stickers on: the platform's software one ([DECODER]) where it has it, else
         * whatever decoder the device offers for VP9, hardware or not (some ROMs list no software one). Null where it
         * has none.
         */
        internal fun decoderName(): String? {
            val codecs = MediaCodecList(MediaCodecList.REGULAR_CODECS)
            val decoders = codecs.codecInfos.filter { !it.isEncoder }
            val software = decoders.firstOrNull { it.name == DECODER }
            // A decoder that hands its frames out as flexible YUV, which is what this stream reads; one that does not
            // (some hardware ones) would take the file and fail to give a picture.
            val flexible = decoders.firstOrNull(::readsFlexibleYuv)
            val format = MediaFormat.createVideoFormat(MediaFormat.MIMETYPE_VIDEO_VP9, STICKER_SIDE, STICKER_SIDE)
            return software?.name ?: flexible?.name ?: codecs.findDecoderForFormat(format)
        }

        /** Whether [info] decodes VP9 into the flexible YUV pictures [CodecFrameStream] reads. */
        private fun readsFlexibleYuv(info: MediaCodecInfo): Boolean {
            val formats =
                try {
                    info.getCapabilitiesForType(MediaFormat.MIMETYPE_VIDEO_VP9).colorFormats
                } catch (_: IllegalArgumentException) {
                    return false
                }
            return formats.contains(CodecCapabilities.COLOR_FormatYUV420Flexible)
        }

        /**
         * Whether video stickers play here: the device has a VP9 decoder to read them with. Android 8, the app's
         * oldest, gives all this stream needs (`MediaCodec.getOutputImage`, flexible YUV), so no version is turned
         * away: a device without a decoder is the one that shows its stills.
         */
        val available: Boolean by lazy { decoderName() != null }
    }
}
