package dev.bonki.bonkigram.feature.profile.chatinfo.stats

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@BonkiGramPreviews
@Composable
private fun StatisticsChannelPreview() {
    BonkiGramPreview { StatisticsScreen(StatisticsPreviewData.channel, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun StatisticsSupergroupPreview() {
    BonkiGramPreview { StatisticsScreen(StatisticsPreviewData.supergroup, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun StatisticsGraphLoadingPreview() {
    BonkiGramPreview { StatisticsScreen(StatisticsPreviewData.graphLoading, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun StatisticsErrorPreview() {
    BonkiGramPreview { StatisticsScreen(StatisticsPreviewData.error, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun StatisticsLoadingPreview() {
    BonkiGramPreview { StatisticsScreen(StatisticsUiState.Loading, onEvent = {}, onBack = {}) }
}
