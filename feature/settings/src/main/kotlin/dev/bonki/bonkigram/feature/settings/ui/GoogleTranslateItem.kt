package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Translate with Google": a switch row, [checked] while messages are translated with Google's translate endpoint
 * instead of Telegram's (entinyGram FE040: translation without Telegram Premium).
 */
internal fun SettingsGroupScope.googleTranslateItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = GOOGLE_TRANSLATE) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_google_translate),
        summary = stringResource(R.string.settings_google_translate_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val GOOGLE_TRANSLATE = "google_translate"

@BonkiGramPreviews
@Composable
private fun GoogleTranslateItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_bonki_features)) {
            googleTranslateItem(checked = true, onCheckedChange = {})
        }
    }
}
