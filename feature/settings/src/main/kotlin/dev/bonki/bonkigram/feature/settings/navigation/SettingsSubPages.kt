package dev.bonki.bonkigram.feature.settings.navigation

import dev.bonki.bonkigram.core.domain.model.AutoDownloadNetwork
import dev.bonki.bonkigram.core.domain.model.PrivacySetting
import dev.bonki.bonkigram.core.navigation.AutoDeleteRoute
import dev.bonki.bonkigram.core.navigation.AutoDownloadRoute
import dev.bonki.bonkigram.core.navigation.BlockedUsersRoute
import dev.bonki.bonkigram.core.navigation.ChatAppearanceRoute
import dev.bonki.bonkigram.core.navigation.ChatsShownFirstRoute
import dev.bonki.bonkigram.core.navigation.CleanupRoute
import dev.bonki.bonkigram.core.navigation.ColorThemeRoute
import dev.bonki.bonkigram.core.navigation.ConnectedWebsitesRoute
import dev.bonki.bonkigram.core.navigation.DeleteAccountRoute
import dev.bonki.bonkigram.core.navigation.FolderTabsRoute
import dev.bonki.bonkigram.core.navigation.LockedChatsRoute
import dev.bonki.bonkigram.core.navigation.LoginEmailRoute
import dev.bonki.bonkigram.core.navigation.MessageMenuRoute
import dev.bonki.bonkigram.core.navigation.MutedWordsRoute
import dev.bonki.bonkigram.core.navigation.NetworkUsageRoute
import dev.bonki.bonkigram.core.navigation.NewChatPrivacyRoute
import dev.bonki.bonkigram.core.navigation.OpenSourceLicensesRoute
import dev.bonki.bonkigram.core.navigation.PasscodeLockRoute
import dev.bonki.bonkigram.core.navigation.PasskeysRoute
import dev.bonki.bonkigram.core.navigation.PersonalChannelRoute
import dev.bonki.bonkigram.core.navigation.PrivacyScreenRoute
import dev.bonki.bonkigram.core.navigation.PrivacySettingRoute
import dev.bonki.bonkigram.core.navigation.ProfileColorRoute
import dev.bonki.bonkigram.core.navigation.ProxiesRoute
import dev.bonki.bonkigram.core.navigation.QuickReactionRoute
import dev.bonki.bonkigram.core.navigation.RaiseToListenRoute
import dev.bonki.bonkigram.core.navigation.ReactionNotificationsRoute
import dev.bonki.bonkigram.core.navigation.SnippetsRoute
import dev.bonki.bonkigram.core.navigation.StickerSetListRoute
import dev.bonki.bonkigram.core.navigation.StickersRoute
import dev.bonki.bonkigram.core.navigation.SwipeActionsRoute
import dev.bonki.bonkigram.core.navigation.SwipeToReplyRoute
import dev.bonki.bonkigram.core.navigation.TranscriptionSettingsRoute
import dev.bonki.bonkigram.core.navigation.TwoStepVerificationRoute
import dev.bonki.bonkigram.core.navigation.UpdateRoute
import dev.bonki.bonkigram.core.navigation.WallpaperRoute
import dev.bonki.bonkigram.feature.settings.ui.SettingsSubPage

/** The route of the page settings search opens above its parent page, as that parent opens it. */
internal val SettingsSubPage.route: Any
    get() =
        when (this) {
            SettingsSubPage.ColorTheme -> ColorThemeRoute
            SettingsSubPage.ChatAppearance -> ChatAppearanceRoute
            SettingsSubPage.ChatWallpaper -> WallpaperRoute
            SettingsSubPage.DoubleTapReaction -> QuickReactionRoute
            SettingsSubPage.SwipeToReply -> SwipeToReplyRoute
            SettingsSubPage.MessageMenu -> MessageMenuRoute
            SettingsSubPage.SwipeActions -> SwipeActionsRoute
            SettingsSubPage.ChatsShownFirst -> ChatsShownFirstRoute
            SettingsSubPage.MutedWords -> MutedWordsRoute
            SettingsSubPage.Cleanup -> CleanupRoute
            SettingsSubPage.Snippets -> SnippetsRoute
            SettingsSubPage.Transcription -> TranscriptionSettingsRoute
            SettingsSubPage.RaiseToListen -> RaiseToListenRoute
            SettingsSubPage.FolderTabs -> FolderTabsRoute
            SettingsSubPage.PrivacyScreen -> PrivacyScreenRoute
            SettingsSubPage.TrendingStickers -> StickerSetListRoute(archived = false, emoji = false)
            SettingsSubPage.ArchivedStickers -> StickerSetListRoute(archived = true, emoji = false)
            SettingsSubPage.CustomEmoji -> StickersRoute(emoji = true)
            SettingsSubPage.ReactionNotifications -> ReactionNotificationsRoute
            SettingsSubPage.AutoDownloadMobile -> AutoDownloadRoute(AutoDownloadNetwork.Mobile.name)
            SettingsSubPage.AutoDownloadWiFi -> AutoDownloadRoute(AutoDownloadNetwork.WiFi.name)
            SettingsSubPage.AutoDownloadRoaming -> AutoDownloadRoute(AutoDownloadNetwork.Roaming.name)
            SettingsSubPage.Proxies -> ProxiesRoute
            SettingsSubPage.NetworkUsage -> NetworkUsageRoute
            SettingsSubPage.Licenses -> OpenSourceLicensesRoute
            SettingsSubPage.Update -> UpdateRoute
            SettingsSubPage.LastSeen -> privacy(PrivacySetting.LastSeen)
            SettingsSubPage.PhoneNumberPrivacy -> privacy(PrivacySetting.PhoneNumber)
            SettingsSubPage.ProfilePhotoPrivacy -> privacy(PrivacySetting.ProfilePhoto)
            SettingsSubPage.BioPrivacy -> privacy(PrivacySetting.Bio)
            SettingsSubPage.BirthdayPrivacy -> privacy(PrivacySetting.Birthdate)
            SettingsSubPage.ForwardedMessagesPrivacy -> privacy(PrivacySetting.ForwardedMessages)
            SettingsSubPage.CallsPrivacy -> privacy(PrivacySetting.Calls)
            SettingsSubPage.InvitationsPrivacy -> privacy(PrivacySetting.ChatInvites)
            SettingsSubPage.VoiceMessagesPrivacy -> privacy(PrivacySetting.VoiceMessages)
            SettingsSubPage.NewChats -> NewChatPrivacyRoute
            SettingsSubPage.BlockedUsers -> BlockedUsersRoute
            SettingsSubPage.Websites -> ConnectedWebsitesRoute
            SettingsSubPage.Passkeys -> PasskeysRoute
            SettingsSubPage.TwoStepVerification -> TwoStepVerificationRoute
            SettingsSubPage.PasscodeLock -> PasscodeLockRoute
            SettingsSubPage.LockedChats -> LockedChatsRoute
            SettingsSubPage.AutoDelete -> AutoDeleteRoute
            SettingsSubPage.DeleteAccount -> DeleteAccountRoute
            SettingsSubPage.LoginEmail -> LoginEmailRoute
            SettingsSubPage.PersonalChannel -> PersonalChannelRoute
            SettingsSubPage.ProfileColor -> ProfileColorRoute
        }

private fun privacy(setting: PrivacySetting) = PrivacySettingRoute(setting.name)
