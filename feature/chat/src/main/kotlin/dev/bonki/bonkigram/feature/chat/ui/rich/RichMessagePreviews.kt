package dev.bonki.bonkigram.feature.chat.ui.rich

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.chat.ui.ChatScreen
import dev.bonki.bonkigram.feature.chat.ui.content.rememberSampleMinithumbnail
import dev.bonki.bonkigram.feature.chat.ui.preview.RichPreviewData

// A channel's rich message with its sections closed, opened, and with only its start sent.
@BonkiGramPreviews
@Composable
private fun RichMessageCollapsedPreview() {
    BonkiGramPreview {
        ChatScreen(state = RichPreviewData.collapsed(rememberSampleMinithumbnail()), onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun RichMessageExpandedPreview() {
    BonkiGramPreview {
        ChatScreen(state = RichPreviewData.expanded(rememberSampleMinithumbnail()), onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun RichMessagePartialPreview() {
    BonkiGramPreview {
        ChatScreen(state = RichPreviewData.partial(rememberSampleMinithumbnail()), onEvent = {}, onBack = {})
    }
}
