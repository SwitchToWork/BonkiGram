package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Unread chats first (entinyGram): while it is on, the chat list puts every chat with unread messages (or marked as
 * unread) above the rest, each group in TDLib's own order. Kept on this device, off by default.
 */
interface UnreadFirstRepository {
    /** Whether unread chats are listed first, then every change. Never fails: unreadable settings read as off. */
    val unreadFirst: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setUnreadFirst(enabled: Boolean): Outcome<Unit>
}

/** A [UnreadFirstRepository] that is always off: the default of code built without the setting (previews, tests). */
object UnreadFirstOff : UnreadFirstRepository {
    override val unreadFirst: Flow<Boolean> = flowOf(false)

    override suspend fun setUnreadFirst(enabled: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
