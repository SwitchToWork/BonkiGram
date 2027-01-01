package dev.bonki.bonkigram.core.testing

import androidx.compose.runtime.ShouldPauseCallback
import dev.bonki.bonkigram.core.ui.navigation.OverlaySlices

/**
 * Slices that never stop: an overlay's content is composed whole in its first slice, in the same frame on every
 * machine, where the app's own slices end by the clock.
 */
object WholeSlices : OverlaySlices {
    override fun slice() = ShouldPauseCallback { false }
}
