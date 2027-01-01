package dev.bonki.bonkigram.feature.profile.chatinfo

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.profile.chatinfo.preview.ChatInfoPreviewData

@BonkiGramPreviews
@Composable
private fun OwnerRightsScreenPreview() {
    BonkiGramPreview { MemberRightsScreen(ChatInfoPreviewData.ownerRights, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun TransferOwnershipDialogPreview() {
    BonkiGramPreview {
        MemberRightsScreen(
            ChatInfoPreviewData.ownerRights,
            onEvent = {},
            onBack = {},
            transfer = ChatInfoPreviewData.transferDialog,
        )
    }
}

@BonkiGramPreviews
@Composable
private fun TransferWrongPasswordPreview() {
    BonkiGramPreview {
        MemberRightsScreen(
            ChatInfoPreviewData.ownerRights,
            onEvent = {},
            onBack = {},
            transfer = ChatInfoPreviewData.transferWrongPassword,
            transferPassword = remember { TextFieldState("hunter2") },
        )
    }
}

@BonkiGramPreviews
@Composable
private fun TransferringPreview() {
    BonkiGramPreview {
        MemberRightsScreen(
            ChatInfoPreviewData.ownerRights,
            onEvent = {},
            onBack = {},
            transfer = ChatInfoPreviewData.transferring,
            transferPassword = remember { TextFieldState("hunter2") },
        )
    }
}
