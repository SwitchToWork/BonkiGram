package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Sign-up privacy (entinyGram FE009, E417): while it is on, registering a new number asks Telegram not to tell the
 * people who have that number in their contacts that the user joined. Off by default, kept on this device.
 */
interface SignUpPrivacyRepository {
    /**
     * Whether registration asks Telegram not to notify contacts, then every change. Never fails: unreadable reads
     * off.
     */
    val enabled: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setEnabled(enabled: Boolean): Outcome<Unit>
}

/** A [SignUpPrivacyRepository] that is always off: the default of code built without the setting (previews, tests). */
object SignUpPrivacyOff : SignUpPrivacyRepository {
    override val enabled: Flow<Boolean> = flowOf(false)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
