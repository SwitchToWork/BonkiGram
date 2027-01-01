package dev.bonki.bonkigram.feature.chat.ui

import dev.bonki.bonkigram.core.ui.text.UiText
import dev.bonki.bonkigram.feature.chat.ui.preview.ChatPreviewData
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class FrameKindTest {
    private val shout =
        ChatPreviewData
            .bubble(1, "SHIP!", "9:41 PM", sender = UiText.Plain("Meera"), senderId = 2, groupChat = true)
            .copy(isShout = true)

    @Test
    fun `a shouted word shows without a bubble while shouts are on`() {
        assertEquals(FrameKind.Shout, frameKindOf(shout, shouts = true))
    }

    @Test
    fun `with shouts off a shouted word sits in its bubble as other text does`() {
        assertEquals(FrameKind.Padded, frameKindOf(shout, shouts = false))
    }
}
