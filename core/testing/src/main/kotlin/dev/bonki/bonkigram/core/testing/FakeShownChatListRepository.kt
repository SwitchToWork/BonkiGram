package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.domain.model.ChatListType
import dev.bonki.bonkigram.core.domain.repository.ShownChatListRepository
import kotlinx.coroutines.flow.MutableStateFlow

/** [ShownChatListRepository] for tests: [shown] is the list shown, the main list at first. */
class FakeShownChatListRepository : ShownChatListRepository {
    override val shown = MutableStateFlow<ChatListType>(ChatListType.Main)

    override fun show(list: ChatListType) {
        shown.value = list
    }
}
