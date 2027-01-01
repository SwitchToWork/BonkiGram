package dev.bonki.bonkigram.feature.settings.ui.account.email

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.AccountPagePreviewStates as States

// The previews of the login email page, one per state (loading shows nothing for its first 200 ms, so none).

@BonkiGramPreviews
@Composable
private fun LoginEmailErrorPreview() = LoginEmail(States.loginEmailError)

@BonkiGramPreviews
@Composable
private fun LoginEmailIntroPreview() = LoginEmail(States.loginEmailIntro)

@BonkiGramPreviews
@Composable
private fun LoginEmailNonePreview() = LoginEmail(States.loginEmailNone)

@BonkiGramPreviews
@Composable
private fun LoginEmailAddressPreview() = LoginEmail(States.loginEmailAddress)

@BonkiGramPreviews
@Composable
private fun LoginEmailAddressErrorPreview() = LoginEmail(States.loginEmailAddressError)

@BonkiGramPreviews
@Composable
private fun LoginEmailCodePreview() = LoginEmail(States.loginEmailCode)

@BonkiGramPreviews
@Composable
private fun LoginEmailCodeWrongPreview() = LoginEmail(States.loginEmailCodeWrong)

@BonkiGramPreviews
@Composable
private fun LoginEmailFloodWaitPreview() = LoginEmail(States.loginEmailFloodWait)

@BonkiGramPreviews
@Composable
private fun LoginEmailDonePreview() = LoginEmail(States.loginEmailDone)

@Composable
private fun LoginEmail(state: LoginEmailUiState) {
    BonkiGramPreview { LoginEmailScreen(state = state, onEvent = {}, onBack = {}) }
}
