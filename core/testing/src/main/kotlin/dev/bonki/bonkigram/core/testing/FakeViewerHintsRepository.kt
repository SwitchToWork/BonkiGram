package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.domain.repository.ViewerHintsRepository
import kotlinx.coroutines.flow.MutableStateFlow

/** A [ViewerHintsRepository] in memory. */
class FakeViewerHintsRepository(
    shown: Boolean = false,
) : ViewerHintsRepository {
    override val controlsHintShown = MutableStateFlow(shown)

    override suspend fun setControlsHintShown() {
        controlsHintShown.value = true
    }
}
