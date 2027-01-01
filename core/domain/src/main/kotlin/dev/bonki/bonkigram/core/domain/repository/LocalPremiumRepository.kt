package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Local Telegram Premium (AyuGram, entinyGram E047): while it is on, the account counts as a Telegram Premium one on
 * this device — its user shows as premium and the device holds the premium account limit. Telegram's own limits stay
 * Telegram's: only what the client decides is unlocked. Kept on this device, off by default.
 */
interface LocalPremiumRepository {
    /**
     * Whether the account counts as premium locally, then every change. Never fails: unreadable settings read as
     * off.
     */
    val enabled: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setEnabled(enabled: Boolean): Outcome<Unit>
}

/** A [LocalPremiumRepository] that is always off: the default of code built without the setting (previews, tests). */
object LocalPremiumOff : LocalPremiumRepository {
    override val enabled: Flow<Boolean> = flowOf(false)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
