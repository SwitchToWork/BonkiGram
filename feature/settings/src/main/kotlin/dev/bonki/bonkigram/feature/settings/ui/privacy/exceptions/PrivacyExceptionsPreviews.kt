package dev.bonki.bonkigram.feature.settings.ui.privacy.exceptions

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.domain.model.PrivacyExceptionSide
import dev.bonki.bonkigram.core.domain.model.PrivacySetting
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.PrivacyPreviewStates as States

// The previews of a privacy setting's exceptions, one per state (loading shows nothing for its first 200 ms, so none).

@BonkiGramPreviews
@Composable
private fun PrivacyExceptionsPreview() = Preview(States.exceptions)

@BonkiGramPreviews
@Composable
private fun PrivacyExceptionsEmptyPreview() = Preview(States.exceptionsEmpty, PrivacyExceptionSide.Always)

@BonkiGramPreviews
@Composable
private fun PrivacyExceptionsSavingPreview() = Preview(States.exceptionsSaving)

@BonkiGramPreviews
@Composable
private fun PrivacyExceptionsErrorPreview() = Preview(States.exceptionsError)

@BonkiGramPreviews
@Composable
private fun PrivacyExceptionsPickerPreview() {
    BonkiGramPreview { PrivacyExceptionsPickerContent(States.exceptionsPicker, onEvent = {}) }
}

@Composable
private fun Preview(
    state: PrivacyExceptionsUiState,
    side: PrivacyExceptionSide = PrivacyExceptionSide.Never,
) {
    BonkiGramPreview {
        PrivacyExceptionsScreen(PrivacySetting.LastSeen, side, state, onEvent = {}, onBack = {})
    }
}
