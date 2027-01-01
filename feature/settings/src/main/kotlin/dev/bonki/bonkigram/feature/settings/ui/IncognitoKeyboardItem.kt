package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R
import dev.bonki.bonkigram.core.ui.R as UiR

/**
 * Privacy and security's "Incognito keyboard" (`REQUIREMENTS.md` FR-X7): a switch row without an icon, as the page's
 * other rows, [checked] while text fields ask the keyboard not to learn.
 */
internal fun SettingsGroupScope.incognitoKeyboardItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_incognito_keyboard),
        summary = stringResource(R.string.settings_incognito_keyboard_summary),
        checked = checked,
        shapes = shapes,
        onCheckedChange = onCheckedChange,
    )
}

@BonkiGramPreviews
@Composable
private fun IncognitoKeyboardItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_security)) {
            incognitoKeyboardItem(checked = false, onCheckedChange = {})
            incognitoKeyboardItem(checked = true, onCheckedChange = {})
        }
    }
}
