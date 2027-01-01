package dev.bonki.bonkigram.feature.chat.ui

import dev.bonki.bonkigram.core.domain.model.ChatMemberStatus
import dev.bonki.bonkigram.core.domain.model.ChatPermissions
import dev.bonki.bonkigram.feature.chat.ui.ChatFixtures.basicGroup
import dev.bonki.bonkigram.feature.chat.ui.ChatFixtures.chat
import dev.bonki.bonkigram.feature.chat.ui.ChatFixtures.supergroup
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

/** Whether a chat lets the user's texts carry link previews, given their membership of its [ChatGroup]. */
class ChatGroupTest {
    private val noPreviews = ChatPermissions(canSendBasicMessages = true, canAddLinkPreviews = false)
    private val restricted =
        ChatMemberStatus.Restricted(isMember = true, canSendBasicMessages = true, canAddLinkPreviews = false)

    @Test
    fun `a chat's permissions decide without a group`() {
        assertTrue(canAddLinkPreviews(chat(), ChatGroup()))
        assertFalse(canAddLinkPreviews(chat(permissions = noPreviews), ChatGroup()))
    }

    @Test
    fun `a member restricted in a basic group or supergroup may not add previews`() {
        assertFalse(canAddLinkPreviews(chat(), ChatGroup(basicGroup = basicGroup(2, restricted))))
        assertFalse(
            canAddLinkPreviews(chat(), ChatGroup(supergroup = supergroup(2, isChannel = false, status = restricted))),
        )
    }
}
