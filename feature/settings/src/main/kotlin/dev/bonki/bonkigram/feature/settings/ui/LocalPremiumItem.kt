package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Local Telegram Premium": a switch row, [checked] while the account counts as a Telegram Premium one on this device
 * (AyuGram, entinyGram E047).
 */
internal fun SettingsGroupScope.localPremiumItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = LOCAL_PREMIUM) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_local_premium),
        summary = stringResource(R.string.settings_local_premium_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val LOCAL_PREMIUM = "local_premium"

@BonkiGramPreviews
@Composable
private fun LocalPremiumItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_bonki_features)) {
            localPremiumItem(checked = true, onCheckedChange = {})
        }
    }
}
