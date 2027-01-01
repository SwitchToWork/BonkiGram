package dev.bonki.bonkigram.feature.settings.ui.oauth

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.OauthLoginPreviewStates as States

// Previews of the "Log in with Telegram" sheet's content in each of its states.

@BonkiGramPreviews
@Composable
private fun OauthLoginConfirmPreview() = Content(States.confirm)

@BonkiGramPreviews
@Composable
private fun OauthLoginChosenPreview() = Content(States.confirmChosen)

@BonkiGramPreviews
@Composable
private fun OauthLoginUnverifiedPreview() = Content(States.unverifiedApp)

@BonkiGramPreviews
@Composable
private fun OauthLoginMatchCodePreview() = Content(States.matchCode)

@BonkiGramPreviews
@Composable
private fun OauthLoginBusyPreview() = Content(States.busy)

@BonkiGramPreviews
@Composable
private fun OauthLoginRefusedPreview() = Content(States.refused)

@BonkiGramPreviews
@Composable
private fun OauthLoginDonePreview() = Content(States.done)

@BonkiGramPreviews
@Composable
private fun OauthLoginFailedPreview() = Content(States.failed)

@Composable
private fun Content(state: OauthLoginUiState) {
    BonkiGramPreview { OauthLoginContent(state, onEvent = {}, onClose = {}) }
}
