package dev.bonki.bonkigram.core.data.di

import dagger.Binds
import dagger.Module
import dagger.hilt.migration.DisableInstallInCheck
import dev.bonki.bonkigram.core.data.emoji.AndroidEmojiCatalogRepository
import dev.bonki.bonkigram.core.data.export.DocumentChatExporter
import dev.bonki.bonkigram.core.data.repository.AndroidBatterySaverRepository
import dev.bonki.bonkigram.core.data.repository.AndroidDeviceContactsRepository
import dev.bonki.bonkigram.core.data.repository.AndroidDeviceLanguageDetector
import dev.bonki.bonkigram.core.data.repository.AndroidDeviceLocationRepository
import dev.bonki.bonkigram.core.data.repository.AndroidNetworkRepository
import dev.bonki.bonkigram.core.data.repository.AndroidPickedPhotoRepository
import dev.bonki.bonkigram.core.data.repository.AndroidSharedStorageRepository
import dev.bonki.bonkigram.core.data.repository.DefaultAppLockRepository
import dev.bonki.bonkigram.core.data.repository.DefaultAutoDownloadPolicy
import dev.bonki.bonkigram.core.data.repository.DefaultChatLockRepository
import dev.bonki.bonkigram.core.data.repository.DefaultPowerSavingPolicy
import dev.bonki.bonkigram.core.data.repository.FileBirthdayReminderRepository
import dev.bonki.bonkigram.core.data.repository.FileBookmarkRepository
import dev.bonki.bonkigram.core.data.repository.FileChatNoteRepository
import dev.bonki.bonkigram.core.data.repository.FileChatOpeningsRepository
import dev.bonki.bonkigram.core.data.repository.FileMiniAppConsentRepository
import dev.bonki.bonkigram.core.data.repository.FileReminderRepository
import dev.bonki.bonkigram.core.data.repository.FileSnippetRepository
import dev.bonki.bonkigram.core.data.repository.FileTranscriptRepository
import dev.bonki.bonkigram.core.data.repository.FileUnansweredDismissalRepository
import dev.bonki.bonkigram.core.data.repository.LocalRecentStickersRepository
import dev.bonki.bonkigram.core.data.repository.TdlibAccentColorRepository
import dev.bonki.bonkigram.core.data.repository.TdlibAccountFreezeRepository
import dev.bonki.bonkigram.core.data.repository.TdlibAccountRepository
import dev.bonki.bonkigram.core.data.repository.TdlibAiTextRepository
import dev.bonki.bonkigram.core.data.repository.TdlibArchiveSettingsRepository
import dev.bonki.bonkigram.core.data.repository.TdlibAttachmentRepository
import dev.bonki.bonkigram.core.data.repository.TdlibAuthRepository
import dev.bonki.bonkigram.core.data.repository.TdlibBirthdayRepository
import dev.bonki.bonkigram.core.data.repository.TdlibBlockListRepository
import dev.bonki.bonkigram.core.data.repository.TdlibBotButtonRepository
import dev.bonki.bonkigram.core.data.repository.TdlibBotInfoRepository
import dev.bonki.bonkigram.core.data.repository.TdlibCallHistoryRepository
import dev.bonki.bonkigram.core.data.repository.TdlibCallRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatActionBarRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatActionRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatBoostRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatCountRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatCreationRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatEventLogRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatExportRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatFolderRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatJoinRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatMediaRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatSearchRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatSettingsRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChatStatisticsRepository
import dev.bonki.bonkigram.core.data.repository.TdlibChecklistRepository
import dev.bonki.bonkigram.core.data.repository.TdlibCommunityRepository
import dev.bonki.bonkigram.core.data.repository.TdlibConferenceCallRepository
import dev.bonki.bonkigram.core.data.repository.TdlibConnectedWebsiteRepository
import dev.bonki.bonkigram.core.data.repository.TdlibConnectionRepository
import dev.bonki.bonkigram.core.data.repository.TdlibContactJoinedRepository
import dev.bonki.bonkigram.core.data.repository.TdlibContactRepository
import dev.bonki.bonkigram.core.data.repository.TdlibContactSyncRepository
import dev.bonki.bonkigram.core.data.repository.TdlibCountryRepository
import dev.bonki.bonkigram.core.data.repository.TdlibCustomEmojiRepository
import dev.bonki.bonkigram.core.data.repository.TdlibDataOptionsRepository
import dev.bonki.bonkigram.core.data.repository.TdlibDirectMessagesTopicRepository
import dev.bonki.bonkigram.core.data.repository.TdlibDownloadsRepository
import dev.bonki.bonkigram.core.data.repository.TdlibEmojiEffectRepository
import dev.bonki.bonkigram.core.data.repository.TdlibEmojiSearchRepository
import dev.bonki.bonkigram.core.data.repository.TdlibFileRepository
import dev.bonki.bonkigram.core.data.repository.TdlibFileStreamRepository
import dev.bonki.bonkigram.core.data.repository.TdlibForumTopicRepository
import dev.bonki.bonkigram.core.data.repository.TdlibFrequentContactsRepository
import dev.bonki.bonkigram.core.data.repository.TdlibGiveawayRepository
import dev.bonki.bonkigram.core.data.repository.TdlibGroupAdministrationRepository
import dev.bonki.bonkigram.core.data.repository.TdlibGroupCallRepository
import dev.bonki.bonkigram.core.data.repository.TdlibGroupInfoRepository
import dev.bonki.bonkigram.core.data.repository.TdlibGroupRepository
import dev.bonki.bonkigram.core.data.repository.TdlibInlineBotRepository
import dev.bonki.bonkigram.core.data.repository.TdlibInviteLinkRepository
import dev.bonki.bonkigram.core.data.repository.TdlibJoinRequestRepository
import dev.bonki.bonkigram.core.data.repository.TdlibKeywordHitRepository
import dev.bonki.bonkigram.core.data.repository.TdlibLinkPreviewRepository
import dev.bonki.bonkigram.core.data.repository.TdlibLinkRepository
import dev.bonki.bonkigram.core.data.repository.TdlibLoginEmailRepository
import dev.bonki.bonkigram.core.data.repository.TdlibMentionRepository
import dev.bonki.bonkigram.core.data.repository.TdlibMessageActionRepository
import dev.bonki.bonkigram.core.data.repository.TdlibMessageInteractionRepository
import dev.bonki.bonkigram.core.data.repository.TdlibMessageRepository
import dev.bonki.bonkigram.core.data.repository.TdlibMessageThreadRepository
import dev.bonki.bonkigram.core.data.repository.TdlibMiniAppRepository
import dev.bonki.bonkigram.core.data.repository.TdlibNetworkUsageRepository
import dev.bonki.bonkigram.core.data.repository.TdlibNotificationRepository
import dev.bonki.bonkigram.core.data.repository.TdlibNotificationSettingsRepository
import dev.bonki.bonkigram.core.data.repository.TdlibOauthLoginRepository
import dev.bonki.bonkigram.core.data.repository.TdlibOutgoingMediaRepository
import dev.bonki.bonkigram.core.data.repository.TdlibPasskeyRepository
import dev.bonki.bonkigram.core.data.repository.TdlibPersonalChannelRepository
import dev.bonki.bonkigram.core.data.repository.TdlibPhoneNumberChangeRepository
import dev.bonki.bonkigram.core.data.repository.TdlibPinnedMessageRepository
import dev.bonki.bonkigram.core.data.repository.TdlibPollRepository
import dev.bonki.bonkigram.core.data.repository.TdlibPrivacyRepository
import dev.bonki.bonkigram.core.data.repository.TdlibProfileMusicRepository
import dev.bonki.bonkigram.core.data.repository.TdlibProfileRepository
import dev.bonki.bonkigram.core.data.repository.TdlibProxyRepository
import dev.bonki.bonkigram.core.data.repository.TdlibPushRepository
import dev.bonki.bonkigram.core.data.repository.TdlibQuickReactionRepository
import dev.bonki.bonkigram.core.data.repository.TdlibReactionNotificationRepository
import dev.bonki.bonkigram.core.data.repository.TdlibSavedGifRepository
import dev.bonki.bonkigram.core.data.repository.TdlibSavedMessagesTagRepository
import dev.bonki.bonkigram.core.data.repository.TdlibSavedMessagesTopicRepository
import dev.bonki.bonkigram.core.data.repository.TdlibScheduledMessageRepository
import dev.bonki.bonkigram.core.data.repository.TdlibSearchRepository
import dev.bonki.bonkigram.core.data.repository.TdlibSecretChatRepository
import dev.bonki.bonkigram.core.data.repository.TdlibSendAsRepository
import dev.bonki.bonkigram.core.data.repository.TdlibSessionRepository
import dev.bonki.bonkigram.core.data.repository.TdlibShareRepository
import dev.bonki.bonkigram.core.data.repository.TdlibSharedMediaRepository
import dev.bonki.bonkigram.core.data.repository.TdlibSlowModeRepository
import dev.bonki.bonkigram.core.data.repository.TdlibSponsoredMessageRepository
import dev.bonki.bonkigram.core.data.repository.TdlibStickerMakerRepository
import dev.bonki.bonkigram.core.data.repository.TdlibStickerRepository
import dev.bonki.bonkigram.core.data.repository.TdlibStickerSetCreationRepository
import dev.bonki.bonkigram.core.data.repository.TdlibStickerSetRepository
import dev.bonki.bonkigram.core.data.repository.TdlibStorageRepository
import dev.bonki.bonkigram.core.data.repository.TdlibStoryAlbumRepository
import dev.bonki.bonkigram.core.data.repository.TdlibStoryPostRepository
import dev.bonki.bonkigram.core.data.repository.TdlibStoryRepository
import dev.bonki.bonkigram.core.data.repository.TdlibSuggestedPostRepository
import dev.bonki.bonkigram.core.data.repository.TdlibTransferRepository
import dev.bonki.bonkigram.core.data.repository.TdlibTranslationRepository
import dev.bonki.bonkigram.core.data.repository.TdlibTwoStepVerificationRepository
import dev.bonki.bonkigram.core.data.repository.TdlibUnreadPostsRepository
import dev.bonki.bonkigram.core.data.repository.TdlibUserProfileRepository
import dev.bonki.bonkigram.core.data.repository.TdlibUserRepository
import dev.bonki.bonkigram.core.data.repository.TdlibVideoNoteRepository
import dev.bonki.bonkigram.core.data.repository.TdlibVoiceNoteRepository
import dev.bonki.bonkigram.core.data.repository.TdlibWallpaperRepository
import dev.bonki.bonkigram.core.data.repository.TdlibWelcomeMessageRepository
import dev.bonki.bonkigram.core.domain.repository.AccentColorRepository
import dev.bonki.bonkigram.core.domain.repository.AccountFreezeRepository
import dev.bonki.bonkigram.core.domain.repository.AccountRepository
import dev.bonki.bonkigram.core.domain.repository.AiTextRepository
import dev.bonki.bonkigram.core.domain.repository.AppLockRepository
import dev.bonki.bonkigram.core.domain.repository.ArchiveSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.AttachmentRepository
import dev.bonki.bonkigram.core.domain.repository.AuthRepository
import dev.bonki.bonkigram.core.domain.repository.AutoDownloadPolicy
import dev.bonki.bonkigram.core.domain.repository.BatterySaverRepository
import dev.bonki.bonkigram.core.domain.repository.BirthdayReminderRepository
import dev.bonki.bonkigram.core.domain.repository.BirthdayRepository
import dev.bonki.bonkigram.core.domain.repository.BlockListRepository
import dev.bonki.bonkigram.core.domain.repository.BookmarkRepository
import dev.bonki.bonkigram.core.domain.repository.BotButtonRepository
import dev.bonki.bonkigram.core.domain.repository.BotInfoRepository
import dev.bonki.bonkigram.core.domain.repository.CallHistoryRepository
import dev.bonki.bonkigram.core.domain.repository.CallRepository
import dev.bonki.bonkigram.core.domain.repository.ChatActionBarRepository
import dev.bonki.bonkigram.core.domain.repository.ChatActionRepository
import dev.bonki.bonkigram.core.domain.repository.ChatBoostRepository
import dev.bonki.bonkigram.core.domain.repository.ChatCountRepository
import dev.bonki.bonkigram.core.domain.repository.ChatCreationRepository
import dev.bonki.bonkigram.core.domain.repository.ChatEventLogRepository
import dev.bonki.bonkigram.core.domain.repository.ChatExportRepository
import dev.bonki.bonkigram.core.domain.repository.ChatExporter
import dev.bonki.bonkigram.core.domain.repository.ChatFolderRepository
import dev.bonki.bonkigram.core.domain.repository.ChatJoinRepository
import dev.bonki.bonkigram.core.domain.repository.ChatLockRepository
import dev.bonki.bonkigram.core.domain.repository.ChatMediaRepository
import dev.bonki.bonkigram.core.domain.repository.ChatNoteRepository
import dev.bonki.bonkigram.core.domain.repository.ChatOpeningsRepository
import dev.bonki.bonkigram.core.domain.repository.ChatRepository
import dev.bonki.bonkigram.core.domain.repository.ChatSearchRepository
import dev.bonki.bonkigram.core.domain.repository.ChatSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.ChatStatisticsRepository
import dev.bonki.bonkigram.core.domain.repository.ChecklistRepository
import dev.bonki.bonkigram.core.domain.repository.CommunityRepository
import dev.bonki.bonkigram.core.domain.repository.ConferenceCallRepository
import dev.bonki.bonkigram.core.domain.repository.ConnectedWebsiteRepository
import dev.bonki.bonkigram.core.domain.repository.ConnectionRepository
import dev.bonki.bonkigram.core.domain.repository.ContactJoinedRepository
import dev.bonki.bonkigram.core.domain.repository.ContactRepository
import dev.bonki.bonkigram.core.domain.repository.ContactSyncRepository
import dev.bonki.bonkigram.core.domain.repository.CountryRepository
import dev.bonki.bonkigram.core.domain.repository.CustomEmojiRepository
import dev.bonki.bonkigram.core.domain.repository.DataOptionsRepository
import dev.bonki.bonkigram.core.domain.repository.DeviceContactsRepository
import dev.bonki.bonkigram.core.domain.repository.DeviceLanguageDetector
import dev.bonki.bonkigram.core.domain.repository.DeviceLocationRepository
import dev.bonki.bonkigram.core.domain.repository.DirectMessagesTopicRepository
import dev.bonki.bonkigram.core.domain.repository.DownloadsRepository
import dev.bonki.bonkigram.core.domain.repository.EmojiCatalogRepository
import dev.bonki.bonkigram.core.domain.repository.EmojiEffectRepository
import dev.bonki.bonkigram.core.domain.repository.EmojiSearchRepository
import dev.bonki.bonkigram.core.domain.repository.FileRepository
import dev.bonki.bonkigram.core.domain.repository.FileStreamRepository
import dev.bonki.bonkigram.core.domain.repository.ForumTopicRepository
import dev.bonki.bonkigram.core.domain.repository.FrequentContactsRepository
import dev.bonki.bonkigram.core.domain.repository.GiveawayRepository
import dev.bonki.bonkigram.core.domain.repository.GroupAdministrationRepository
import dev.bonki.bonkigram.core.domain.repository.GroupCallRepository
import dev.bonki.bonkigram.core.domain.repository.GroupInfoRepository
import dev.bonki.bonkigram.core.domain.repository.GroupRepository
import dev.bonki.bonkigram.core.domain.repository.InlineBotRepository
import dev.bonki.bonkigram.core.domain.repository.InviteLinkRepository
import dev.bonki.bonkigram.core.domain.repository.JoinRequestRepository
import dev.bonki.bonkigram.core.domain.repository.KeywordHitRepository
import dev.bonki.bonkigram.core.domain.repository.LinkPreviewRepository
import dev.bonki.bonkigram.core.domain.repository.LinkRepository
import dev.bonki.bonkigram.core.domain.repository.LoginEmailRepository
import dev.bonki.bonkigram.core.domain.repository.MentionRepository
import dev.bonki.bonkigram.core.domain.repository.MessageActionRepository
import dev.bonki.bonkigram.core.domain.repository.MessageInteractionRepository
import dev.bonki.bonkigram.core.domain.repository.MessageRepository
import dev.bonki.bonkigram.core.domain.repository.MessageThreadRepository
import dev.bonki.bonkigram.core.domain.repository.MiniAppConsentRepository
import dev.bonki.bonkigram.core.domain.repository.MiniAppRepository
import dev.bonki.bonkigram.core.domain.repository.NetworkRepository
import dev.bonki.bonkigram.core.domain.repository.NetworkUsageRepository
import dev.bonki.bonkigram.core.domain.repository.NotificationRepository
import dev.bonki.bonkigram.core.domain.repository.NotificationSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.OauthLoginRepository
import dev.bonki.bonkigram.core.domain.repository.OutgoingMediaRepository
import dev.bonki.bonkigram.core.domain.repository.PasskeyRepository
import dev.bonki.bonkigram.core.domain.repository.PersonalChannelRepository
import dev.bonki.bonkigram.core.domain.repository.PhoneNumberChangeRepository
import dev.bonki.bonkigram.core.domain.repository.PickedPhotoRepository
import dev.bonki.bonkigram.core.domain.repository.PinnedMessageRepository
import dev.bonki.bonkigram.core.domain.repository.PollRepository
import dev.bonki.bonkigram.core.domain.repository.PowerSavingPolicy
import dev.bonki.bonkigram.core.domain.repository.PrivacyRepository
import dev.bonki.bonkigram.core.domain.repository.ProfileMusicRepository
import dev.bonki.bonkigram.core.domain.repository.ProfileRepository
import dev.bonki.bonkigram.core.domain.repository.ProxyRepository
import dev.bonki.bonkigram.core.domain.repository.PushRepository
import dev.bonki.bonkigram.core.domain.repository.QuickReactionRepository
import dev.bonki.bonkigram.core.domain.repository.ReactionNotificationRepository
import dev.bonki.bonkigram.core.domain.repository.RecentStickersRepository
import dev.bonki.bonkigram.core.domain.repository.ReminderRepository
import dev.bonki.bonkigram.core.domain.repository.SavedGifRepository
import dev.bonki.bonkigram.core.domain.repository.SavedMessagesTagRepository
import dev.bonki.bonkigram.core.domain.repository.SavedMessagesTopicRepository
import dev.bonki.bonkigram.core.domain.repository.ScheduledMessageRepository
import dev.bonki.bonkigram.core.domain.repository.SearchRepository
import dev.bonki.bonkigram.core.domain.repository.SecretChatRepository
import dev.bonki.bonkigram.core.domain.repository.SendAsRepository
import dev.bonki.bonkigram.core.domain.repository.SessionRepository
import dev.bonki.bonkigram.core.domain.repository.ShareRepository
import dev.bonki.bonkigram.core.domain.repository.SharedMediaRepository
import dev.bonki.bonkigram.core.domain.repository.SharedStorageRepository
import dev.bonki.bonkigram.core.domain.repository.SlowModeRepository
import dev.bonki.bonkigram.core.domain.repository.SnippetRepository
import dev.bonki.bonkigram.core.domain.repository.SponsoredMessageRepository
import dev.bonki.bonkigram.core.domain.repository.StickerMakerRepository
import dev.bonki.bonkigram.core.domain.repository.StickerRepository
import dev.bonki.bonkigram.core.domain.repository.StickerSetCreationRepository
import dev.bonki.bonkigram.core.domain.repository.StickerSetRepository
import dev.bonki.bonkigram.core.domain.repository.StorageRepository
import dev.bonki.bonkigram.core.domain.repository.StoryAlbumRepository
import dev.bonki.bonkigram.core.domain.repository.StoryPostRepository
import dev.bonki.bonkigram.core.domain.repository.StoryRepository
import dev.bonki.bonkigram.core.domain.repository.SuggestedPostRepository
import dev.bonki.bonkigram.core.domain.repository.TranscriptRepository
import dev.bonki.bonkigram.core.domain.repository.TransferRepository
import dev.bonki.bonkigram.core.domain.repository.TranslationRepository
import dev.bonki.bonkigram.core.domain.repository.TwoStepVerificationRepository
import dev.bonki.bonkigram.core.domain.repository.UnansweredDismissalRepository
import dev.bonki.bonkigram.core.domain.repository.UnreadPostsRepository
import dev.bonki.bonkigram.core.domain.repository.UserProfileRepository
import dev.bonki.bonkigram.core.domain.repository.UserRepository
import dev.bonki.bonkigram.core.domain.repository.VideoNoteRepository
import dev.bonki.bonkigram.core.domain.repository.VoiceNoteRepository
import dev.bonki.bonkigram.core.domain.repository.WallpaperRepository
import dev.bonki.bonkigram.core.domain.repository.WelcomeMessageRepository

/**
 * Binds each account's repositories to their interfaces, in [AccountComponent] (`docs/adr/0031-multiple-accounts.md`).
 * Caching ones also join the set in [UpdateCacheModule]; [ActiveAccountModule] hands the active account's to the rest
 * of the app; what belongs to the device is bound in [DeviceModule]. One binding per repository, hence
 * `TooManyFunctions` is suppressed.
 */
@Suppress("TooManyFunctions")
@Module
@DisableInstallInCheck
interface RepositoryModule {
    @Binds
    fun authRepository(repository: TdlibAuthRepository): AuthRepository

    @Binds
    fun chatCountRepository(repository: TdlibChatCountRepository): ChatCountRepository

    @Binds
    fun chatLockRepository(repository: DefaultChatLockRepository): ChatLockRepository

    @Binds
    fun connectionRepository(repository: TdlibConnectionRepository): ConnectionRepository

    @Binds
    fun countryRepository(repository: TdlibCountryRepository): CountryRepository

    @Binds
    fun userRepository(repository: TdlibUserRepository): UserRepository

    @Binds
    fun fileRepository(repository: TdlibFileRepository): FileRepository

    @Binds
    fun fileStreamRepository(repository: TdlibFileStreamRepository): FileStreamRepository

    @Binds
    fun transferRepository(repository: TdlibTransferRepository): TransferRepository

    @Binds
    fun chatRepository(repository: TdlibChatRepository): ChatRepository

    @Binds
    fun messageRepository(repository: TdlibMessageRepository): MessageRepository

    @Binds
    fun messageActionRepository(repository: TdlibMessageActionRepository): MessageActionRepository

    @Binds
    fun sponsoredMessageRepository(repository: TdlibSponsoredMessageRepository): SponsoredMessageRepository

    @Binds
    fun pinnedMessageRepository(repository: TdlibPinnedMessageRepository): PinnedMessageRepository

    @Binds
    fun scheduledMessageRepository(repository: TdlibScheduledMessageRepository): ScheduledMessageRepository

    @Binds
    fun forumTopicRepository(repository: TdlibForumTopicRepository): ForumTopicRepository

    @Binds
    fun savedMessagesTopicRepository(repository: TdlibSavedMessagesTopicRepository): SavedMessagesTopicRepository

    @Binds
    fun directMessagesTopicRepository(repository: TdlibDirectMessagesTopicRepository): DirectMessagesTopicRepository

    @Binds
    fun messageThreadRepository(repository: TdlibMessageThreadRepository): MessageThreadRepository

    @Binds
    fun messageInteractionRepository(repository: TdlibMessageInteractionRepository): MessageInteractionRepository

    @Binds
    fun attachmentRepository(repository: TdlibAttachmentRepository): AttachmentRepository

    @Binds
    fun voiceNoteRepository(repository: TdlibVoiceNoteRepository): VoiceNoteRepository

    @Binds
    fun videoNoteRepository(repository: TdlibVideoNoteRepository): VideoNoteRepository

    @Binds
    fun chatActionRepository(repository: TdlibChatActionRepository): ChatActionRepository

    @Binds
    fun emojiEffectRepository(repository: TdlibEmojiEffectRepository): EmojiEffectRepository

    @Binds
    fun chatMediaRepository(repository: TdlibChatMediaRepository): ChatMediaRepository

    @Binds
    fun outgoingMediaRepository(repository: TdlibOutgoingMediaRepository): OutgoingMediaRepository

    @Binds
    fun groupRepository(repository: TdlibGroupRepository): GroupRepository

    @Binds
    fun searchRepository(repository: TdlibSearchRepository): SearchRepository

    @Binds
    fun mentionRepository(repository: TdlibMentionRepository): MentionRepository

    @Binds
    fun unreadPostsRepository(repository: TdlibUnreadPostsRepository): UnreadPostsRepository

    @Binds
    fun contactRepository(repository: TdlibContactRepository): ContactRepository

    @Binds
    fun contactSyncRepository(repository: TdlibContactSyncRepository): ContactSyncRepository

    @Binds
    fun chatCreationRepository(repository: TdlibChatCreationRepository): ChatCreationRepository

    @Binds
    fun storageRepository(repository: TdlibStorageRepository): StorageRepository

    @Binds
    fun privacyRepository(repository: TdlibPrivacyRepository): PrivacyRepository

    @Binds
    fun archiveSettingsRepository(repository: TdlibArchiveSettingsRepository): ArchiveSettingsRepository

    @Binds
    fun blockListRepository(repository: TdlibBlockListRepository): BlockListRepository

    @Binds
    fun userProfileRepository(repository: TdlibUserProfileRepository): UserProfileRepository

    @Binds
    fun groupInfoRepository(repository: TdlibGroupInfoRepository): GroupInfoRepository

    @Binds
    fun groupAdministrationRepository(repository: TdlibGroupAdministrationRepository): GroupAdministrationRepository

    @Binds
    fun inviteLinkRepository(repository: TdlibInviteLinkRepository): InviteLinkRepository

    @Binds
    fun chatJoinRepository(repository: TdlibChatJoinRepository): ChatJoinRepository

    @Binds
    fun chatBoostRepository(repository: TdlibChatBoostRepository): ChatBoostRepository

    @Binds
    fun storyPostRepository(repository: TdlibStoryPostRepository): StoryPostRepository

    @Binds
    fun storyAlbumRepository(repository: TdlibStoryAlbumRepository): StoryAlbumRepository

    @Binds
    fun profileMusicRepository(repository: TdlibProfileMusicRepository): ProfileMusicRepository

    @Binds
    fun sharedMediaRepository(repository: TdlibSharedMediaRepository): SharedMediaRepository

    @Binds
    fun sessionRepository(repository: TdlibSessionRepository): SessionRepository

    @Binds
    fun chatFolderRepository(repository: TdlibChatFolderRepository): ChatFolderRepository

    @Binds
    fun accountRepository(repository: TdlibAccountRepository): AccountRepository

    @Binds
    fun phoneNumberChangeRepository(repository: TdlibPhoneNumberChangeRepository): PhoneNumberChangeRepository

    @Binds
    fun loginEmailRepository(repository: TdlibLoginEmailRepository): LoginEmailRepository

    @Binds
    fun joinRequestRepository(repository: TdlibJoinRequestRepository): JoinRequestRepository

    @Binds
    fun chatEventLogRepository(repository: TdlibChatEventLogRepository): ChatEventLogRepository

    @Binds
    fun chatStatisticsRepository(repository: TdlibChatStatisticsRepository): ChatStatisticsRepository

    @Binds
    fun chatSettingsRepository(repository: TdlibChatSettingsRepository): ChatSettingsRepository

    @Binds
    fun reactionNotificationRepository(repository: TdlibReactionNotificationRepository): ReactionNotificationRepository

    @Binds
    fun accountFreezeRepository(repository: TdlibAccountFreezeRepository): AccountFreezeRepository

    @Binds
    fun oauthLoginRepository(repository: TdlibOauthLoginRepository): OauthLoginRepository

    @Binds
    fun quickReactionRepository(repository: TdlibQuickReactionRepository): QuickReactionRepository

    @Binds
    fun birthdayRepository(repository: TdlibBirthdayRepository): BirthdayRepository

    @Binds
    fun connectedWebsiteRepository(repository: TdlibConnectedWebsiteRepository): ConnectedWebsiteRepository

    @Binds
    fun passkeyRepository(repository: TdlibPasskeyRepository): PasskeyRepository

    @Binds
    fun contactJoinedRepository(repository: TdlibContactJoinedRepository): ContactJoinedRepository

    @Binds
    fun dataOptionsRepository(repository: TdlibDataOptionsRepository): DataOptionsRepository

    @Binds
    fun frequentContactsRepository(repository: TdlibFrequentContactsRepository): FrequentContactsRepository

    @Binds
    fun personalChannelRepository(repository: TdlibPersonalChannelRepository): PersonalChannelRepository

    @Binds
    fun proxyRepository(repository: TdlibProxyRepository): ProxyRepository

    @Binds
    fun networkUsageRepository(repository: TdlibNetworkUsageRepository): NetworkUsageRepository

    @Binds
    fun twoStepVerificationRepository(repository: TdlibTwoStepVerificationRepository): TwoStepVerificationRepository

    @Binds
    fun sendAsRepository(repository: TdlibSendAsRepository): SendAsRepository

    @Binds
    fun chatSearchRepository(repository: TdlibChatSearchRepository): ChatSearchRepository

    @Binds
    fun botButtonRepository(repository: TdlibBotButtonRepository): BotButtonRepository

    @Binds
    fun pollRepository(repository: TdlibPollRepository): PollRepository

    @Binds
    fun checklistRepository(repository: TdlibChecklistRepository): ChecklistRepository

    @Binds
    fun chatActionBarRepository(repository: TdlibChatActionBarRepository): ChatActionBarRepository

    @Binds
    fun suggestedPostRepository(repository: TdlibSuggestedPostRepository): SuggestedPostRepository

    @Binds
    fun giveawayRepository(repository: TdlibGiveawayRepository): GiveawayRepository

    @Binds
    fun botInfoRepository(repository: TdlibBotInfoRepository): BotInfoRepository

    @Binds
    fun slowModeRepository(repository: TdlibSlowModeRepository): SlowModeRepository

    @Binds
    fun linkPreviewRepository(repository: TdlibLinkPreviewRepository): LinkPreviewRepository

    @Binds
    fun inlineBotRepository(repository: TdlibInlineBotRepository): InlineBotRepository

    @Binds
    fun miniAppRepository(repository: TdlibMiniAppRepository): MiniAppRepository

    @Binds
    fun miniAppConsentRepository(repository: FileMiniAppConsentRepository): MiniAppConsentRepository

    @Binds
    fun secretChatRepository(repository: TdlibSecretChatRepository): SecretChatRepository

    @Binds
    fun communityRepository(repository: TdlibCommunityRepository): CommunityRepository

    @Binds
    fun accentColorRepository(repository: TdlibAccentColorRepository): AccentColorRepository

    @Binds
    fun wallpaperRepository(repository: TdlibWallpaperRepository): WallpaperRepository

    @Binds
    fun aiTextRepository(repository: TdlibAiTextRepository): AiTextRepository

    @Binds
    fun stickerSetCreationRepository(repository: TdlibStickerSetCreationRepository): StickerSetCreationRepository

    @Binds
    fun stickerMakerRepository(repository: TdlibStickerMakerRepository): StickerMakerRepository

    @Binds
    fun welcomeMessageRepository(repository: TdlibWelcomeMessageRepository): WelcomeMessageRepository

    @Binds
    fun storyRepository(repository: TdlibStoryRepository): StoryRepository

    @Binds
    fun callRepository(repository: TdlibCallRepository): CallRepository

    @Binds
    fun callHistoryRepository(repository: TdlibCallHistoryRepository): CallHistoryRepository

    @Binds
    fun downloadsRepository(repository: TdlibDownloadsRepository): DownloadsRepository

    @Binds
    fun groupCallRepository(repository: TdlibGroupCallRepository): GroupCallRepository

    @Binds
    fun conferenceCallRepository(repository: TdlibConferenceCallRepository): ConferenceCallRepository

    @Binds
    fun profileRepository(repository: TdlibProfileRepository): ProfileRepository

    @Binds
    fun notificationRepository(repository: TdlibNotificationRepository): NotificationRepository

    @Binds
    fun notificationSettingsRepository(repository: TdlibNotificationSettingsRepository): NotificationSettingsRepository

    @Binds
    fun stickerRepository(repository: TdlibStickerRepository): StickerRepository

    @Binds
    fun recentStickersRepository(repository: LocalRecentStickersRepository): RecentStickersRepository

    @Binds
    fun emojiSearchRepository(repository: TdlibEmojiSearchRepository): EmojiSearchRepository

    @Binds
    fun savedGifRepository(repository: TdlibSavedGifRepository): SavedGifRepository

    @Binds
    fun savedMessagesTagRepository(repository: TdlibSavedMessagesTagRepository): SavedMessagesTagRepository

    @Binds
    fun stickerSetRepository(repository: TdlibStickerSetRepository): StickerSetRepository

    @Binds
    fun linkRepository(repository: TdlibLinkRepository): LinkRepository

    @Binds
    fun shareRepository(repository: TdlibShareRepository): ShareRepository

    @Binds
    fun translationRepository(repository: TdlibTranslationRepository): TranslationRepository

    @Binds
    fun transcriptRepository(repository: FileTranscriptRepository): TranscriptRepository

    @Binds
    fun reminderRepository(repository: FileReminderRepository): ReminderRepository

    @Binds
    fun birthdayReminderRepository(repository: FileBirthdayReminderRepository): BirthdayReminderRepository

    @Binds
    fun chatNoteRepository(repository: FileChatNoteRepository): ChatNoteRepository

    @Binds
    fun unansweredDismissalRepository(repository: FileUnansweredDismissalRepository): UnansweredDismissalRepository

    @Binds
    fun chatOpeningsRepository(repository: FileChatOpeningsRepository): ChatOpeningsRepository

    @Binds
    fun bookmarkRepository(repository: FileBookmarkRepository): BookmarkRepository

    @Binds
    fun snippetRepository(repository: FileSnippetRepository): SnippetRepository

    @Binds
    fun keywordHitRepository(repository: TdlibKeywordHitRepository): KeywordHitRepository

    @Binds
    fun customEmojiRepository(repository: TdlibCustomEmojiRepository): CustomEmojiRepository

    @Binds
    fun chatExportRepository(repository: TdlibChatExportRepository): ChatExportRepository

    @Binds
    fun chatExporter(exporter: DocumentChatExporter): ChatExporter

    @Binds
    fun pushRepository(repository: TdlibPushRepository): PushRepository
}
