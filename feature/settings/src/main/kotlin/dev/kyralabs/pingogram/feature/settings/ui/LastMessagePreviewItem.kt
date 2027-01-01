package dev.kyralabs.pingogram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import dev.kyralabs.pingogram.core.ui.preview.PingogramPreview
import dev.kyralabs.pingogram.core.ui.preview.PingogramPreviews
import dev.kyralabs.pingogram.feature.settings.R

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
        onCheckedChange = onCheckedChange,
    )
}

private const val HIDE_PREVIEW = "hide_preview"

@PingogramPreviews
@Composable
private fun HidePreviewItemPreview() {
    PingogramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_privacy)) {
            hidePreviewItem(checked = true, onCheckedChange = {})
        }
    }
}
