package dev.bonki.bonkigram.feature.chat.ui.reminders

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.core.ui.text.UiText
import dev.bonki.bonkigram.feature.chat.ui.ChatScreen
import dev.bonki.bonkigram.feature.chat.ui.preview.ChatPreviewData
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.persistentMapOf

/**
 * Reminder chips for the previews and goldens of [ChatPreviewData.privateChat]: on Ada's last message and on one of
 * the user's.
 */
internal object ReminderChipPreviewData {
    val chips: ImmutableMap<Long, UiText> =
        persistentMapOf(
            11L to UiText.Plain("Sun, 9:00 AM"),
            9L to UiText.Plain("6:20 PM"),
        )
}

/** [content] with [ReminderChipPreviewData.chips] provided, as the conversation's route provides its own. */
@Composable
internal fun WithReminderChips(content: @Composable () -> Unit) {
    val labels = remember { mutableStateOf(ReminderChipPreviewData.chips) }
    val chips = remember { ReminderChips(labels, open = {}) }
    CompositionLocalProvider(LocalReminderChips provides chips, content = content)
}

@BonkiGramPreviews
@Composable
private fun ReminderChipsPreview() {
    BonkiGramPreview {
        WithReminderChips { ChatScreen(state = ChatPreviewData.privateChat, onEvent = {}, onBack = {}) }
    }
}
