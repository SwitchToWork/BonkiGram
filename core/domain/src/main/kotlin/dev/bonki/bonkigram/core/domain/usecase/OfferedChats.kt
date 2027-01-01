package dev.bonki.bonkigram.core.domain.usecase

import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.domain.model.Chat

/** The [chats] a picker offers ([PickableChats]), each once, in their order, and how they [load]. */
data class OfferedChats(
    val chats: List<Chat> = emptyList(),
    val load: Load = Load(),
) {
    /**
     * How the chats load: [isSearch] while they are what a query found, which comes whole; [isLoading] while a page or
     * the query's results are on their way; [error] a failed search, or in a picker a failed page while it has no
     * chats; [pages] how many pages of the lists were loaded, so a list that shows nothing new of one knows to ask for
     * the next.
     */
    data class Load(
        val isSearch: Boolean = false,
        val isLoading: Boolean = false,
        val error: DomainError? = null,
        val pages: Int = 0,
    )

    override fun toString() = "OfferedChats(chats=${chats.size}, load=$load)"
}
