package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Hide online indicator": a switch row, [checked] while the chat list shows no online dot (entinyGram FE068).
 */
internal fun SettingsGroupScope.hideOnlineItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = HIDE_ONLINE) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_hide_online_indicator),
        summary = stringResource(R.string.settings_hide_online_indicator_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val HIDE_ONLINE = "hide_online"

@BonkiGramPreviews
@Composable
private fun HideOnlineItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_privacy)) {
            hideOnlineItem(checked = true, onCheckedChange = {})
        }
    }
}
