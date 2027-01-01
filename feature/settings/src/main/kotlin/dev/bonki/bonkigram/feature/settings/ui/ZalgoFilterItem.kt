package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Zalgo filter": a switch row, [checked] while stacked combining marks (glitch text) are stripped from what is sent
 * (entinyGram FE114).
 */
internal fun SettingsGroupScope.zalgoFilterItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = ZALGO_FILTER) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_zalgo_filter),
        summary = stringResource(R.string.settings_zalgo_filter_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val ZALGO_FILTER = "zalgo_filter"

@BonkiGramPreviews
@Composable
private fun ZalgoFilterItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_privacy)) {
            zalgoFilterItem(checked = true, onCheckedChange = {})
        }
    }
}
