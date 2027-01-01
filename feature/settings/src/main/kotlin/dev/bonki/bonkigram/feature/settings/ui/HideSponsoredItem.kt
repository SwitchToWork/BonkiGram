package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * Privacy and security's "Hide sponsored messages": a switch row, [checked] while no sponsored message shows in a chat
 * (entinyGram FE012).
 */
internal fun SettingsGroupScope.hideSponsoredItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = HIDE_SPONSORED) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_hide_sponsored_messages),
        summary = stringResource(R.string.settings_hide_sponsored_messages_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val HIDE_SPONSORED = "hide_sponsored"

@BonkiGramPreviews
@Composable
private fun HideSponsoredItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_privacy)) {
            hideSponsoredItem(checked = true, onCheckedChange = {})
        }
    }
}
