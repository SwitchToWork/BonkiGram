package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * "Auto-translate chats" (entinyGram's auto translate all): while it is on, every conversation starts with its
 * translation on, as if the user had turned the translate bar on there. A conversation where the user turns it off
 * stays off. Off by default, kept on this device.
 */
interface AutoTranslateRepository {
    /** Whether chats translate by themselves, then every change. Never fails: unreadable settings read as off. */
    val enabled: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setEnabled(enabled: Boolean): Outcome<Unit>
}

/** An [AutoTranslateRepository] that is always off: the default of code built without the setting. */
object AutoTranslateOff : AutoTranslateRepository {
    override val enabled: Flow<Boolean> = flowOf(false)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
