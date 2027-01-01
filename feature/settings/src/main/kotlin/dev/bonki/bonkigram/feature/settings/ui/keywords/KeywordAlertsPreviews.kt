package dev.bonki.bonkigram.feature.settings.ui.keywords

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import kotlinx.collections.immutable.persistentSetOf

@BonkiGramPreviews
@Composable
private fun KeywordAlertsScreenPreview() {
    BonkiGramPreview { KeywordAlertsScreen(KeywordAlertsPreviewStates.words, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun KeywordAlertsScreenEmptyPreview() {
    BonkiGramPreview { KeywordAlertsScreen(KeywordAlertsPreviewStates.empty, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun KeywordAlertsScreenFullPreview() {
    BonkiGramPreview { KeywordAlertsScreen(KeywordAlertsPreviewStates.full, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun KeywordAlertsScreenLoadingPreview() {
    BonkiGramPreview { KeywordAlertsScreen(KeywordAlertsUiState(), onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun KeywordFoldersPreview() {
    BonkiGramPreview {
        KeywordFoldersContent(KeywordAlertsPreviewStates.words, persistentSetOf(1), onEvent = {})
    }
}
