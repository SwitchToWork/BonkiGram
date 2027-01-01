package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Hide online indicator (entinyGram FE068): while it is on, the chat list shows no online dot. Kept on this device,
 * off by default.
 */
interface HideOnlineRepository {
    /** Whether the online indicator is hidden, then every change. Never fails: unreadable settings read as off. */
    val hidden: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setHidden(hidden: Boolean): Outcome<Unit>
}

/** A [HideOnlineRepository] that is always off: the default of code built without the setting (previews, tests). */
object HideOnlineOff : HideOnlineRepository {
    override val hidden: Flow<Boolean> = flowOf(false)

    override suspend fun setHidden(hidden: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
