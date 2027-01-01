package dev.bonki.bonkigram.feature.settings.ui.lockedchats

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@Composable
private fun LockedChatsPreview(state: LockedChatsUiState) {
    BonkiGramPreview {
        LockedChatsScreen(state, onEvent = {}, onOpenChat = {}, onOpenPasscodeLock = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun LockedChatsScreenPreview() {
    LockedChatsPreview(LockedChatsPreviewStates.content)
}

@BonkiGramPreviews
@Composable
private fun LockedChatsScreenEmptyPreview() {
    LockedChatsPreview(LockedChatsPreviewStates.empty)
}

@BonkiGramPreviews
@Composable
private fun LockedChatsScreenNoPasscodePreview() {
    LockedChatsPreview(LockedChatsUiState.NoPasscode)
}

@BonkiGramPreviews
@Composable
private fun LockedChatsPickerPreview() {
    BonkiGramPreview { LockedChatsPickerContent(LockedChatsPreviewStates.picker, onEvent = {}) }
}
