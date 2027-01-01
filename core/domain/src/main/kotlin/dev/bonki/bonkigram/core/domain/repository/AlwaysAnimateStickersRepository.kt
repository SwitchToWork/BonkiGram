package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * "Animate stickers always": while it is on, animated and video stickers play whatever power saving says, which
 * otherwise holds them at their first frame while it is on (and Android's Battery Saver by default). Off by default,
 * kept on this device.
 */
interface AlwaysAnimateStickersRepository {
    /**
     * Whether stickers play even under power saving, then every change. Never fails: unreadable settings read as off.
     */
    val enabled: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setEnabled(enabled: Boolean): Outcome<Unit>
}

/** An [AlwaysAnimateStickersRepository] that is always off: the default of code built without the setting. */
object AlwaysAnimateStickersOff : AlwaysAnimateStickersRepository {
    override val enabled: Flow<Boolean> = flowOf(false)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
