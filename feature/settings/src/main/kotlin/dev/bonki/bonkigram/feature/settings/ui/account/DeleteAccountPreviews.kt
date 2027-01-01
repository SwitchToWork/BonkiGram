package dev.bonki.bonkigram.feature.settings.ui.account

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.DeleteAccountPreviewStates

// The previews of the Delete account page, one per state.

@BonkiGramPreviews
@Composable
private fun DeleteAccountScreenPreview() {
    BonkiGramPreview { DeleteAccountScreen(state = DeleteAccountPreviewStates.withPassword, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun DeleteAccountScreenWithoutPasswordPreview() {
    BonkiGramPreview {
        DeleteAccountScreen(state = DeleteAccountPreviewStates.withoutPassword, onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun DeleteAccountScreenDeletingPreview() {
    BonkiGramPreview { DeleteAccountScreen(state = DeleteAccountPreviewStates.deleting, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun DeleteAccountScreenConfirmingPreview() {
    BonkiGramPreview { DeleteAccountScreen(state = DeleteAccountPreviewStates.confirming, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun DeleteAccountScreenWrongPasswordPreview() {
    BonkiGramPreview {
        DeleteAccountScreen(state = DeleteAccountPreviewStates.wrongPassword, onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun DeleteAccountScreenFloodWaitPreview() {
    BonkiGramPreview { DeleteAccountScreen(state = DeleteAccountPreviewStates.floodWait, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun DeleteAccountScreenLoadingPreview() {
    BonkiGramPreview { DeleteAccountScreen(state = DeleteAccountUiState.Loading, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun DeleteAccountScreenErrorPreview() {
    BonkiGramPreview {
        DeleteAccountScreen(state = DeleteAccountUiState.Error(DomainError.Network), onEvent = {}, onBack = {})
    }
}

@Preview(name = "Expanded", widthDp = 840, heightDp = 891)
@Composable
private fun DeleteAccountScreenExpandedPreview() {
    BonkiGramPreview { DeleteAccountScreen(state = DeleteAccountPreviewStates.withPassword, onEvent = {}, onBack = {}) }
}
