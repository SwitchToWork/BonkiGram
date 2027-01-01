package dev.bonki.bonkigram.feature.settings.ui.messagemenu

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.bonki.bonkigram.core.domain.model.MessageMenuStyle
import dev.bonki.bonkigram.core.ui.component.DelayedLoadingIndicator
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.core.ui.text.errorMessage
import dev.bonki.bonkigram.core.ui.text.isDebuggable
import dev.bonki.bonkigram.feature.settings.R
import dev.bonki.bonkigram.feature.settings.ui.SettingsGroup
import dev.bonki.bonkigram.feature.settings.ui.SettingsInfoFooter
import dev.bonki.bonkigram.feature.settings.ui.SettingsPageScaffold
import dev.bonki.bonkigram.feature.settings.ui.SettingsSegment
import kotlinx.coroutines.launch

/** The Message menu page: hoists [MessageMenuPageViewModel] and shows in snackbars what could not be saved. */
@Composable
internal fun MessageMenuPageRoute(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MessageMenuPageViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val resources = LocalResources.current
    val showErrorDetails = isDebuggable()
    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                // Snackbars queue up; later effects must not wait for them.
                is MessageMenuPageEffect.ShowError -> {
                    launch { snackbarHostState.showSnackbar(errorMessage(resources, effect.error, showErrorDetails)) }
                }
            }
        }
    }
    MessageMenuPage(state, viewModel::onEvent, onBack, modifier, snackbarHostState)
}

/**
 * Settings → Chats → Message menu (`docs/DESIGN_SYSTEM.md` §13.10 "Message menu", owner decision 2026-12-28): where a
 * message's menu opens, with drawn examples ([MessageMenuChoices]), and when it always opens from the bottom; then
 * which actions it shows ([MenuActionSwitches], owner decision 2026-12-29).
 */
@Composable
internal fun MessageMenuPage(
    state: MessageMenuPageUiState,
    onEvent: (MessageMenuPageEvent) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
) {
    SettingsPageScaffold(
        title = stringResource(R.string.settings_message_menu),
        onBack = onBack,
        modifier = modifier,
        snackbarHostState = snackbarHostState,
    ) {
        if (state.style == null) {
            val loading = stringResource(R.string.settings_appearance_loading)
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                DelayedLoadingIndicator(Modifier.semantics { contentDescription = loading })
            }
        } else {
            SettingsGroup {
                item { shapes ->
                    SettingsSegment(shapes) {
                        MessageMenuChoices(
                            chosen = state.style,
                            switchedOff = state.switchedOff,
                            onChoose = { onEvent(MessageMenuPageEvent.SetStyle(it)) },
                        )
                    }
                }
            }
            SettingsInfoFooter(stringResource(R.string.settings_message_menu_info))
            MenuActionSwitches(state, onEvent)
        }
    }
}

@BonkiGramPreviews
@Composable
private fun MessageMenuPagePreview() {
    BonkiGramPreview { MessageMenuPage(MessageMenuPageUiState(MessageMenuStyle.NextToMessage), {}, {}) }
}

@BonkiGramPreviews
@Composable
private fun MessageMenuPageLoadingPreview() {
    BonkiGramPreview { MessageMenuPage(MessageMenuPageUiState(), {}, {}) }
}
