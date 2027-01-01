package dev.bonki.bonkigram.feature.settings.ui.shownfirst

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@Composable
private fun ChatsShownFirstPreview(state: ChatsShownFirstUiState) {
    BonkiGramPreview { ChatsShownFirstScreen(state, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun ChatsShownFirstScreenPreview() {
    ChatsShownFirstPreview(ChatsShownFirstPreviewStates.content)
}

@BonkiGramPreviews
@Composable
private fun ChatsShownFirstScreenEmptyPreview() {
    ChatsShownFirstPreview(ChatsShownFirstPreviewStates.empty)
}

@BonkiGramPreviews
@Composable
private fun ChatsShownFirstPickerPreview() {
    BonkiGramPreview { ShownFirstPickerContent(ChatsShownFirstPreviewStates.picker, onEvent = {}) }
}
