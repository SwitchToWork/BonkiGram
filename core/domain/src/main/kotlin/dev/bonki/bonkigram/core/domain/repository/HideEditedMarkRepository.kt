package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Hide edited mark (AyuGram's custom marks): while it is on, message bubbles show no "edited" beside the time. Kept on
 * this device, off by default.
 */
interface HideEditedMarkRepository {
    /** Whether the "edited" mark is hidden, then every change. Never fails: unreadable settings read as off. */
    val hidden: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setHidden(hidden: Boolean): Outcome<Unit>
}

/** A [HideEditedMarkRepository] that is always off: the default of code built without the setting (previews, tests). */
object HideEditedMarkOff : HideEditedMarkRepository {
    override val hidden: Flow<Boolean> = flowOf(false)

    override suspend fun setHidden(hidden: Boolean): Outcome<Unit> = Outcome.Success(Unit)
}
