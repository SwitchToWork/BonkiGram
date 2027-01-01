package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * Privacy and security's "Hide last message preview": a switch row, [checked] while the chat list says nothing of the
 * last message a chat holds (entinyGram FE014).
 */
internal fun SettingsGroupScope.hidePreviewItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = HIDE_PREVIEW) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_hide_last_message_preview),
        summary = stringResource(R.string.settings_hide_last_message_preview_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val HIDE_PREVIEW = "hide_preview"

@BonkiGramPreviews
@Composable
private fun HidePreviewItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_privacy)) {
            hidePreviewItem(checked = true, onCheckedChange = {})
        }
    }
}
