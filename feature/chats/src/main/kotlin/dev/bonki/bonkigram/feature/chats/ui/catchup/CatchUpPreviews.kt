package dev.bonki.bonkigram.feature.chats.ui.catchup

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

// Catch-up's states (CatchUpScreen), each in the previews' themes and sizes.

@BonkiGramPreviews
@Composable
private fun CatchUpCardsPreview() {
    BonkiGramPreview { CatchUpScreen(CatchUpPreviewData.cards, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun CatchUpReplyingPreview() {
    BonkiGramPreview { CatchUpScreen(CatchUpPreviewData.replying, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun CatchUpDonePreview() {
    BonkiGramPreview { CatchUpScreen(CatchUpPreviewData.done, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun CatchUpEmptyPreview() {
    BonkiGramPreview { CatchUpScreen(CatchUpUiState(CatchUpStage.Empty), onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun CatchUpDoneHolidaysPreview() {
    BonkiGramPreview { CatchUpScreen(CatchUpPreviewData.done.copy(isHolidays = true), onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun CatchUpEmptyHolidaysPreview() {
    BonkiGramPreview {
        CatchUpScreen(CatchUpUiState(CatchUpStage.Empty, isHolidays = true), onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun CatchUpLoadingPreview() {
    BonkiGramPreview { CatchUpScreen(CatchUpUiState(), onEvent = {}, onBack = {}) }
}
