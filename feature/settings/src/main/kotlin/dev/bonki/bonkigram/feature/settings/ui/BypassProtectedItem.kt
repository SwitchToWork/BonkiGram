package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Protected chats" (entinyGram's protected chats bypass): a switch row, [checked] while messages Telegram marks
 * protected are offered as copyable, forwardable and saveable.
 */
internal fun SettingsGroupScope.bypassProtectedItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = BYPASS_PROTECTED) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_bypass_protected),
        summary = stringResource(R.string.settings_bypass_protected_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val BYPASS_PROTECTED = "bypass_protected_content"

@BonkiGramPreviews
@Composable
private fun BypassProtectedItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_bonki_features)) {
            bypassProtectedItem(checked = true, onCheckedChange = {})
        }
    }
}
