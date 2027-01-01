package dev.bonki.bonkigram.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import dev.bonki.bonkigram.core.navigation.ChatRoute
import dev.bonki.bonkigram.core.navigation.NewChannelRoute
import dev.bonki.bonkigram.core.navigation.NewChatRoute
import dev.bonki.bonkigram.core.navigation.NewGroupRoute
import dev.bonki.bonkigram.feature.chats.navigation.newChannelScreens
import dev.bonki.bonkigram.feature.chats.navigation.newChatScreen
import dev.bonki.bonkigram.feature.chats.navigation.newGroupScreens
import dev.bonki.bonkigram.feature.contacts.navigation.navigateToNewContact

/**
 * New chat and the flows it opens, creating a group or a channel. A contact's chat takes the New chat screen's place,
 * so back returns to the chat list rather than to a picker that has done its job. So does a new group's or channel's,
 * in place of the New chat screen and the flow that created it.
 */
internal fun NavGraphBuilder.newChatScreens(navController: NavHostController) {
    val openChatInPlaceOfNewChat = { chatId: Long ->
        navController.navigate(ChatRoute(chatId)) {
            popUpTo<NewChatRoute> { inclusive = true }
            launchSingleTop = true
        }
    }
    newChatScreen(
        onBack = { navController.popBackStack() },
        onOpenChat = openChatInPlaceOfNewChat,
        onNewGroup = { navController.navigate(NewGroupRoute) { launchSingleTop = true } },
        onNewChannel = { navController.navigate(NewChannelRoute) { launchSingleTop = true } },
        onAddContact = { navController.navigateToNewContact() },
    )
    newGroupScreens(navController, onOpenChat = openChatInPlaceOfNewChat)
    newChannelScreens(navController, onOpenChat = openChatInPlaceOfNewChat)
}
