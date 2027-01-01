package dev.bonki.bonkigram.feature.profile.chatinfo.actions

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@BonkiGramPreviews
@Composable
private fun RecentActionsScreenPreview() {
    BonkiGramPreview { RecentActionsScreen(RecentActionsPreviewData.content, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun RecentActionsFilteringPreview() {
    BonkiGramPreview { RecentActionsScreen(RecentActionsPreviewData.filtering, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun RecentActionsPageErrorPreview() {
    BonkiGramPreview { RecentActionsScreen(RecentActionsPreviewData.pageError, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun RecentActionsEmptyPreview() {
    BonkiGramPreview { RecentActionsScreen(RecentActionsPreviewData.empty, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun RecentActionsErrorPreview() {
    BonkiGramPreview { RecentActionsScreen(RecentActionsPreviewData.error, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun RecentActionsLoadingPreview() {
    BonkiGramPreview { RecentActionsScreen(RecentActionsUiState.Loading, onEvent = {}, onBack = {}) }
}
