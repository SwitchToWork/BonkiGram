package dev.bonki.bonkigram.feature.settings.ui.websites

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@BonkiGramPreviews
@Composable
private fun ConnectedWebsitesScreenPreview() {
    BonkiGramPreview { ConnectedWebsitesScreen(ConnectedWebsitesPreviewStates.content, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun ConnectedWebsitesScreenBusyPreview() {
    BonkiGramPreview { ConnectedWebsitesScreen(ConnectedWebsitesPreviewStates.busy, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun ConnectedWebsitesScreenDialogPreview() {
    BonkiGramPreview { ConnectedWebsitesScreen(ConnectedWebsitesPreviewStates.dialog, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun ConnectedWebsitesScreenEmptyPreview() {
    BonkiGramPreview { ConnectedWebsitesScreen(ConnectedWebsitesPreviewStates.empty, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun ConnectedWebsitesScreenLoadingPreview() {
    BonkiGramPreview { ConnectedWebsitesScreen(ConnectedWebsitesPreviewStates.loading, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun ConnectedWebsitesScreenErrorPreview() {
    BonkiGramPreview { ConnectedWebsitesScreen(ConnectedWebsitesPreviewStates.error, onEvent = {}, onBack = {}) }
}
