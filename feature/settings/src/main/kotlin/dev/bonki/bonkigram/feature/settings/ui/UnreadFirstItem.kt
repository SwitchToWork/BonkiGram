package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Unread chats first": a switch row, [checked] while the chat list puts chats with unread messages above the rest
 * (entinyGram).
 */
internal fun SettingsGroupScope.unreadFirstItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = UNREAD_FIRST) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_unread_chats_first),
        summary = stringResource(R.string.settings_unread_chats_first_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val UNREAD_FIRST = "unread_first"

@BonkiGramPreviews
@Composable
private fun UnreadFirstItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_privacy)) {
            unreadFirstItem(checked = true, onCheckedChange = {})
        }
    }
}
