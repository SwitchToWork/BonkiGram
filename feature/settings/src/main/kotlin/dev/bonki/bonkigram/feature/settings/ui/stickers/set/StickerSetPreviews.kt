package dev.bonki.bonkigram.feature.settings.ui.stickers.set

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.StickerSetSheetPreviewStates

// Previews of the sticker set sheet's content in each of its states.

@BonkiGramPreviews
@Composable
private fun StickerSetContentPreview() {
    BonkiGramPreview {
        StickerSetContent(StickerSetSheetPreviewStates.notAdded, onEvent = {}, onLink = {}, onClose = {})
    }
}

@BonkiGramPreviews
@Composable
private fun StickerSetContentAddedPreview() {
    BonkiGramPreview {
        StickerSetContent(StickerSetSheetPreviewStates.added, onEvent = {}, onLink = {}, onClose = {})
    }
}

@BonkiGramPreviews
@Composable
private fun StickerSetContentAddingPreview() {
    BonkiGramPreview {
        StickerSetContent(StickerSetSheetPreviewStates.adding, onEvent = {}, onLink = {}, onClose = {})
    }
}

@BonkiGramPreviews
@Composable
private fun StickerSetContentNotFoundPreview() {
    BonkiGramPreview {
        StickerSetContent(StickerSetSheetPreviewStates.notFound, onEvent = {}, onLink = {}, onClose = {})
    }
}

@BonkiGramPreviews
@Composable
private fun StickerSetContentLoadingPreview() {
    BonkiGramPreview { StickerSetContent(StickerSetSheetUiState.Loading, onEvent = {}, onLink = {}, onClose = {}) }
}
