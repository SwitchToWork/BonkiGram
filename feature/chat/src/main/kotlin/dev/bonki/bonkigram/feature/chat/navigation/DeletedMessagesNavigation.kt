package dev.bonki.bonkigram.feature.chat.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import dev.bonki.bonkigram.core.navigation.DeletedMessagesRoute
import dev.bonki.bonkigram.feature.chat.ui.deleted.DeletedMessagesRoute as DeletedMessagesScreenRoute

/**
 * Adds the deleted archive of a chat, [DeletedMessagesRoute] (entinyGram FE002, "Keep deleted messages"), to the graph:
 * pushed above the conversation whose "More options" opens it, with the shared axis on X. [onBack] leaves it.
 */
fun NavGraphBuilder.deletedMessagesScreen(onBack: () -> Unit) {
    composable<DeletedMessagesRoute> {
        DeletedMessagesScreenRoute(onBack = onBack)
    }
}

/** Pushes the deleted archive of chat [chatId], unless it is shown already. */
fun NavController.navigateToDeletedMessages(chatId: Long) {
    navigate(DeletedMessagesRoute(chatId)) { launchSingleTop = true }
}
