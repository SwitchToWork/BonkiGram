package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Sign-up privacy": a switch row, [checked] while registering a new number asks Telegram not to tell the contacts who
 * have it that the user joined (entinyGram FE009).
 */
internal fun SettingsGroupScope.signUpPrivacyItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = SIGN_UP_PRIVACY) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_sign_up_privacy),
        summary = stringResource(R.string.settings_sign_up_privacy_summary),
        checked = checked,
        shapes = shapes,
        modifier = Modifier.togglePulse(checked),
        onCheckedChange = onCheckedChange,
    )
}

private const val SIGN_UP_PRIVACY = "sign_up_privacy"

@BonkiGramPreviews
@Composable
private fun SignUpPrivacyItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_bonki_features)) {
            signUpPrivacyItem(checked = true, onCheckedChange = {})
        }
    }
}
