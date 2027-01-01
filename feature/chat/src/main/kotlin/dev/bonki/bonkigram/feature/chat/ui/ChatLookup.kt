package dev.bonki.bonkigram.feature.chat.ui

import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.domain.model.Chat

/** The chat, or why it is not there (yet). */
internal sealed interface ChatLookup {
    data object Pending : ChatLookup

    data class Found(
        val chat: Chat,
    ) : ChatLookup

    data class Failed(
        val error: DomainError,
    ) : ChatLookup
}
