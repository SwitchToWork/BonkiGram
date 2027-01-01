package dev.bonki.bonkigram.feature.profile.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import dev.bonki.bonkigram.core.navigation.AddMembersRoute
import dev.bonki.bonkigram.core.navigation.ChatBoostRoute
import dev.bonki.bonkigram.core.navigation.ChatExportRoute
import dev.bonki.bonkigram.core.navigation.ChatInfoRoute
import dev.bonki.bonkigram.core.navigation.ChatMembersRoute
import dev.bonki.bonkigram.core.navigation.ChatPermissionsRoute
import dev.bonki.bonkigram.core.navigation.ChatSettingsRoute
import dev.bonki.bonkigram.core.navigation.ChatStatisticsRoute
import dev.bonki.bonkigram.core.navigation.CommunityRoute
import dev.bonki.bonkigram.core.navigation.EditChatInfoRoute
import dev.bonki.bonkigram.core.navigation.EditInviteLinkRoute
import dev.bonki.bonkigram.core.navigation.InviteLinksRoute
import dev.bonki.bonkigram.core.navigation.JoinRequestsRoute
import dev.bonki.bonkigram.core.navigation.MemberRightsRoute
import dev.bonki.bonkigram.core.navigation.RecentActionsRoute
import dev.bonki.bonkigram.core.navigation.WelcomeMessagesRoute
import dev.bonki.bonkigram.core.ui.transition.AvatarTransformKey
import dev.bonki.bonkigram.core.ui.transition.ProvideNavAnimatedVisibilityScope
import dev.bonki.bonkigram.core.ui.transition.avatarTransformTarget
import dev.bonki.bonkigram.core.ui.wallpaper.ChatColorsTheme
import dev.bonki.bonkigram.feature.profile.chatinfo.ChatInfoNavigation
import dev.bonki.bonkigram.feature.profile.chatinfo.ChatInfoPage
import dev.bonki.bonkigram.feature.profile.chatinfo.INVITE_LINKS_CHANGED_RESULT
import dev.bonki.bonkigram.feature.profile.chatinfo.MEMBERS_CHANGED_RESULT
import dev.bonki.bonkigram.feature.profile.chatinfo.community.CommunityScreenRoute
import dev.bonki.bonkigram.feature.profile.ui.ProfileStoriesSlot
import dev.bonki.bonkigram.feature.profile.chatinfo.ChatBoostRoute as ChatBoostScreenRoute
import dev.bonki.bonkigram.feature.profile.chatinfo.ChatInfoRoute as ChatInfoScreenRoute
import dev.bonki.bonkigram.feature.profile.chatinfo.ChatMembersRoute as ChatMembersScreenRoute
import dev.bonki.bonkigram.feature.profile.chatinfo.ChatPermissionsRoute as ChatPermissionsScreenRoute
import dev.bonki.bonkigram.feature.profile.chatinfo.EditChatInfoRoute as EditChatInfoScreenRoute
import dev.bonki.bonkigram.feature.profile.chatinfo.EditInviteLinkRoute as EditInviteLinkScreenRoute
import dev.bonki.bonkigram.feature.profile.chatinfo.InviteLinksRoute as InviteLinksScreenRoute
import dev.bonki.bonkigram.feature.profile.chatinfo.MemberRightsRoute as MemberRightsScreenRoute
import dev.bonki.bonkigram.feature.profile.chatinfo.actions.RecentActionsRoute as RecentActionsScreenRoute
import dev.bonki.bonkigram.feature.profile.chatinfo.requests.JoinRequestsRoute as JoinRequestsScreenRoute
import dev.bonki.bonkigram.feature.profile.chatinfo.settings.ChatSettingsRoute as ChatSettingsScreenRoute
import dev.bonki.bonkigram.feature.profile.chatinfo.stats.StatisticsRoute as StatisticsScreenRoute
import dev.bonki.bonkigram.feature.profile.chatinfo.welcome.WelcomeMessagesRoute as WelcomeMessagesScreenRoute

/**
 * Adds the info page of a group or channel, [ChatInfoRoute] (`REQUIREMENTS.md` FR-P3, FR-P4), and the pages it opens
 * to the graph, each pushed above the one before: the members ([ChatMembersRoute]), a member's rights
 * ([MemberRightsRoute]), editing the title and description ([EditChatInfoRoute]), the settings ([ChatSettingsRoute]),
 * the permissions ([ChatPermissionsRoute]), the join requests ([JoinRequestsRoute]), the welcome messages
 * ([WelcomeMessagesRoute]), the recent actions
 * ([RecentActionsRoute]), the statistics ([ChatStatisticsRoute]), the invite links
 * ([InviteLinksRoute], [EditInviteLinkRoute]) and the boosts ([ChatBoostRoute], also from a boost link). "Export chat"
 * opens `:feature:chat`'s [ChatExportRoute], which the `NavHost` must hold too. [onOpen] pushes one of those routes,
 * [onBack] leaves the page shown. [onLeft] runs once the user left or deleted the chat, which is gone from the lists.
 * [onOpenChat] opens a chat (a mention, a removed channel), [onOpenProfile] a member's profile, and [onOpenMedia] /
 * [onOpenMessage] the shared media as the profile's do. A rights page or link editor that saved goes back through
 * [NavController.popBackStackAfterGroupChange], so the page below reads its list again. [stories], where given, is a
 * channel's Stories tab before its shared media's. The pages have the colors of the chat ([ChatColorsTheme]); a
 * community's, which lists several, keeps the app's.
 */
@Suppress("LongParameterList") // The app's navigation from the info page.
fun NavGraphBuilder.chatInfoScreens(
    onOpen: (route: Any) -> Unit,
    onBack: () -> Unit,
    onLeft: () -> Unit,
    onOpenChat: (chatId: Long) -> Unit,
    onOpenProfile: (userId: Long) -> Unit,
    onOpenMedia: (chatId: Long, messageId: Long) -> Unit,
    onOpenMessage: (chatId: Long, messageId: Long) -> Unit,
    onSaved: () -> Unit,
    stories: ProfileStoriesSlot? = null,
) {
    composable<ChatInfoRoute> { entry ->
        val chatId = entry.toRoute<ChatInfoRoute>().chatId
        // It grows out of the conversation's avatar, and shrinks back into it.
        ProvideNavAnimatedVisibilityScope(this) {
            ChatColorsTheme(chatId) {
                ChatInfoScreenRoute(
                    modifier = Modifier.avatarTransformTarget(AvatarTransformKey.chatInfo(chatId)),
                    navigation =
                        ChatInfoNavigation(
                            onBack = onBack,
                            onLeft = onLeft,
                            onOpenChat = onOpenChat,
                            onOpenProfile = onOpenProfile,
                            onOpenMembers = { filter -> onOpen(ChatMembersRoute(chatId, filter.name)) },
                            onOpenPage = { page -> onOpen(page.route(chatId)) },
                            onOpenMedia = onOpenMedia,
                            onOpenMessage = onOpenMessage,
                            onOpenCommunity = { communityId -> onOpen(CommunityRoute(communityId)) },
                            onAddMembers = { isChannel -> onOpen(AddMembersRoute(chatId, isChannel)) },
                        ),
                    stories = stories,
                )
            }
        }
    }
    chatPage(ChatMembersRoute::chatId) { chatId ->
        ChatMembersScreenRoute(
            onBack = onBack,
            onOpenProfile = onOpenProfile,
            onOpenChat = onOpenChat,
            onOpenRights = { userId, restrict -> onOpen(MemberRightsRoute(chatId, userId, restrict)) },
            onAddMembers = { isChannel -> onOpen(AddMembersRoute(chatId, isChannel)) },
        )
    }
    chatPage(MemberRightsRoute::chatId) { MemberRightsScreenRoute(onBack = onBack, onSaved = onSaved) }
    chatPage(EditChatInfoRoute::chatId) { EditChatInfoScreenRoute(onBack = onBack) }
    chatPage(ChatPermissionsRoute::chatId) { ChatPermissionsScreenRoute(onBack = onBack) }
    administrationPages(onBack, onOpenChat, onOpenProfile)
    chatPage(InviteLinksRoute::chatId) { chatId ->
        val results = savedStateHandle
        val changed by results.getStateFlow(INVITE_LINKS_CHANGED_RESULT, false).collectAsStateWithLifecycle()
        InviteLinksScreenRoute(
            onBack = onBack,
            onOpenEditor = { link -> onOpen(EditInviteLinkRoute(chatId, link)) },
            refresh = changed,
            onRefreshed = { results[INVITE_LINKS_CHANGED_RESULT] = false },
        )
    }
    chatPage(EditInviteLinkRoute::chatId) { EditInviteLinkScreenRoute(onBack = onBack, onSaved = onSaved) }
    chatPage(ChatBoostRoute::chatId) { ChatBoostScreenRoute(onBack = onBack) }
    composable<CommunityRoute> { CommunityScreenRoute(onBack = onBack, onOpenChat = onOpenChat) }
    chatPage(WelcomeMessagesRoute::chatId) { WelcomeMessagesScreenRoute(onBack = onBack) }
}

/** Adds a [page] of one chat, [chatId] of its route, in the colors of the chat's conversation ([ChatColorsTheme]). */
private inline fun <reified T : Any> NavGraphBuilder.chatPage(
    crossinline chatId: (route: T) -> Long,
    crossinline page: @Composable NavBackStackEntry.(chatId: Long) -> Unit,
) {
    composable<T> { entry ->
        val id = remember(entry) { chatId(entry.toRoute<T>()) }
        ChatColorsTheme(id) { entry.page(id) }
    }
}

/** The route of [this] page of chat [chatId]. */
private fun ChatInfoPage.route(chatId: Long): Any =
    when (this) {
        ChatInfoPage.EditInfo -> EditChatInfoRoute(chatId)
        ChatInfoPage.Settings -> ChatSettingsRoute(chatId)
        ChatInfoPage.Permissions -> ChatPermissionsRoute(chatId)
        ChatInfoPage.InviteLinks -> InviteLinksRoute(chatId)
        ChatInfoPage.JoinRequests -> JoinRequestsRoute(chatId)
        ChatInfoPage.WelcomeMessages -> WelcomeMessagesRoute(chatId)
        ChatInfoPage.RecentActions -> RecentActionsRoute(chatId)
        ChatInfoPage.Statistics -> ChatStatisticsRoute(chatId)
        ChatInfoPage.Boosts -> ChatBoostRoute(chatId)
        ChatInfoPage.Export -> ChatExportRoute(chatId)
    }

/**
 * The settings, the join requests, the recent actions and the statistics of a group or channel, above its info page.
 */
private fun NavGraphBuilder.administrationPages(
    onBack: () -> Unit,
    onOpenChat: (chatId: Long) -> Unit,
    onOpenProfile: (userId: Long) -> Unit,
) {
    chatPage(JoinRequestsRoute::chatId) { JoinRequestsScreenRoute(onBack = onBack, onOpenProfile = onOpenProfile) }
    chatPage(RecentActionsRoute::chatId) { RecentActionsScreenRoute(onBack = onBack, onOpenProfile = onOpenProfile) }
    chatPage(ChatStatisticsRoute::chatId) { StatisticsScreenRoute(onBack = onBack, onOpenProfile = onOpenProfile) }
    chatPage(ChatSettingsRoute::chatId) { ChatSettingsScreenRoute(onBack = onBack, onOpenChat = onOpenChat) }
}

/**
 * Leaves a member's rights page or the link editor once it saved, back to the members or the invite links below it,
 * which then read their list again: a result in that page's saved state, as Navigation returns results.
 */
fun NavController.popBackStackAfterGroupChange() {
    previousBackStackEntry?.savedStateHandle?.let { below ->
        below[MEMBERS_CHANGED_RESULT] = true
        below[INVITE_LINKS_CHANGED_RESULT] = true
    }
    popBackStack()
}
