package dev.bonki.bonkigram.feature.settings.ui.stickers.create

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import dev.bonki.bonkigram.core.domain.model.EmojiCategory
import dev.bonki.bonkigram.core.domain.model.EmojiGroup
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import kotlinx.collections.immutable.persistentListOf

/** Sample states of making a sticker set, for previews and goldens. */
internal object NewStickerSetPreviewData {
    val name =
        NewStickerSetUiState(title = "Office cats", name = "officecats_kl", nameCheck = NameCheck.Available)

    val taken = name.copy(name = "officecats", nameCheck = NameCheck.Occupied)

    val stickers =
        name.copy(
            step = NewStickerSetStep.Stickers,
            stickers =
                persistentListOf(
                    StickerTile("/none/1.webp", "😺"),
                    StickerTile("/none/2.webp", "😴"),
                    StickerTile("/none/3.webp", "😂"),
                    StickerTile("/none/4.webp", "❤"),
                    StickerTile("/none/5.webp", "👍"),
                ),
        )

    val published = stickers.copy(step = NewStickerSetStep.Published, published = 42)

    val emoji =
        persistentListOf(
            EmojiGroup(
                EmojiCategory.SmileysAndEmotion,
                persistentListOf("😀", "😂", "🙂", "😺", "😴", "❤", "👍", "🎉"),
            ),
            EmojiGroup(EmojiCategory.AnimalsAndNature, persistentListOf("🐱", "🐶", "🐝", "🌻")),
        )
}

internal class NewStickerSetStates : PreviewParameterProvider<NewStickerSetUiState> {
    override val values =
        sequenceOf(
            NewStickerSetPreviewData.name,
            NewStickerSetPreviewData.taken,
            NewStickerSetPreviewData.stickers,
            NewStickerSetPreviewData.published,
        )
}

@BonkiGramPreviews
@Composable
private fun NewStickerSetScreenPreview(
    @PreviewParameter(NewStickerSetStates::class) state: NewStickerSetUiState,
) {
    BonkiGramPreview {
        NewStickerSetScreen(
            state = state,
            emoji = persistentListOf(),
            onEvent = {},
            onShare = {},
            onOpenSet = {},
        )
    }
}

@BonkiGramPreviews
@Composable
private fun EmojiChoicesPreview() {
    BonkiGramPreview { EmojiChoices(index = 2, groups = NewStickerSetPreviewData.emoji, onEvent = {}) }
}
