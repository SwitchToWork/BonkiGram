package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Hide time on stickers": a switch row, [checked] while a sticker's bubble shows no time beside it (entinyGram's
 * sticker time mode).
 */
internal fun SettingsGroupScope.hideStickerTimeItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = HIDE_STICKER_TIME) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_hide_sticker_time),
        summary = stringResource(R.string.settings_hide_sticker_time_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val HIDE_STICKER_TIME = "hide_sticker_time"

@BonkiGramPreviews
@Composable
private fun HideStickerTimeItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_bonki_features)) {
            hideStickerTimeItem(checked = true, onCheckedChange = {})
        }
    }
}
