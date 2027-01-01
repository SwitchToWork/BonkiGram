package dev.bonki.bonkigram.feature.settings.ui.focus

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@BonkiGramPreviews
@Composable
private fun FocusScreenPreview() {
    BonkiGramPreview { FocusScreen(FocusPreviewStates.content, onEvent = {}, onOpenProfile = { _, _ -> }, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun FocusScreenEmptyPreview() {
    BonkiGramPreview { FocusScreen(FocusPreviewStates.empty, onEvent = {}, onOpenProfile = { _, _ -> }, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun FocusScreenLoadingPreview() {
    BonkiGramPreview { FocusScreen(FocusUiState(), onEvent = {}, onOpenProfile = { _, _ -> }, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun FocusEditScreenPreview() {
    BonkiGramPreview { FocusEditScreen(FocusPreviewStates.editing, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun FocusEditScreenNewPreview() {
    BonkiGramPreview { FocusEditScreen(FocusPreviewStates.newByHand, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun FocusEditScreenDeletePreview() {
    BonkiGramPreview { FocusEditScreen(FocusPreviewStates.askDelete, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun FocusEditScreenLoadingPreview() {
    BonkiGramPreview { FocusEditScreen(FocusEditUiState(), onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun FocusChatPickerPreview() {
    BonkiGramPreview { FocusChatPickerContent(FocusPreviewStates.chatPicker, onEvent = {}) }
}
