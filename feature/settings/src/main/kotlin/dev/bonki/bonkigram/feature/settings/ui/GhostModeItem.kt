package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * Privacy and security's "Ghost mode": a switch row, [checked] while BonkiGram keeps the user's reading, presence and
 * typing to itself (entinyGram FE001). No icon, as the Privacy group's other rows have none.
 */
internal fun SettingsGroupScope.ghostModeItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = GHOST_MODE) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_ghost_mode),
        summary = stringResource(R.string.settings_ghost_mode_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val GHOST_MODE = "ghost_mode"

@BonkiGramPreviews
@Composable
private fun GhostModeItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_privacy)) {
            ghostModeItem(checked = true, onCheckedChange = {})
        }
    }
}
