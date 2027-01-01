package dev.bonki.bonkigram.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import dev.bonki.bonkigram.core.navigation.ChatRoute
import dev.bonki.bonkigram.core.navigation.ForwardRoute
import dev.bonki.bonkigram.core.navigation.MakeStickerRoute
import dev.bonki.bonkigram.core.navigation.MediaViewerRoute
import dev.bonki.bonkigram.core.navigation.ProfilePhotoViewerRoute
import dev.bonki.bonkigram.core.navigation.TextStyleRoute
import dev.bonki.bonkigram.feature.chat.navigation.ForwardNotices
import dev.bonki.bonkigram.feature.chat.navigation.forwardSheet
import dev.bonki.bonkigram.feature.chat.navigation.textStyleSheet
import dev.bonki.bonkigram.feature.media.navigation.makeStickerScreen
import dev.bonki.bonkigram.feature.media.navigation.mediaViewerScreen
import dev.bonki.bonkigram.feature.media.navigation.profilePhotoViewerScreen

/**
 * The media viewer, which closing removes from the back stack only while it is there, and the forward sheet its Forward
 * opens: a dialog above the viewer, which stays below it, and leaves once the sheet closed. After forwarding to one
 * chat, the viewer's snackbar opens that chat in the viewer's place, as the conversation's does: above the
 * conversation the viewer was opened from, so back returns there. "Make a sticker" opens the sticker maker (boards
 * 14a, 14b) in the viewer's place too, which closes back to that conversation. And the same viewer on a user's profile
 * photos, which leads nowhere else.
 */
internal fun NavGraphBuilder.mediaViewer(navController: NavHostController) {
    mediaViewerScreen(
        // The viewer and nothing below it: a second close, e.g. a swipe while its exit plays, does nothing.
        onBack = { navController.popBackStack<MediaViewerRoute>(inclusive = true) },
        onShowInChat = { chatId, messageId -> navController.showMessageInChat(chatId, messageId) },
        onForward = { chatId, messageIds ->
            navController.navigate(ForwardRoute(chatId, messageIds)) { launchSingleTop = true }
        },
        onMakeSticker = { fileId ->
            navController.navigate(MakeStickerRoute(fileId)) { popUpTo<MediaViewerRoute> { inclusive = true } }
        },
        notices = { snackbarHostState ->
            ForwardNotices(snackbarHostState) { chatId ->
                navController.navigate(ChatRoute(chatId)) { popUpTo<MediaViewerRoute> { inclusive = true } }
            }
        },
    )
    profilePhotoViewerScreen(onBack = { navController.popBackStack<ProfilePhotoViewerRoute>(inclusive = true) })
    forwardSheet(onClose = { navController.popBackStack<ForwardRoute>(inclusive = true) })
    textStyleSheet(onClose = { navController.popBackStack<TextStyleRoute>(inclusive = true) })
    makeStickerScreen(onClose = { navController.popBackStack<MakeStickerRoute>(inclusive = true) })
}
