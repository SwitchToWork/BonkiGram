package dev.bonki.bonkigram.feature.profile.chatinfo.settings

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.profile.chatinfo.settings.ChatSettingsPreviewData as Data

// The previews of a group's or channel's settings page and its discussion picker, one per state.

@BonkiGramPreviews
@Composable
private fun ChannelSettingsPreview() = Settings(Data.channel)

@BonkiGramPreviews
@Composable
private fun SupergroupSettingsPreview() = Settings(Data.supergroup)

@BonkiGramPreviews
@Composable
private fun BasicGroupSettingsPreview() = Settings(Data.basicGroup)

@BonkiGramPreviews
@Composable
private fun UpgradeDialogPreview() = Settings(Data.upgradeDialog)

@BonkiGramPreviews
@Composable
private fun SavingSettingsPreview() = Settings(Data.saving)

@BonkiGramPreviews
@Composable
private fun SettingsLoadingPreview() = Settings(ChatSettingsUiState.Loading)

@BonkiGramPreviews
@Composable
private fun SettingsErrorPreview() = Settings(Data.error)

@BonkiGramPreviews
@Composable
private fun DiscussionPickerPreview() {
    BonkiGramPreview { DiscussionPickerContent(Data.pickerGroups, onEvent = {}) }
}

@BonkiGramPreviews
@Composable
private fun DiscussionPickerEmptyPreview() {
    BonkiGramPreview { DiscussionPickerContent(Data.pickerEmpty, onEvent = {}) }
}

@Composable
private fun Settings(state: ChatSettingsUiState) {
    BonkiGramPreview { ChatSettingsScreen(state, onEvent = {}, onBack = {}) }
}
