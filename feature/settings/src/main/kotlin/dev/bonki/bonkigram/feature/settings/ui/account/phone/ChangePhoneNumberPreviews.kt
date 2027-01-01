package dev.bonki.bonkigram.feature.settings.ui.account.phone

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.ChangePhoneNumberPreviewStates

// The previews of Change number, one per state.

@BonkiGramPreviews
@Composable
private fun ChangePhoneNumberIntroPreview() = Preview(ChangePhoneNumberPreviewStates.intro)

@BonkiGramPreviews
@Composable
private fun ChangePhoneNumberNumberPreview() = Preview(ChangePhoneNumberPreviewStates.number)

@BonkiGramPreviews
@Composable
private fun ChangePhoneNumberOccupiedPreview() = Preview(ChangePhoneNumberPreviewStates.numberOccupied)

@BonkiGramPreviews
@Composable
private fun ChangePhoneNumberSendingPreview() = Preview(ChangePhoneNumberPreviewStates.sending)

@BonkiGramPreviews
@Composable
private fun ChangePhoneNumberCodePreview() = Preview(ChangePhoneNumberPreviewStates.code)

@BonkiGramPreviews
@Composable
private fun ChangePhoneNumberCodeWrongPreview() = Preview(ChangePhoneNumberPreviewStates.codeWrong)

@BonkiGramPreviews
@Composable
private fun ChangePhoneNumberFloodWaitPreview() = Preview(ChangePhoneNumberPreviewStates.floodWait)

@BonkiGramPreviews
@Composable
private fun ChangePhoneNumberDonePreview() = Preview(ChangePhoneNumberPreviewStates.done)

@Composable
private fun Preview(state: ChangePhoneNumberUiState) {
    BonkiGramPreview { ChangePhoneNumberScreen(state = state, onEvent = {}, onBack = {}) }
}
