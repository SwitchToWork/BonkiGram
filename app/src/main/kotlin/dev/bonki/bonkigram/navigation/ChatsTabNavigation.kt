package dev.bonki.bonkigram.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import dagger.hilt.android.EntryPointAccessors
import dev.bonki.bonkigram.core.navigation.ArchiveRoute
import dev.bonki.bonkigram.core.navigation.ChatRoute
import dev.bonki.bonkigram.core.navigation.ChatsRoute
import dev.bonki.bonkigram.core.navigation.NewChatRoute
import dev.bonki.bonkigram.core.ui.transition.ProvideNavAnimatedVisibilityScope
import dev.bonki.bonkigram.feature.chat.navigation.navigateToScheduledMessages
import dev.bonki.bonkigram.feature.chats.navigation.ChatListHeaderActions
import dev.bonki.bonkigram.feature.chats.navigation.GlobalSearchState
import dev.bonki.bonkigram.feature.contacts.navigation.navigateToEditContact
import dev.bonki.bonkigram.feature.media.navigation.navigateToNewStory
import dev.bonki.bonkigram.feature.media.navigation.navigateToProfilePhoto
import dev.bonki.bonkigram.feature.media.navigation.navigateToStoryViewer
import dev.bonki.bonkigram.feature.miniapp.navigation.navigateToMiniApp
import dev.bonki.bonkigram.feature.settings.navigation.navigateToChatWallpaper
import dev.bonki.bonkigram.ui.ChatTapEntryPoint
import dev.bonki.bonkigram.ui.ChatsListDetail

/**
 * The Chats tab, [ChatsRoute]: the chat list beside the conversation and a page ([ChatsListDetail]); a chat opens with
 * [openChat], at a message or in a forum topic pushed as its chat would be, and media with [openMedia]. [chatComing]
 * says another app asked for a chat that has not reached the tab yet.
 */
internal fun NavGraphBuilder.chatsTab(
    navController: NavHostController,
    search: GlobalSearchState,
    headerActions: ChatListHeaderActions?,
    openChat: (chatId: Long) -> Unit,
    openMedia: (chatId: Long, messageId: Long) -> Unit,
    chatComing: () -> Boolean = { false },
) {
    val openMessage = { chatId: Long, messageId: Long ->
        navController.navigate(ChatRoute(chatId, messageId)) { launchSingleTop = true }
    }
    // The Chats tab lays out the chat list and the conversation side by side on expanded windows, and a profile or
    // an info page beside them on extra-large ones.
    composable<ChatsRoute> { entry ->
        val request by entry.savedStateHandle.chatToShow().collectAsStateWithLifecycle()
        val context = LocalContext.current
        val prefetch =
            remember(context) {
                EntryPointAccessors
                    .fromApplication(context.applicationContext, ChatTapEntryPoint::class.java)
                    .prefetchChatHistory()
            }
        // The conversation in the detail pane shares its media with the viewer, as the pushed one does.
        ProvideNavAnimatedVisibilityScope(this) {
            ChatsListDetail(
                search = search,
                headerActions = headerActions,
                onOpenArchive = { navController.navigate(ArchiveRoute) { launchSingleTop = true } },
                onOpenChat = { chatId, messageId ->
                    if (messageId == null) openChat(chatId) else openMessage(chatId, messageId)
                },
                onOpenMedia = openMedia,
                onOpenNewChat = { navController.navigate(NewChatRoute) { launchSingleTop = true } },
                onOpenProfile = navController::navigateToProfile,
                onOpenChatInfo = navController::navigateToChatInfo,
                onEditContact = navController::navigateToEditContact,
                onOpenStory = navController::navigateToStoryViewer,
                onNewStory = navController::navigateToNewStory,
                onEditFolder = navController::navigateToFolderEditor,
                chatToShow = request.toChatToShow(),
                onChatShown = { entry.savedStateHandle.chatShown() },
                chatComing = chatComing,
                onOpenScheduledMessages = navController::navigateToScheduledMessages,
                onOpenWallpaper = navController::navigateToChatWallpaper,
                onOpenMiniApp = navController::navigateToMiniApp,
                onOpenProfilePhoto = navController::navigateToProfilePhoto,
                onOpenTopic = navController::navigateToTopic,
                prefetch = prefetch,
            )
        }
    }
}
