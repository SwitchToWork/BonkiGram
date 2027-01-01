package dev.bonki.bonkigram.feature.settings.ui.personal

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@BonkiGramPreviews
@Composable
private fun PersonalChannelScreenPreview() {
    BonkiGramPreview { PersonalChannelScreen(PersonalChannelPreviewStates.content, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun PersonalChannelScreenSavingPreview() {
    BonkiGramPreview { PersonalChannelScreen(PersonalChannelPreviewStates.saving, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun PersonalChannelScreenNoChannelsPreview() {
    BonkiGramPreview { PersonalChannelScreen(PersonalChannelPreviewStates.noChannels, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun PersonalChannelScreenLoadingPreview() {
    BonkiGramPreview { PersonalChannelScreen(PersonalChannelPreviewStates.loading, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun PersonalChannelScreenErrorPreview() {
    BonkiGramPreview { PersonalChannelScreen(PersonalChannelPreviewStates.error, onEvent = {}, onBack = {}) }
}
