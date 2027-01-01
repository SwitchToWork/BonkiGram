package dev.bonki.bonkigram.core.notifications

import androidx.core.app.NotificationManagerCompat
import dev.bonki.bonkigram.core.domain.model.ChatType
import dev.bonki.bonkigram.core.domain.model.NotificationGroupType
import dev.bonki.bonkigram.core.domain.model.NotificationScope
import dev.bonki.bonkigram.core.domain.model.notificationScope
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class BonkiGramChannelTest {
    @Test
    fun `private and secret chats share the private channel`() {
        assertEquals(
            BonkiGramChannel.PrivateChats,
            BonkiGramChannel.of(NotificationGroupType.Messages, ChatType.Private(1)),
        )
        assertEquals(
            BonkiGramChannel.PrivateChats,
            BonkiGramChannel.of(NotificationGroupType.SecretChat, ChatType.Secret(secretChatId = 2, userId = 1)),
        )
    }

    @Test
    fun `groups and channels have their own channels, mentions too`() {
        assertEquals(
            BonkiGramChannel.Groups,
            BonkiGramChannel.of(NotificationGroupType.Messages, ChatType.BasicGroup(3)),
        )
        assertEquals(
            BonkiGramChannel.Groups,
            BonkiGramChannel.of(NotificationGroupType.Mentions, ChatType.Supergroup(4, isChannel = false)),
        )
        assertEquals(
            BonkiGramChannel.Channels,
            BonkiGramChannel.of(NotificationGroupType.Messages, ChatType.Supergroup(5, isChannel = true)),
        )
    }

    @Test
    fun `calls go to the calls channel whatever the chat, unknown chats to other`() {
        assertEquals(BonkiGramChannel.Calls, BonkiGramChannel.of(NotificationGroupType.Calls, ChatType.Private(1)))
        assertEquals(BonkiGramChannel.Other, BonkiGramChannel.of(NotificationGroupType.Messages, chatType = null))
    }

    @Test
    fun `channel ids are unique and never mention Telegram`() {
        val ids = BonkiGramChannel.entries.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.none { it.contains("telegram", ignoreCase = true) })
    }

    @Test
    fun `transfers have a quiet channel of their own, without badge`() {
        val transfers = BonkiGramChannel.Transfers

        assertEquals("transfers", transfers.id)
        assertEquals(NotificationManagerCompat.IMPORTANCE_LOW, transfers.importance)
        assertFalse(transfers.showBadge)
    }

    @Test
    fun `a scope's channel is the one its chats' messages go to`() {
        val types =
            listOf(
                ChatType.Private(1),
                ChatType.Secret(secretChatId = 2, userId = 1),
                ChatType.BasicGroup(3),
                ChatType.Supergroup(4, isChannel = false),
                ChatType.Supergroup(5, isChannel = true),
            )

        for (type in types) {
            assertEquals(
                BonkiGramChannel.of(NotificationGroupType.Messages, type),
                BonkiGramChannel.of(type.notificationScope),
            )
        }
        assertEquals(
            NotificationScope.entries.size,
            NotificationScope.entries
                .map { BonkiGramChannel.of(it) }
                .toSet()
                .size,
        )
    }
}
