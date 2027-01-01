package dev.kyralabs.pingogram.core.domain.repository

import dev.kyralabs.pingogram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Ghost mode, ported from entinyGram (FE001): while it is on, Pingogram stops telling Telegram that the user is
 * reading a chat, is online, or is typing.
 *
 * - **Read receipts**: no `viewMessages` is sent, so a chat stays unread on the other side while it is open here.
 * - **Online**: TDLib's `online` option is forced to false, so contacts never see the user online from this device.
 * - **Typing**: the composer's actions are not sent either ([TypingStatusRepository] stays the per-switch control).
 *
 * Kept on this device, off by default; every part is a local decision, nothing is stored on Telegram's servers.
 */
interface GhostModeRepository {
    /** Whether it is on, then every change. Never fails: a setting that cannot be read counts as off. */
    val ghostMode: Flow<Boolean>

    /** Saves whether it is on; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setGhostMode(enabled: Boolean): Outcome<Unit>
}

/**
 * A [GhostModeRepository] that is always off: the default of code that can be built without the setting (previews,
 * tests). Production binds the DataStore one.
 */
object GhostModeOff : GhostModeRepository {
    override val ghostMode: Flow<Boolean> = flowOf(false)

    override suspend fun setGhostMode(enabled: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
