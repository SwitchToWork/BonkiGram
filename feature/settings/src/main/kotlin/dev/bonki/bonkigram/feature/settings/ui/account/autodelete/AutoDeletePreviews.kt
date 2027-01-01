package dev.bonki.bonkigram.feature.settings.ui.account.autodelete

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.AccountPagePreviewStates as States

// The previews of the auto-delete page, one per state.

@BonkiGramPreviews
@Composable
private fun AutoDeleteLoadingPreview() = AutoDelete(States.autoDeleteLoading)

@BonkiGramPreviews
@Composable
private fun AutoDeleteErrorPreview() = AutoDelete(States.autoDeleteError)

@BonkiGramPreviews
@Composable
private fun AutoDeletePreview() = AutoDelete(States.autoDelete)

@BonkiGramPreviews
@Composable
private fun AutoDeleteOtherPreview() = AutoDelete(States.autoDeleteOther)

@BonkiGramPreviews
@Composable
private fun AutoDeleteSavingPreview() = AutoDelete(States.autoDeleteSaving)

@Composable
private fun AutoDelete(state: AutoDeleteUiState) {
    BonkiGramPreview { AutoDeleteScreen(state = state, onEvent = {}, onBack = {}) }
}
