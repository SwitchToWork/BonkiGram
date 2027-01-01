package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Animate stickers always": a switch row, [checked] while animated and video stickers play whatever power saving says
 * (which otherwise holds them at their first frame while it is on, and Android's Battery Saver by default).
 */
internal fun SettingsGroupScope.alwaysAnimateStickersItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = ALWAYS_ANIMATE_STICKERS) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_always_animate_stickers),
        summary = stringResource(R.string.settings_always_animate_stickers_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val ALWAYS_ANIMATE_STICKERS = "always_animate_stickers"

@BonkiGramPreviews
@Composable
private fun AlwaysAnimateStickersItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_bonki_features)) {
            alwaysAnimateStickersItem(checked = true, onCheckedChange = {})
        }
    }
}
