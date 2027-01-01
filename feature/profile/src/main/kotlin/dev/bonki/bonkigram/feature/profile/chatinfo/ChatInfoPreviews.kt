@file:Suppress("TooManyFunctions") // One preview per page and state.

package dev.bonki.bonkigram.feature.profile.chatinfo

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.core.ui.preview.BonkiGramVariantPreviews
import dev.bonki.bonkigram.feature.profile.chatinfo.preview.ChatInfoPreviewData
import dev.bonki.bonkigram.feature.profile.ui.SharedMediaActions
import dev.bonki.bonkigram.feature.profile.ui.SharedMediaUiState
import dev.bonki.bonkigram.feature.profile.ui.preview.ProfilePreviewData

// Previews of the info page of groups and channels and the pages it opens, in each of their states.

@Composable
private fun ChatInfoPreviewContent(
    state: ChatInfoUiState,
    media: SharedMediaUiState = ProfilePreviewData.media,
    twoPanes: Boolean = false,
) {
    BonkiGramPreview {
        ChatInfoScreen(
            state = state,
            media = media,
            onEvent = {},
            onMediaEvent = {},
            onBack = {},
            mediaActions = SharedMediaActions({ _, _ -> }, { _, _ -> }, {}),
            twoPanes = twoPanes,
        )
    }
}

@BonkiGramPreviews
@BonkiGramVariantPreviews
@Composable
private fun ChatInfoScreenGroupPreview() {
    ChatInfoPreviewContent(ChatInfoPreviewData.group)
}

@BonkiGramPreviews
@Composable
private fun ChatInfoScreenChannelPreview() {
    ChatInfoPreviewContent(ChatInfoPreviewData.channel, ProfilePreviewData.emptyMedia)
}

@BonkiGramPreviews
@Composable
private fun ChatInfoScreenChannelColorPreview() {
    ChatInfoPreviewContent(ChatInfoPreviewData.channelWithColor, ProfilePreviewData.emptyMedia)
}

@BonkiGramPreviews
@Composable
private fun ChatInfoScreenLoadingPreview() {
    ChatInfoPreviewContent(ChatInfoUiState.Loading)
}

@BonkiGramPreviews
@Composable
private fun ChatInfoScreenErrorPreview() {
    ChatInfoPreviewContent(ChatInfoUiState.Error(DomainError.NotFound))
}

@Preview(name = "Expanded", widthDp = EXPANDED_PREVIEW_WIDTH, heightDp = EXPANDED_PREVIEW_HEIGHT)
@Composable
private fun ChatInfoScreenExpandedPreview() {
    ChatInfoPreviewContent(ChatInfoPreviewData.group, twoPanes = true)
}

@BonkiGramPreviews
@BonkiGramVariantPreviews
@Composable
private fun ChatMembersScreenPreview() {
    BonkiGramPreview { ChatMembersScreen(ChatInfoPreviewData.membersPage, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun ChatMembersScreenEmptyPreview() {
    BonkiGramPreview { ChatMembersScreen(ChatInfoPreviewData.membersEmpty, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun ChatMembersScreenLoadingPreview() {
    BonkiGramPreview { ChatMembersScreen(ChatMembersUiState(), onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun ChatMembersScreenErrorPreview() {
    BonkiGramPreview {
        ChatMembersScreen(ChatMembersUiState(list = MembersList.Error(DomainError.Network)), onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun MemberRightsScreenPreview() {
    BonkiGramPreview { MemberRightsScreen(ChatInfoPreviewData.adminRights, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun MemberRestrictionsScreenPreview() {
    BonkiGramPreview { MemberRightsScreen(ChatInfoPreviewData.restrictions, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun MemberRightsScreenErrorPreview() {
    BonkiGramPreview { MemberRightsScreen(MemberRightsUiState.Error(DomainError.Network), onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun ChatPermissionsScreenPreview() {
    BonkiGramPreview { ChatPermissionsScreen(ChatInfoPreviewData.permissions, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun ChatPermissionsScreenLoadingPreview() {
    BonkiGramPreview { ChatPermissionsScreen(ChatPermissionsUiState.Loading, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun EditChatInfoScreenPreview() {
    BonkiGramPreview {
        EditChatInfoScreen(ChatInfoPreviewData.editInfo, onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun EditChatInfoScreenUploadingPreview() {
    BonkiGramPreview {
        EditChatInfoScreen(ChatInfoPreviewData.editInfoUploading, onEvent = {}, onBack = {})
    }
}

@BonkiGramPreviews
@Composable
private fun InviteLinksScreenPreview() {
    BonkiGramPreview { InviteLinksScreen(ChatInfoPreviewData.inviteLinks, onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun InviteLinksScreenEmptyPreview() {
    BonkiGramPreview { InviteLinksScreen(InviteLinksUiState.Content(), onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun InviteLinksScreenErrorPreview() {
    BonkiGramPreview { InviteLinksScreen(InviteLinksUiState.Error(DomainError.Network), onEvent = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun EditInviteLinkScreenPreview() {
    BonkiGramPreview { EditInviteLinkScreen(ChatInfoPreviewData.newLink, onEvent = {}, onBack = {}) }
}

private const val EXPANDED_PREVIEW_WIDTH = 1000
private const val EXPANDED_PREVIEW_HEIGHT = 800
