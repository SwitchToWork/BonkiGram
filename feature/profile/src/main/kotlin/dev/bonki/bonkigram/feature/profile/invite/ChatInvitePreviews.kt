package dev.bonki.bonkigram.feature.profile.invite

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.domain.model.GroupKind
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@BonkiGramPreviews
@Composable
private fun ChatInviteGroupPreview() {
    BonkiGramPreview { ChatInviteContent(ChatInvitePreviewData.group, {}, {}) }
}

@BonkiGramPreviews
@Composable
private fun ChatInviteChannelRequestPreview() {
    BonkiGramPreview { ChatInviteContent(ChatInvitePreviewData.channelRequest, {}, {}) }
}

@BonkiGramPreviews
@Composable
private fun ChatInviteRequestSentPreview() {
    BonkiGramPreview { ChatInviteContent(ChatInviteUiState.RequestSent(GroupKind.Channel), {}, {}) }
}

@BonkiGramPreviews
@Composable
private fun ChatInviteFailedPreview() {
    BonkiGramPreview { ChatInviteContent(ChatInviteUiState.Failed(DomainError.InviteLinkInvalid, false), {}, {}) }
}

@BonkiGramPreviews
@Composable
private fun ChatInviteLoadingPreview() {
    BonkiGramPreview { ChatInviteContent(ChatInviteUiState.Loading, {}, {}) }
}
