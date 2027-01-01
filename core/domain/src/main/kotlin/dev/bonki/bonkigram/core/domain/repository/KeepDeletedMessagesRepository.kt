package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow

/**
 * Keep deleted messages (entinyGram FE002): while it is on, a message Telegram deletes stays in the chat, marked
 * deleted, so it can still be read. Kept on this device, off by default.
 */
interface KeepDeletedMessagesRepository {
    /** Whether deleted messages are kept, then every change. Never fails: unreadable settings read as off. */
    val keepDeleted: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setKeepDeleted(keep: Boolean): Outcome<Unit>
}

/**
 * A [KeepDeletedMessagesRepository] that is always off: the default of code built without the setting (previews,
 * tests).
 */
object KeepDeletedMessagesOff : KeepDeletedMessagesRepository {
    override val keepDeleted: Flow<Boolean> = kotlinx.coroutines.flow.flowOf(false)

    override suspend fun setKeepDeleted(keep: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
