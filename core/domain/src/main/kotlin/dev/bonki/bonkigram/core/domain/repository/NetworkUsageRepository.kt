package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.model.NetworkUsage

/**
 * How much data BonkiGram used (Settings → Data and storage → Network usage), as TDLib counts it on this device; it
 * asks Telegram nothing.
 */
interface NetworkUsageRepository {
    /** What every network carried since the statistics were last reset. */
    suspend fun usage(): Outcome<NetworkUsage>

    /** Starts counting anew from now. */
    suspend fun reset(): Outcome<Unit>
}
