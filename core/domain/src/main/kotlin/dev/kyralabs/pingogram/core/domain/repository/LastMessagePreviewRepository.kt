package dev.kyralabs.pingogram.core.domain.repository

import dev.kyralabs.pingogram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow

/**
 * Hide the last message preview in the chat list (entinyGram FE014): while it is on, every row says nothing of the
 * message it last holds, only who it is from. Kept on this device, off by default.
 */
interface LastMessagePreviewRepository {
    /** Whether previews are hidden, then every change. Never fails: unreadable settings read as shown. */
    val hidden: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setHidden(hidden: Boolean): Outcome<Unit>
}
