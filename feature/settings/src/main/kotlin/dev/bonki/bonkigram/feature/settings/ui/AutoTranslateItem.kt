package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Auto-translate chats" (entinyGram's auto translate all): a switch row, [checked] while every conversation starts
 * with its translation on.
 */
internal fun SettingsGroupScope.autoTranslateItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = AUTO_TRANSLATE) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_auto_translate),
        summary = stringResource(R.string.settings_auto_translate_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val AUTO_TRANSLATE = "auto_translate"

@BonkiGramPreviews
@Composable
private fun AutoTranslateItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_bonki_features)) {
            autoTranslateItem(checked = true, onCheckedChange = {})
        }
    }
}
