package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * Privacy and security's "Remove tracking from links" (`REQUIREMENTS.md` FR-X8): a switch row, [checked] while links
 * lose their tracking parameters when sent and when opened. No icon, as the Privacy group's other rows have none.
 */
internal fun SettingsGroupScope.cleanLinksItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) = item(key = CLEAN_LINKS) { shapes ->
    SwitchItem(
        title = stringResource(R.string.settings_clean_links),
        summary = stringResource(R.string.settings_clean_links_summary),
        checked = checked,
        shapes = shapes,
        onCheckedChange = onCheckedChange,
    )
}

private const val CLEAN_LINKS = "clean_links"

@BonkiGramPreviews
@Composable
private fun CleanLinksItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_privacy)) {
            cleanLinksItem(checked = true, onCheckedChange = {})
        }
    }
}

@BonkiGramPreviews
@Composable
private fun CleanLinksItemOffPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_privacy)) {
            cleanLinksItem(checked = false, onCheckedChange = {})
        }
    }
}
