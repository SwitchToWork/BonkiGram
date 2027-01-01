package dev.bonki.bonkigram.feature.settings.ui.reactions

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@BonkiGramPreviews
@Composable
private fun QuickReactionScreenPreview() {
    BonkiGramPreview {
        QuickReactionScreen(QuickReactionPreviewStates.content, onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun QuickReactionScreenCustomEmojiPreview() {
    BonkiGramPreview {
        QuickReactionScreen(QuickReactionPreviewStates.customEmoji, onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun QuickReactionScreenLoadingPreview() {
    BonkiGramPreview {
        QuickReactionScreen(QuickReactionPreviewStates.loading, onEvent = {}, onBack = {})
    }
}
