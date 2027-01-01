package dev.bonki.bonkigram.feature.profile.chatinfo.stats

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

// Previews of a poll's statistics page in each of its states.

@BonkiGramPreviews
@Composable
private fun PollStatisticsPreview() = Page(PollStatisticsPreviewData.content)

@BonkiGramPreviews
@Composable
private fun PollStatisticsNoGraphPreview() = Page(PollStatisticsPreviewData.noGraph)

@BonkiGramPreviews
@Composable
private fun PollStatisticsGraphLoadingPreview() = Page(PollStatisticsPreviewData.graphLoading)

@BonkiGramPreviews
@Composable
private fun PollStatisticsErrorPreview() = Page(PollStatisticsPreviewData.error)

@BonkiGramPreviews
@Composable
private fun PollStatisticsLoadingPreview() = Page(PollStatisticsUiState.Loading)

@Composable
private fun Page(state: PollStatisticsUiState) {
    BonkiGramPreview { PollStatisticsScreen(state, onRetry = {}, onBack = {}) }
}
