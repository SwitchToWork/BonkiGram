package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Chats pinned on this device beyond Telegram's limit (entinyGram's unlimited pinned chats): Telegram refuses a pin
 * with "The maximum number of pinned chats exceeded", so with Local Telegram Premium on the pin is kept here instead
 * and shown pinned at the top of the chat list. Kept on this device, newest first.
 */
interface LocalPinnedChatsRepository {
    /** The chats pinned locally, newest first. Never fails: unreadable settings read as none. */
    val pinned: Flow<List<Long>>

    /** Pins [chatId] first; fails with `DomainError.Unknown` if it cannot be written. */
    suspend fun pin(chatId: Long): Outcome<Unit>

    /** Takes [chatId] off the local pins; fails as [pin] does. */
    suspend fun unpin(chatId: Long): Outcome<Unit>
}

/** A [LocalPinnedChatsRepository] that keeps nothing: the default of code built without the setting. */
object LocalPinnedChatsOff : LocalPinnedChatsRepository {
    override val pinned: Flow<List<Long>> = flowOf(emptyList())

    override suspend fun pin(chatId: Long): Outcome<Unit> = Outcome.Success(Unit)

    override suspend fun unpin(chatId: Long): Outcome<Unit> = Outcome.Success(Unit)
}
