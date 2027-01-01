package dev.bonki.bonkigram.feature.settings.ui.network

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.ProxyPreviewStates as States

// Previews of the proxy link sheet's content in each of its states.

@BonkiGramPreviews
@Composable
private fun ProxyLinkPreview() = Link(States.link)

@BonkiGramPreviews
@Composable
private fun ProxyLinkCheckingPreview() = Link(States.linkChecking)

@BonkiGramPreviews
@Composable
private fun ProxyLinkInUsePreview() = Link(States.linkInUse)

@BonkiGramPreviews
@Composable
private fun ProxyLinkConnectingPreview() = Link(States.linkConnecting)

@BonkiGramPreviews
@Composable
private fun ProxyLinkErrorPreview() = Link(States.linkError)

@BonkiGramPreviews
@Composable
private fun ProxyLinkConnectedPreview() = Link(States.linkConnected)

@Composable
private fun Link(state: ProxyLinkUiState) {
    BonkiGramPreview { ProxyLinkContent(state, onEvent = {}, onClose = {}) }
}
