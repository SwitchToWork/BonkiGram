package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.domain.model.PrivacyChoice
import dev.bonki.bonkigram.core.domain.model.PrivacySetting
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.SettingsPreviewData

// The previews of a privacy setting's page, one per state.

@BonkiGramPreviews
@Composable
private fun PrivacySettingScreenPreview() {
    BonkiGramPreview { PrivacySettingScreen(state = SettingsPreviewData.privacySetting, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun PrivacySettingScreenSavingPreview() {
    BonkiGramPreview {
        PrivacySettingScreen(
            state = SettingsPreviewData.privacySetting.copy(savingChoice = PrivacyChoice.Nobody),
            onEvent = {},
            onBack = {},
        )
    }
}

@BonkiGramPreviews
@Composable
private fun PrivacySettingScreenPremiumRequiredPreview() {
    BonkiGramPreview { PrivacySettingScreen(state = SettingsPreviewData.voiceMessages, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun PrivacySettingScreenLoadingPreview() {
    BonkiGramPreview {
        PrivacySettingScreen(state = PrivacySettingUiState(PrivacySetting.Calls), onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun PrivacySettingScreenErrorPreview() {
    BonkiGramPreview {
        PrivacySettingScreen(
            state = PrivacySettingUiState(PrivacySetting.Calls, PrivacyRulesState.Failed(DomainError.Network)),
            onEvent = {},
            onBack = {},
        )
    }
}
