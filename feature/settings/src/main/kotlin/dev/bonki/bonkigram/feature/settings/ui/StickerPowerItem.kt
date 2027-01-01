package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Stickers": whether power saving is holding animated and video stickers still right now ([heldStill]): a plain row,
 * not a switch, so a sticker that never moves says why.
 */
internal fun SettingsGroupScope.stickerPowerItem(heldStill: Boolean?) =
    item(key = STICKER_POWER) { shapes ->
        SettingsListItem(
            shapes = shapes,
            supportingContent = {
                Text(
                    when (heldStill) {
                        null -> stringResource(R.string.settings_stickers_power_unknown)

                        true -> stringResource(R.string.settings_stickers_power_held)

                        false -> stringResource(R.string.settings_stickers_power_play)
                    },
                )
            },
        ) {
            Text(stringResource(R.string.settings_stickers_power))
        }
    }

private const val STICKER_POWER = "sticker_power"

@BonkiGramPreviews
@Composable
private fun StickerPowerItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_bonki_features)) {
            stickerPowerItem(heldStill = true)
        }
    }
}
