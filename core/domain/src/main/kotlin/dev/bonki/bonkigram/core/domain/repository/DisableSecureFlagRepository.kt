package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * "Disable FLAG_SECURE" (entinyGram's screenshot bypass): while it is on, the window keeps no secure flag for view-once
 * media and protected content, so screenshots and screen recording work there. The app's own lock still sets it. Off
 * by default, kept on this device.
 */
interface DisableSecureFlagRepository {
    /** Whether the window is left capturable, then every change. Never fails: unreadable settings read as off. */
    val enabled: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setEnabled(enabled: Boolean): Outcome<Unit>
}

/** A [DisableSecureFlagRepository] that is always off: the default of code built without the setting. */
object DisableSecureFlagOff : DisableSecureFlagRepository {
    override val enabled: Flow<Boolean> = flowOf(false)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
