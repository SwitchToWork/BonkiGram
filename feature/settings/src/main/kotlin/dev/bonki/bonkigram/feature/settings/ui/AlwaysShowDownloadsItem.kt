package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Always show download": a switch row, [checked] while the Chats tab's header keeps a Downloads button next to the
 * search button, whether or not a download runs.
 */
internal fun SettingsGroupScope.alwaysShowDownloadsItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = ALWAYS_SHOW_DOWNLOADS) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_always_show_downloads),
        summary = stringResource(R.string.settings_always_show_downloads_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val ALWAYS_SHOW_DOWNLOADS = "always_show_downloads"

@BonkiGramPreviews
@Composable
private fun AlwaysShowDownloadsItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_bonki_features)) {
            alwaysShowDownloadsItem(checked = true, onCheckedChange = {})
        }
    }
}
