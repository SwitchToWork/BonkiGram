package dev.bonki.bonkigram.feature.profile.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import dev.bonki.bonkigram.core.navigation.PollStatisticsRoute
import dev.bonki.bonkigram.core.ui.wallpaper.ChatColorsTheme
import dev.bonki.bonkigram.feature.profile.chatinfo.stats.PollStatisticsRoute as PollStatisticsScreenRoute

/**
 * Adds a poll's statistics page, [PollStatisticsRoute], to the graph: pushed above the conversation whose poll's
 * message actions open it with [navigateToPollStatistics], in its colors ([ChatColorsTheme]). [onBack]
 * leaves it.
 */
fun NavGraphBuilder.pollStatisticsScreen(onBack: () -> Unit) {
    composable<PollStatisticsRoute> { entry ->
        ChatColorsTheme(entry.toRoute<PollStatisticsRoute>().chatId) { PollStatisticsScreenRoute(onBack = onBack) }
    }
}

/** Pushes the statistics of the poll of message [messageId] in chat [chatId], unless they show already. */
fun NavController.navigateToPollStatistics(
    chatId: Long,
    messageId: Long,
) {
    navigate(PollStatisticsRoute(chatId, messageId)) { launchSingleTop = true }
}
