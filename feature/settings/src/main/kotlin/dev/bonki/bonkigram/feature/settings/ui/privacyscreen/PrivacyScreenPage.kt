package dev.bonki.bonkigram.feature.settings.ui.privacyscreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.bonki.bonkigram.core.ui.component.DelayedLoadingIndicator
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.core.ui.theme.spacing
import dev.bonki.bonkigram.feature.settings.R
import dev.bonki.bonkigram.feature.settings.ui.PrivacyScreenViewModel
import dev.bonki.bonkigram.feature.settings.ui.SettingsGroup
import dev.bonki.bonkigram.feature.settings.ui.SettingsHeroSwitch
import dev.bonki.bonkigram.feature.settings.ui.SettingsInfoFooter
import dev.bonki.bonkigram.feature.settings.ui.SettingsPageScaffold
import dev.bonki.bonkigram.feature.settings.ui.SettingsSegment
import dev.bonki.bonkigram.feature.settings.ui.SwitchErrors

/** The Privacy screen page: hoists [PrivacyScreenViewModel] and shows in snackbars what could not be saved. */
@Composable
internal fun PrivacyScreenRoute(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PrivacyScreenViewModel = hiltViewModel(),
) {
    val enabled by viewModel.enabled.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    SwitchErrors(snackbarHostState, viewModel.errors)
    PrivacyScreenPage(enabled, viewModel::onCheckedChange, onBack, modifier, snackbarHostState)
}

/**
 * Settings → Privacy and security → Privacy screen (`REQUIREMENTS.md` FR-X25, owner decision 2026-12-28): "Use
 * privacy screen" as the page's master switch, two sample messages that are covered while it is on
 * ([PrivacyScreenSamples]), and what it is for in the info footer. [enabled] is null until the setting is read.
 */
@Composable
internal fun PrivacyScreenPage(
    enabled: Boolean?,
    onEnabledChange: (Boolean) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
) {
    SettingsPageScaffold(
        title = stringResource(R.string.settings_privacy_screen),
        onBack = onBack,
        modifier = modifier,
        snackbarHostState = snackbarHostState,
    ) {
        if (enabled == null) {
            val loading = stringResource(R.string.settings_appearance_loading)
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                DelayedLoadingIndicator(Modifier.semantics { contentDescription = loading })
            }
        } else {
            SettingsHeroSwitch(
                title = stringResource(R.string.settings_privacy_screen_use),
                checked = enabled,
                onCheckedChange = onEnabledChange,
            )
            SettingsGroup {
                item { shapes ->
                    SettingsSegment(shapes) {
                        PrivacyScreenSamples(enabled, Modifier.padding(MaterialTheme.spacing.large))
                    }
                }
            }
            SettingsInfoFooter(stringResource(R.string.settings_privacy_screen_info))
        }
    }
}

@BonkiGramPreviews
@Composable
private fun PrivacyScreenPageOnPreview() {
    BonkiGramPreview { PrivacyScreenPage(enabled = true, onEnabledChange = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun PrivacyScreenPageOffPreview() {
    BonkiGramPreview { PrivacyScreenPage(enabled = false, onEnabledChange = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun PrivacyScreenPageLoadingPreview() {
    BonkiGramPreview { PrivacyScreenPage(enabled = null, onEnabledChange = {}, onBack = {}) }
}
