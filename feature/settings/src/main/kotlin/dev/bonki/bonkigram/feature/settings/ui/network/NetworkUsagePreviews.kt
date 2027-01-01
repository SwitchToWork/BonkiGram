package dev.bonki.bonkigram.feature.settings.ui.network

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.NetworkUsagePreviewStates as States

// The previews of the Network usage page, one per state.

@BonkiGramPreviews
@Composable
private fun NetworkUsagePreview() = Usage(States.wifi)

@BonkiGramPreviews
@Composable
private fun NetworkUsageEmptyPreview() = Usage(States.roaming)

@BonkiGramPreviews
@Composable
private fun NetworkUsageResetDialogPreview() = Usage(States.resetDialog)

@BonkiGramPreviews
@Composable
private fun NetworkUsageResettingPreview() = Usage(States.resetting)

@BonkiGramPreviews
@Composable
private fun NetworkUsageLoadingPreview() = Usage(States.loading)

@BonkiGramPreviews
@Composable
private fun NetworkUsageErrorPreview() = Usage(States.error)

@Composable
private fun Usage(state: NetworkUsageUiState) {
    BonkiGramPreview { NetworkUsageScreen(state, onEvent = {}, onBack = {}) }
}
