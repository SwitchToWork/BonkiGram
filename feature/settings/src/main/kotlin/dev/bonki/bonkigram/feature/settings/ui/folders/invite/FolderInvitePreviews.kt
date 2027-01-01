package dev.bonki.bonkigram.feature.settings.ui.folders.invite

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.FolderInvitePreviewStates

// The shared folder sheet's content in each of its states, without the sheet's window.

@Composable
private fun Preview(state: FolderInviteUiState) {
    BonkiGramPreview { FolderInviteContent(state = state, onEvent = {}, onCancel = {}) }
}

@BonkiGramPreviews
@Composable
private fun FolderInviteNewFolderPreview() = Preview(FolderInvitePreviewStates.newFolder)

@BonkiGramPreviews
@Composable
private fun FolderInviteNewChatsPreview() = Preview(FolderInvitePreviewStates.newChats)

@BonkiGramPreviews
@Composable
private fun FolderInviteAddedPreview() = Preview(FolderInvitePreviewStates.added)

@BonkiGramPreviews
@Composable
private fun FolderInviteAddingPreview() = Preview(FolderInvitePreviewStates.adding)

@BonkiGramPreviews
@Composable
private fun FolderInviteFailedPreview() = Preview(FolderInvitePreviewStates.offline)

@BonkiGramPreviews
@Composable
private fun FolderInviteLoadingPreview() = Preview(FolderInviteUiState.Loading)
