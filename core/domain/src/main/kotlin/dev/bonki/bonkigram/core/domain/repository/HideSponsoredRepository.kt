package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Hide sponsored messages (entinyGram FE012, the ad block): while it is on, no sponsored message is shown in a chat.
 * Kept on this device, off by default.
 */
interface HideSponsoredRepository {
    /** Whether sponsored messages are hidden, then every change. Never fails: unreadable settings read as off. */
    val hidden: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setHidden(hidden: Boolean): Outcome<Unit>
}

/** A [HideSponsoredRepository] that is always off: the default of code built without the setting (previews, tests). */
object HideSponsoredOff : HideSponsoredRepository {
    override val hidden: Flow<Boolean> = flowOf(false)

    override suspend fun setHidden(hidden: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
