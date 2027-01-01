package dev.bonki.bonkigram.feature.settings.navigation

import androidx.navigation.NavGraphBuilder
import dev.bonki.bonkigram.core.navigation.AppearanceRoute
import dev.bonki.bonkigram.core.navigation.ChatAppearanceRoute
import dev.bonki.bonkigram.core.navigation.ChatsShownFirstRoute
import dev.bonki.bonkigram.core.navigation.CleanupRoute
import dev.bonki.bonkigram.core.navigation.ColorThemeRoute
import dev.bonki.bonkigram.core.navigation.MessageMenuRoute
import dev.bonki.bonkigram.core.navigation.MutedWordsRoute
import dev.bonki.bonkigram.core.navigation.QuickReactionRoute
import dev.bonki.bonkigram.core.navigation.RaiseToListenRoute
import dev.bonki.bonkigram.core.navigation.SettingsChatsRoute
import dev.bonki.bonkigram.core.navigation.SnippetsRoute
import dev.bonki.bonkigram.core.navigation.SwipeActionsRoute
import dev.bonki.bonkigram.core.navigation.SwipeToReplyRoute
import dev.bonki.bonkigram.core.navigation.TranscriptionSettingsRoute
import dev.bonki.bonkigram.core.navigation.WallpaperRoute
import dev.bonki.bonkigram.feature.settings.ui.chats.ChatsPagePages
import dev.bonki.bonkigram.feature.settings.ui.chats.ChatsPageRoute
import dev.bonki.bonkigram.feature.settings.ui.messagemenu.MessageMenuPageRoute
import dev.bonki.bonkigram.feature.settings.ui.swipereply.SwipeToReplyPageRoute
import dev.bonki.bonkigram.feature.settings.ui.wallpaper.WallpaperPageRoute
import dev.bonki.bonkigram.feature.settings.ui.AppearanceRoute as AppearanceScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.ChatAppearanceRoute as ChatAppearanceScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.ColorThemeRoute as ColorThemeScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.chatlist.SwipeActionsRoute as SwipeActionsScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.cleanup.CleanupRoute as CleanupScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.mutedwords.MutedWordsRoute as MutedWordsScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.raisetolisten.RaiseToListenRoute as RaiseToListenScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.reactions.QuickReactionRoute as QuickReactionScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.shownfirst.ChatsShownFirstRoute as ChatsShownFirstScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.snippets.SnippetsRoute as SnippetsScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.transcription.TranscriptionSettingsRoute as TranscriptionSettingsScreenRoute

/** Appearance and Chats, and the pages they open with [onOpen]; [onBack] leaves each. */
internal fun NavGraphBuilder.appearanceAndChatPages(
    onOpen: (route: Any) -> Unit,
    onBack: () -> Unit,
) {
    appearancePages(onOpen, onBack)
    chatPages(onOpen, onBack)
}

/** Appearance and the pages it opens with [onOpen]: the Theme page, Chat appearance and the wallpaper page. */
private fun NavGraphBuilder.appearancePages(
    onOpen: (route: Any) -> Unit,
    onBack: () -> Unit,
) {
    settingsPage<AppearanceRoute> {
        AppearanceScreenRoute(
            onOpenColorTheme = { onOpen(ColorThemeRoute) },
            onOpenChatAppearance = { onOpen(ChatAppearanceRoute) },
            onOpenWallpaper = { onOpen(WallpaperRoute) },
            onBack = onBack,
        )
    }
    settingsPage<ColorThemeRoute> { ColorThemeScreenRoute(onBack = onBack) }
    settingsPage<ChatAppearanceRoute> {
        ChatAppearanceScreenRoute(onOpenWallpaper = { onOpen(WallpaperRoute) }, onBack = onBack)
    }
    settingsPage<WallpaperRoute> { WallpaperPageRoute(chatId = null, onBack = onBack) }
}

/**
 * The Chats page and the pages it opens with [onOpen]: Double-tap to react, Swipe to reply, Message menu, Snippets,
 * voice message transcription, Raise to listen, Swipe actions, Chats shown first, Muted words and Cleanup suggestions.
 */
private fun NavGraphBuilder.chatPages(
    onOpen: (route: Any) -> Unit,
    onBack: () -> Unit,
) {
    settingsPage<SettingsChatsRoute> {
        ChatsPageRoute(
            pages =
                ChatsPagePages(
                    onOpenQuickReaction = { onOpen(QuickReactionRoute) },
                    onOpenSwipeToReply = { onOpen(SwipeToReplyRoute) },
                    onOpenMessageMenu = { onOpen(MessageMenuRoute) },
                    onOpenSnippets = { onOpen(SnippetsRoute) },
                    onOpenTranscription = { onOpen(TranscriptionSettingsRoute) },
                    onOpenSwipeActions = { onOpen(SwipeActionsRoute) },
                    onOpenShownFirst = { onOpen(ChatsShownFirstRoute) },
                    onOpenRaiseToListen = { onOpen(RaiseToListenRoute) },
                    onOpenMutedWords = { onOpen(MutedWordsRoute) },
                    onOpenCleanup = { onOpen(CleanupRoute) },
                ),
            onBack = onBack,
        )
    }
    settingsPage<QuickReactionRoute> { QuickReactionScreenRoute(onBack = onBack) }
    settingsPage<SwipeToReplyRoute> { SwipeToReplyPageRoute(onBack = onBack) }
    settingsPage<MessageMenuRoute> { MessageMenuPageRoute(onBack = onBack) }
    settingsPage<RaiseToListenRoute> { RaiseToListenScreenRoute(onBack = onBack) }
    settingsPage<SwipeActionsRoute> { SwipeActionsScreenRoute(onBack = onBack) }
    settingsPage<ChatsShownFirstRoute> { ChatsShownFirstScreenRoute(onBack = onBack) }
    settingsPage<TranscriptionSettingsRoute> { TranscriptionSettingsScreenRoute(onBack = onBack) }
    settingsPage<SnippetsRoute> { SnippetsScreenRoute(onBack = onBack) }
    settingsPage<MutedWordsRoute> { MutedWordsScreenRoute(onBack = onBack) }
    settingsPage<CleanupRoute> { CleanupScreenRoute(onBack = onBack) }
}
