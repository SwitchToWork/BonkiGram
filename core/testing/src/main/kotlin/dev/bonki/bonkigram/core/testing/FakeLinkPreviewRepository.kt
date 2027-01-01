package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.model.FormattedText
import dev.bonki.bonkigram.core.domain.model.LinkPreview
import dev.bonki.bonkigram.core.domain.model.LinkPreviewOptions
import dev.bonki.bonkigram.core.domain.repository.LinkPreviewRepository
import kotlinx.coroutines.CompletableDeferred

/**
 * A [LinkPreviewRepository] for tests: a text's first link is its first word that starts with "http", its preview
 * the one in [previews] for that link (none for a link not in it), or [failure]. The texts asked about are in
 * [asked]; while [gate] is set an answer waits for it, and a request cancelled meanwhile is counted in [cancelled].
 */
class FakeLinkPreviewRepository : LinkPreviewRepository {
    val previews = mutableMapOf<String, LinkPreview>()
    val asked = mutableListOf<String>()
    var failure: DomainError? = null
    var gate: CompletableDeferred<Unit>? = null
    var cancelled = 0

    override suspend fun firstLink(text: FormattedText): String? =
        text.text.split(Regex("\\s+")).firstOrNull { it.startsWith("http") }

    override suspend fun preview(
        chatId: Long,
        text: FormattedText,
        options: LinkPreviewOptions?,
    ): Outcome<LinkPreview?> {
        asked += text.text
        try {
            gate?.await()
        } catch (stopped: kotlinx.coroutines.CancellationException) {
            cancelled++
            throw stopped
        }
        return failure?.let { Outcome.Failure(it) } ?: Outcome.Success(previews[firstLink(text)])
    }
}
