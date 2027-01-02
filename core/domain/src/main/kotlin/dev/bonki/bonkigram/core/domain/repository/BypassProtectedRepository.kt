package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * "Protected chats" (entinyGram's protected chats bypass): while it is on, a message Telegram marks as protected (a
 * channel with "Restrict saving content", a private chat with it on) is treated as saveable, forwardable and
 * copyable — the app offers those actions instead of hiding them. Telegram's servers may still refuse a forward of
 * protected content; copying the text and saving the files work where the device has them. Off by default.
 */
interface BypassProtectedRepository {
    /** Whether protected content is treated as saveable, then every change. Never fails: unreadable reads as off. */
    val enabled: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setEnabled(enabled: Boolean): Outcome<Unit>
}

/** A [BypassProtectedRepository] that is always off: the default of code built without the setting. */
object BypassProtectedOff : BypassProtectedRepository {
    override val enabled: Flow<Boolean> = flowOf(false)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
