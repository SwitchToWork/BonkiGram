package dev.bonki.bonkigram.feature.chat.ui

import dev.bonki.bonkigram.core.domain.model.SenderAction
import dev.bonki.bonkigram.feature.chat.ui.thread.ThreadState
import kotlinx.coroutines.flow.first

internal class ChatSources(
    val chat: ChatLookup,
    val group: ChatGroup,
    val actions: List<SenderAction>,
    /** Null until the chat was first shown. */
    val unreadAfterId: Long?,
    val thread: ThreadState,
)
