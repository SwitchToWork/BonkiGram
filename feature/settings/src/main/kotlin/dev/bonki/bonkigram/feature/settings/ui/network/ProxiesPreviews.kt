package dev.bonki.bonkigram.feature.settings.ui.network

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.core.ui.preview.BonkiGramVariantPreviews
import dev.bonki.bonkigram.feature.settings.ui.preview.ProxyPreviewStates as States

// The previews of the Proxy page, one per state.

@BonkiGramPreviews
@BonkiGramVariantPreviews
@Composable
private fun ProxiesPreview() = Proxies(States.proxies)

@BonkiGramPreviews
@Composable
private fun ProxiesOffPreview() = Proxies(States.proxiesOff)

@BonkiGramPreviews
@Composable
private fun ProxiesEmptyPreview() = Proxies(States.proxiesEmpty)

@BonkiGramPreviews
@Composable
private fun ProxiesDeletingPreview() = Proxies(States.proxiesDeleting)

@BonkiGramPreviews
@Composable
private fun ProxiesLoadingPreview() = Proxies(States.proxiesLoading)

@BonkiGramPreviews
@Composable
private fun ProxiesErrorPreview() = Proxies(States.proxiesError)

@Composable
private fun Proxies(state: ProxiesUiState) {
    BonkiGramPreview { ProxiesScreen(state, onEvent = {}, onAddProxy = {}, onEditProxy = {}, onBack = {}) }
}
