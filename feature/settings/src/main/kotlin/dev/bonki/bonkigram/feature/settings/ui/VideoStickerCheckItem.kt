package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Video stickers": what this device plays them with, [decoder] being the VP9 decoder found (null where none): a plain
 * row, not a switch, so a device where they stay still says why.
 */
internal fun SettingsGroupScope.videoStickerCheckItem(
    decoder: String?,
    problem: String? = null,
) = item(key = VIDEO_STICKER_CHECK) { shapes ->
    SettingsListItem(
        shapes = shapes,
        supportingContent = {
            Column {
                Text(
                    if (decoder == null) {
                        stringResource(R.string.settings_video_stickers_none)
                    } else {
                        stringResource(R.string.settings_video_stickers_decoder, decoder)
                    },
                )
                if (problem != null) {
                    Text(stringResource(R.string.settings_video_stickers_problem, problem))
                }
            }
        },
    ) {
        Text(stringResource(R.string.settings_video_stickers))
    }
}

private const val VIDEO_STICKER_CHECK = "video_sticker_check"

@BonkiGramPreviews
@Composable
private fun VideoStickerCheckItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_bonki_features)) {
            videoStickerCheckItem(decoder = "c2.android.vp9.decoder")
        }
    }
}
