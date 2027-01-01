package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.tdlib.TdResult
import dev.bonki.bonkigram.core.testing.FakeLinkPreviewSettingsRepository
import dev.bonki.bonkigram.core.testing.FakeTdlibClient
import dev.bonki.bonkigram.core.testing.TdApiFixtures.message
import dev.bonki.bonkigram.core.testing.TdApiFixtures.messages
import dev.bonki.bonkigram.core.testing.TdApiFixtures.pendingState
import dev.bonki.bonkigram.core.testing.TdApiFixtures.updateMessageSendSucceeded
import dev.bonki.bonkigram.core.testing.TdApiFixtures.updateNewMessage
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.drinkless.tdlib.TdApi
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

/** The list key of a message that was being sent: it stays what it was, so the conversation keeps its row. */
class TdlibMessageRepositorySentKeyTest {
    private val client = FakeTdlibClient()

    @Test
    fun `a sent message keeps the list key of its temporary one`() =
        runTest {
            val repository =
                TdlibMessageRepository(
                    client,
                    backgroundScope,
                    SecretChatLinkPreviews(client, FakeLinkPreviewSettingsRepository()),
                )
            client.on(TdApi.GetChatHistory::class, TdResult.Success(messages(message(id = 5))))
            repository.loadOlder(CHAT)
            client.emit(updateNewMessage(message(id = 1_001, isOutgoing = true, sendingState = pendingState())))

            client.emit(updateMessageSendSucceeded(message(id = 6, isOutgoing = true), oldMessageId = 1_001))

            val loaded = repository.history(CHAT).first().messages
            assertEquals(listOf(6L, 5L), loaded.map { it.id })
            assertEquals(listOf(1_001L, 5L), loaded.map { it.keyId })
        }

    @Test
    fun `a message confirmed while an older page loads keeps its list key`() =
        runTest {
            val repository =
                TdlibMessageRepository(
                    client,
                    backgroundScope,
                    SecretChatLinkPreviews(client, FakeLinkPreviewSettingsRepository()),
                )
            client.on(TdApi.GetChatHistory::class, TdResult.Success(messages(message(id = 5))))
            repository.loadOlder(CHAT)
            client.emit(updateNewMessage(message(id = 1_001, isOutgoing = true, sendingState = pendingState())))
            val requested = CompletableDeferred<Unit>()
            val page = CompletableDeferred<TdResult<TdApi.Messages>>()
            client.on(TdApi.GetChatHistory::class) {
                requested.complete(Unit)
                page.await()
            }
            val loading = async { repository.loadOlder(CHAT) }
            requested.await()

            client.emit(updateMessageSendSucceeded(message(id = 6, isOutgoing = true), oldMessageId = 1_001))
            page.complete(TdResult.Success(messages(message(id = 4))))
            loading.await()

            val loaded = repository.history(CHAT).first().messages
            assertEquals(listOf(6L, 5L, 4L), loaded.map { it.id })
            assertEquals(listOf(1_001L, 5L, 4L), loaded.map { it.keyId })
        }

    private companion object {
        const val CHAT = 100L
    }
}
