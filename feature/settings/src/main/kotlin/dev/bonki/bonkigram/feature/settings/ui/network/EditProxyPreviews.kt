package dev.bonki.bonkigram.feature.settings.ui.network

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.ProxyPreviewStates as States

// The previews of the page that adds or edits a proxy, one per state.

@BonkiGramPreviews
@Composable
private fun NewProxyPreview() = EditProxy(States.newProxy)

@BonkiGramPreviews
@Composable
private fun EditProxyPreview() = EditProxy(States.editProxy)

@BonkiGramPreviews
@Composable
private fun HttpProxyPreview() = EditProxy(States.httpProxy)

@BonkiGramPreviews
@Composable
private fun MtprotoErrorsPreview() = EditProxy(States.mtprotoErrors)

@BonkiGramPreviews
@Composable
private fun SavingProxyPreview() = EditProxy(States.savingProxy)

@Composable
private fun EditProxy(state: EditProxyUiState) {
    BonkiGramPreview { EditProxyScreen(state, onEvent = {}, onBack = {}) }
}
