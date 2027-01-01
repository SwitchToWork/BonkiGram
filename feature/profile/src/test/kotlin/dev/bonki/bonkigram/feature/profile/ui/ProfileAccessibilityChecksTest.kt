package dev.bonki.bonkigram.feature.profile.ui

import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import dev.bonki.bonkigram.core.testing.assertAccessible
import dev.bonki.bonkigram.core.ui.theme.BonkiGramTheme
import dev.bonki.bonkigram.feature.profile.chatinfo.ChatInfoScreen
import dev.bonki.bonkigram.feature.profile.chatinfo.ChatMembersScreen
import dev.bonki.bonkigram.feature.profile.chatinfo.ChatPermissionsScreen
import dev.bonki.bonkigram.feature.profile.chatinfo.EditChatInfoScreen
import dev.bonki.bonkigram.feature.profile.chatinfo.EditInviteLinkScreen
import dev.bonki.bonkigram.feature.profile.chatinfo.InviteLinksScreen
import dev.bonki.bonkigram.feature.profile.chatinfo.MemberRightsScreen
import dev.bonki.bonkigram.feature.profile.chatinfo.MemberTagContent
import dev.bonki.bonkigram.feature.profile.chatinfo.MemberTagPreviewData
import dev.bonki.bonkigram.feature.profile.chatinfo.actions.RecentActionsPreviewData
import dev.bonki.bonkigram.feature.profile.chatinfo.actions.RecentActionsScreen
import dev.bonki.bonkigram.feature.profile.chatinfo.community.AddChatsContent
import dev.bonki.bonkigram.feature.profile.chatinfo.community.CommunityPreviewData
import dev.bonki.bonkigram.feature.profile.chatinfo.community.CommunityScreen
import dev.bonki.bonkigram.feature.profile.chatinfo.preview.ChatInfoPreviewData
import dev.bonki.bonkigram.feature.profile.chatinfo.requests.JoinRequestsPreviewData
import dev.bonki.bonkigram.feature.profile.chatinfo.requests.JoinRequestsScreen
import dev.bonki.bonkigram.feature.profile.chatinfo.settings.ChatSettingsPreviewData
import dev.bonki.bonkigram.feature.profile.chatinfo.settings.ChatSettingsScreen
import dev.bonki.bonkigram.feature.profile.chatinfo.settings.DiscussionPickerContent
import dev.bonki.bonkigram.feature.profile.chatinfo.stats.StatisticsPreviewData
import dev.bonki.bonkigram.feature.profile.chatinfo.stats.StatisticsScreen
import dev.bonki.bonkigram.feature.profile.chatinfo.welcome.WelcomeEditorContent
import dev.bonki.bonkigram.feature.profile.chatinfo.welcome.WelcomeMessagesPreviewData
import dev.bonki.bonkigram.feature.profile.chatinfo.welcome.WelcomeMessagesScreen
import dev.bonki.bonkigram.feature.profile.ui.preview.ProfilePreviewData
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Every control of the profile, the group and channel info and their pages has a name and a 48 dp touch target
 * ([assertAccessible], `docs/audit/accessibility.md`), on a compact phone.
 */
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = COMPACT)
class ProfileAccessibilityChecksTest {
    @get:Rule(order = 0)
    val activityRegistration = ComponentActivityRegistration()

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    private val mediaActions = SharedMediaActions({ _, _ -> }, { _, _ -> }, {})

    @Test
    fun profile() =
        check {
            ProfileScreen(
                state = ProfilePreviewData.content,
                media = ProfilePreviewData.media,
                onEvent = {},
                onMediaEvent = {},
                onBack = {},
                mediaActions = mediaActions,
                onEditContact = {},
            )
        }

    @Test
    fun chatInfo() =
        check {
            ChatInfoScreen(
                state = ChatInfoPreviewData.group,
                media = ProfilePreviewData.media,
                onEvent = {},
                onMediaEvent = {},
                onBack = {},
                mediaActions = mediaActions,
            )
        }

    @Test
    fun profileWithId() =
        check {
            ProfileScreen(
                state = ProfilePreviewData.withId,
                media = ProfilePreviewData.media,
                onEvent = {},
                onMediaEvent = {},
                onBack = {},
                mediaActions = mediaActions,
                onEditContact = {},
            )
        }

    @Test
    fun profileWithNote() =
        check {
            ProfileScreen(
                state = ProfilePreviewData.withNote,
                media = ProfilePreviewData.media,
                onEvent = {},
                onMediaEvent = {},
                onBack = {},
                mediaActions = mediaActions,
                onEditContact = {},
            )
        }

    @Test
    fun profileWithBirthdaySuggestion() =
        check {
            ProfileScreen(
                state = ProfilePreviewData.withBirthdaySuggestion,
                media = ProfilePreviewData.media,
                onEvent = {},
                onMediaEvent = {},
                onBack = {},
                mediaActions = mediaActions,
                onEditContact = {},
            )
        }

    @Test
    fun noteDialog() = check { ContactNoteDialog(ContactNoteEditorStates().values.first(), onEvent = {}) }

    @Test
    fun chatInfoWithId() =
        check {
            ChatInfoScreen(
                state = ChatInfoPreviewData.group.copy(id = -1001234567890),
                media = ProfilePreviewData.media,
                onEvent = {},
                onMediaEvent = {},
                onBack = {},
                mediaActions = mediaActions,
            )
        }

    @Test
    fun members() = check { ChatMembersScreen(ChatInfoPreviewData.membersPage, {}, {}) }

    @Test
    fun community() = check { CommunityScreen(CommunityPreviewData.owner, onEvent = {}, onBack = {}) }

    @Test
    fun communityAddChats() = check { AddChatsContent(CommunityPreviewData.addChats, isDirect = true, onEvent = {}) }

    @Test
    fun welcomeMessages() = check { WelcomeMessagesScreen(WelcomeMessagesPreviewData.on, onEvent = {}, onBack = {}) }

    @Test
    fun welcomeEditor() = check { WelcomeEditorContent(WelcomeMessagesPreviewData.photoEditor, onEvent = {}) }

    @Test
    fun memberTagSheet() = check { MemberTagContent(MemberTagPreviewData.administrator, onEvent = {}) }

    @Test
    fun memberRights() = check { MemberRightsScreen(ChatInfoPreviewData.adminRights, {}, {}) }

    @Test
    fun recentActions() = check { RecentActionsScreen(RecentActionsPreviewData.content, {}, {}) }

    @Test
    fun statistics() = check { StatisticsScreen(StatisticsPreviewData.supergroup, {}, {}) }

    @Test
    fun transferOwnership() =
        check {
            MemberRightsScreen(
                ChatInfoPreviewData.ownerRights,
                onEvent = {},
                onBack = {},
                transfer = ChatInfoPreviewData.transferWrongPassword,
            )
        }

    @Test
    fun chatSettings() = check { ChatSettingsScreen(ChatSettingsPreviewData.channel, {}, {}) }

    @Test
    fun basicGroupSettings() = check { ChatSettingsScreen(ChatSettingsPreviewData.basicGroup, {}, {}) }

    @Test
    fun joinRequests() = check { JoinRequestsScreen(JoinRequestsPreviewData.content, {}, {}) }

    @Test
    fun discussionPicker() = check { DiscussionPickerContent(ChatSettingsPreviewData.pickerGroups, {}) }

    @Test
    fun permissions() = check { ChatPermissionsScreen(ChatInfoPreviewData.permissions, {}, {}) }

    @Test
    fun editInfo() = check { EditChatInfoScreen(ChatInfoPreviewData.editInfo, {}, {}) }

    @Test
    fun inviteLinks() = check { InviteLinksScreen(ChatInfoPreviewData.inviteLinks, {}, {}) }

    @Test
    fun newLink() = check { EditInviteLinkScreen(ChatInfoPreviewData.newLink, {}, {}) }

    private fun check(content: @Composable () -> Unit) {
        composeRule.setContent { BonkiGramTheme(dynamicColor = false) { content() } }
        composeRule.assertAccessible()
    }
}
