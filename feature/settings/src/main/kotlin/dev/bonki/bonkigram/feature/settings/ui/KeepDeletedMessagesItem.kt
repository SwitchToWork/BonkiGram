package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * Privacy and security's "Keep deleted messages": a switch row, [checked] while a message Telegram deletes stays in the
 * chat, marked deleted (entinyGram FE002).
 */
internal fun SettingsGroupScope.keepDeletedItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = KEEP_DELETED) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_keep_deleted_messages),
        summary = stringResource(R.string.settings_keep_deleted_messages_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val KEEP_DELETED = "keep_deleted"

@BonkiGramPreviews
@Composable
private fun KeepDeletedItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_privacy)) {
            keepDeletedItem(checked = true, onCheckedChange = {})
        }
    }
}
