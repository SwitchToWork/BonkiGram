package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Disable FLAG_SECURE": a switch row, [checked] while view-once media and protected content can be screenshotted
 * (entinyGram's screenshot bypass); the app's own lock still keeps the window secure.
 */
internal fun SettingsGroupScope.disableSecureFlagItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = DISABLE_SECURE_FLAG) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_disable_secure_flag),
        summary = stringResource(R.string.settings_disable_secure_flag_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val DISABLE_SECURE_FLAG = "disable_secure_flag"

@BonkiGramPreviews
@Composable
private fun DisableSecureFlagItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_bonki_features)) {
            disableSecureFlagItem(checked = true, onCheckedChange = {})
        }
    }
}
