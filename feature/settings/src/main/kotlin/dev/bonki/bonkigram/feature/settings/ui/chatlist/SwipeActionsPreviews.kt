package dev.bonki.bonkigram.feature.settings.ui.chatlist

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@BonkiGramPreviews
@Composable
private fun SwipeActionsScreenPreview() {
    BonkiGramPreview {
        SwipeActionsScreen(SwipeActionsPreviewStates.content, onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun SwipeActionsScreenChangedPreview() {
    BonkiGramPreview {
        SwipeActionsScreen(SwipeActionsPreviewStates.changed, onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun SwipeActionsScreenChangesFolderPreview() {
    BonkiGramPreview {
        SwipeActionsScreen(SwipeActionsPreviewStates.changesFolder, onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun SwipeActionsScreenLoadingPreview() {
    BonkiGramPreview {
        SwipeActionsScreen(SwipeActionsPreviewStates.loading, onEvent = {}, onBack = {})
    }
}
