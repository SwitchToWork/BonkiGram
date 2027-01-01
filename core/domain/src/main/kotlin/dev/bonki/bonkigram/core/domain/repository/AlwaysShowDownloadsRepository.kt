package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * "Always show download": while it is on, the Chats tab's header keeps a Downloads button next to the search button,
 * whether or not a download runs. Off by default, and kept on this device.
 */
interface AlwaysShowDownloadsRepository {
    /**
     * Whether the header's Downloads button always shows, then every change. Never fails: unreadable settings read
     * as off.
     */
    val enabled: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setEnabled(enabled: Boolean): Outcome<Unit>
}

/** An [AlwaysShowDownloadsRepository] that is always off: the default of code built without the setting. */
object AlwaysShowDownloadsOff : AlwaysShowDownloadsRepository {
    override val enabled: Flow<Boolean> = flowOf(false)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
