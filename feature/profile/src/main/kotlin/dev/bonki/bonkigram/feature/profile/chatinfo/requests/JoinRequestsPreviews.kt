package dev.bonki.bonkigram.feature.profile.chatinfo.requests

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.profile.chatinfo.requests.JoinRequestsPreviewData as Data

// The previews of the join requests page, one per state.

@BonkiGramPreviews
@Composable
private fun JoinRequestsPreview() = Requests(Data.content)

@BonkiGramPreviews
@Composable
private fun JoinRequestsChannelPreview() = Requests(Data.channel)

@BonkiGramPreviews
@Composable
private fun JoinRequestsBusyPreview() = Requests(Data.busy)

@BonkiGramPreviews
@Composable
private fun JoinRequestsDismissAllPreview() = Requests(Data.dismissAll)

@BonkiGramPreviews
@Composable
private fun JoinRequestsPageErrorPreview() = Requests(Data.pageError)

@BonkiGramPreviews
@Composable
private fun JoinRequestsEmptyPreview() = Requests(Data.empty)

@BonkiGramPreviews
@Composable
private fun JoinRequestsLoadingPreview() = Requests(JoinRequestsUiState.Loading)

@BonkiGramPreviews
@Composable
private fun JoinRequestsErrorPreview() = Requests(Data.error)

@Composable
private fun Requests(state: JoinRequestsUiState) {
    BonkiGramPreview { JoinRequestsScreen(state, onEvent = {}, onBack = {}) }
}
