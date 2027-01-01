package dev.bonki.bonkigram.feature.chat.ui.bookmarks

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.domain.model.BookmarkTag
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.core.ui.text.UiText
import kotlinx.collections.immutable.persistentListOf

/** The bookmark sheet's states for previews and screenshot tests: a new bookmark, and one bookmarked already. */
internal object BookmarkSheetPreviewData {
    val new =
        BookmarkSheetUiState(
            messageId = 42,
            sender = UiText.Plain("Meera Iyer"),
            text = UiText.Plain("@you can you check the price for 4 people? The good homestay fills up fast"),
            tags =
                persistentListOf(
                    TagChoice(BookmarkTag(1, "Trips", 3), isChosen = true),
                    TagChoice(BookmarkTag(2, "To read", 5), isChosen = false),
                    TagChoice(BookmarkTag(3, "Work", 1), isChosen = false),
                ),
            note = "",
            isBookmarked = false,
        )

    val bookmarked = new.copy(note = "Ask about breakfast", isBookmarked = true)
}

@BonkiGramPreviews
@Composable
private fun BookmarkSheetPreview() {
    BonkiGramPreview { Surface { BookmarkSheetContent(BookmarkSheetPreviewData.new, onEvent = {}) } }
}

@BonkiGramPreviews
@Composable
private fun BookmarkSheetBookmarkedPreview() {
    BonkiGramPreview { Surface { BookmarkSheetContent(BookmarkSheetPreviewData.bookmarked, onEvent = {}) } }
}
