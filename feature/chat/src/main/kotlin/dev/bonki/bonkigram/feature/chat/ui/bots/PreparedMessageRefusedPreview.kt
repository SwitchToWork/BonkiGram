package dev.bonki.bonkigram.feature.chat.ui.bots

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.chat.ui.preview.PreparedMessagePreviewData

/** The prepared message's sheet after a Send its group's slow mode refused. */
@BonkiGramPreviews
@Composable
private fun PreparedRefusedPreview() {
    BonkiGramPreview {
        Column {
            PreparedMessageContent(
                PreparedMessagePreviewData.refused,
                remember { TextFieldState() },
                onEvent = {},
                onSend = {},
            )
        }
    }
}
