package dev.bonki.bonkigram.feature.settings.ui.privacy.messages

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.PrivacyPreviewStates as States

// The previews of "Who can message me", one per state (loading shows nothing for its first 200 ms, so none).

@BonkiGramPreviews
@Composable
private fun NewChatPrivacyPreview() = Preview(States.newChats)

@BonkiGramPreviews
@Composable
private fun NewChatPrivacyRestrictedPreview() = Preview(States.newChatsRestricted)

@BonkiGramPreviews
@Composable
private fun NewChatPrivacyWithoutPremiumPreview() = Preview(States.newChatsWithoutPremium)

@BonkiGramPreviews
@Composable
private fun NewChatPrivacyPaidPreview() = Preview(States.newChatsPaid)

@BonkiGramPreviews
@Composable
private fun NewChatPrivacySavingPreview() = Preview(States.newChatsSaving)

@BonkiGramPreviews
@Composable
private fun NewChatPrivacyErrorPreview() = Preview(States.newChatsError)

@Composable
private fun Preview(state: NewChatPrivacyUiState) {
    BonkiGramPreview { NewChatPrivacyScreen(state = state, onEvent = {}, onBack = {}) }
}
