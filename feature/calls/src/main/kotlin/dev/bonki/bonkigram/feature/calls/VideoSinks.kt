package dev.bonki.bonkigram.feature.calls

import dev.bonki.bonkigram.feature.calls.engine.VideoFrameSink

/** The call screen's sinks for the self-view ([local]) and the other side's video ([remote]); null where none shows. */
internal data class VideoSinks(
    val local: VideoFrameSink? = null,
    val remote: VideoFrameSink? = null,
)
