package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Zalgo filter (entinyGram FE114): while it is on, stacked combining marks (glitch text) are stripped from the text a
 * message is sent with. Kept on this device, off by default.
 */
interface ZalgoFilterRepository {
    /** Whether glitch text is stripped, then every change. Never fails: unreadable settings read as off. */
    val enabled: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setEnabled(enabled: Boolean): Outcome<Unit>
}

/** A [ZalgoFilterRepository] that is always off: the default of code built without the setting (previews, tests). */
object ZalgoFilterOff : ZalgoFilterRepository {
    override val enabled: Flow<Boolean> = flowOf(false)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
