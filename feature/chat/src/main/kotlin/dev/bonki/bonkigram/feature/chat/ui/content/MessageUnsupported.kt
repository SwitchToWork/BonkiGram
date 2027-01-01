package dev.bonki.bonkigram.feature.chat.ui.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import dev.bonki.bonkigram.core.ui.component.LocalUpdateLauncher
import dev.bonki.bonkigram.core.ui.theme.BubbleColors
import dev.bonki.bonkigram.core.ui.theme.BonkiGramTheme
import dev.bonki.bonkigram.core.ui.theme.bonkigramColors
import dev.bonki.bonkigram.core.ui.theme.spacing
import dev.bonki.bonkigram.feature.chat.R

/**
 * A message of a kind this version of BonkiGram cannot show (`docs/DESIGN_SYSTEM.md` §6 "Unsupported messages"),
 * padded in its bubble: that it cannot be shown yet, and, where [showsUpdateLink], "Update BonkiGram", which opens the
 * Update page ([LocalUpdateLauncher]), or the latest release's page where another app updates BonkiGram ([onUpdate]);
 * builds without the in-app updater and those an app store installed leave the link out (`AppInfo.offersUpdates`, as
 * About does).
 */
@Composable
internal fun MessageUnsupported(
    showsUpdateLink: Boolean,
    colors: BubbleColors,
    onUpdate: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.extraSmall)) {
        Text(
            text = stringResource(R.string.content_unsupported_body),
            color = colors.secondaryContent,
            style = MaterialTheme.typography.bodyMedium,
        )
        if (showsUpdateLink) {
            TextButton(
                onClick = LocalUpdateLauncher.current ?: onUpdate,
                shapes = ButtonDefaults.shapes(),
                colors = ButtonDefaults.textButtonColors(contentColor = colors.accent),
            ) {
                Text(stringResource(R.string.content_update_app))
            }
        }
    }
}

@Preview
@Composable
private fun MessageUnsupportedPreview() {
    BonkiGramTheme(dynamicColor = false) {
        MessageUnsupported(showsUpdateLink = true, colors = MaterialTheme.bonkigramColors.incomingBubble, onUpdate = {})
    }
}
