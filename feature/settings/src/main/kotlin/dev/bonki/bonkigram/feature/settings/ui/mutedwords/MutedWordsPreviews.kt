package dev.bonki.bonkigram.feature.settings.ui.mutedwords

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@BonkiGramPreviews
@Composable
private fun MutedWordsScreenPreview() {
    BonkiGramPreview { MutedWordsScreen(MutedWordsPreviewStates.words, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun MutedWordsScreenEmptyPreview() {
    BonkiGramPreview { MutedWordsScreen(MutedWordsPreviewStates.empty, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun MutedWordsScreenFullPreview() {
    BonkiGramPreview { MutedWordsScreen(MutedWordsPreviewStates.full, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun MutedWordsScreenLoadingPreview() {
    BonkiGramPreview { MutedWordsScreen(MutedWordsUiState(), onEvent = {}, onBack = {}) }
}
