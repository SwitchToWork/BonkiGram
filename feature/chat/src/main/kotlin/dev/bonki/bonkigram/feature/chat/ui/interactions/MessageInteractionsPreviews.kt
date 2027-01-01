package dev.bonki.bonkigram.feature.chat.ui.interactions

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.chat.ui.MessageActionsBottomSheet
import dev.bonki.bonkigram.feature.chat.ui.preview.InteractionsPreviewData

// Previews of the sheet of who saw a message and who reacted to it, a state each, and of the actions that open it.

@BonkiGramPreviews
@Composable
private fun SeenByPreview() {
    BonkiGramPreview { MessageInteractionsContent(InteractionsPreviewData.seen, onEvent = {}) }
}

@BonkiGramPreviews
@Composable
private fun AllReactionsPreview() {
    BonkiGramPreview { MessageInteractionsContent(InteractionsPreviewData.allReactions, onEvent = {}) }
}

@BonkiGramPreviews
@Composable
private fun AdminReactionsPreview() {
    BonkiGramPreview { MessageInteractionsContent(InteractionsPreviewData.adminReactions, onEvent = {}) }
}

@BonkiGramPreviews
@Composable
private fun RemoveReactionsDialogPreview() {
    BonkiGramPreview { RemoveReactionsDialog(InteractionsPreviewData.removeAll, onEvent = {}) }
}

@BonkiGramPreviews
@Composable
private fun OneReactionPreview() {
    BonkiGramPreview { MessageInteractionsContent(InteractionsPreviewData.oneReaction, onEvent = {}) }
}

@BonkiGramPreviews
@Composable
private fun InteractionsLoadingPreview() {
    BonkiGramPreview { MessageInteractionsContent(InteractionsPreviewData.loading, onEvent = {}) }
}

@BonkiGramPreviews
@Composable
private fun InteractionsEmptyPreview() {
    BonkiGramPreview { MessageInteractionsContent(InteractionsPreviewData.empty, onEvent = {}) }
}

@BonkiGramPreviews
@Composable
private fun InteractionsErrorPreview() {
    BonkiGramPreview { MessageInteractionsContent(InteractionsPreviewData.error, onEvent = {}) }
}

/** A group message's actions, "Seen by" and "Reactions" first. */
@BonkiGramPreviews
@Composable
private fun GroupMessageActionsPreview() {
    BonkiGramPreview {
        val actions = InteractionsPreviewData.groupActionsSheet.messageActions
        if (actions != null) MessageActionsBottomSheet(actions, onEvent = {})
    }
}
