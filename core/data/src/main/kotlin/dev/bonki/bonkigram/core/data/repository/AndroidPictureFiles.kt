package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.common.Dispatcher
import dev.bonki.bonkigram.core.common.BonkiGramDispatchers.IO
import dev.bonki.bonkigram.core.data.attachment.AndroidMediaProcessor
import dev.bonki.bonkigram.core.data.attachment.MediaProcessor
import dev.bonki.bonkigram.core.domain.repository.PictureFiles
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject

/** [PictureFiles] on Android's decoder: the bounds of the image in the file, read on [io] without decoding it. */
class AndroidPictureFiles internal constructor(
    private val media: MediaProcessor,
    private val io: CoroutineDispatcher,
) : PictureFiles {
    @Inject
    constructor(
        @Dispatcher(IO) io: CoroutineDispatcher,
    ) : this(AndroidMediaProcessor(), io)

    override suspend fun isPicture(path: String): Boolean = withContext(io) { media.imageInfo(File(path)) != null }
}
