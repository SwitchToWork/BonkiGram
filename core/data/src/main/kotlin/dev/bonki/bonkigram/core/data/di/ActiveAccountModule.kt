package dev.bonki.bonkigram.core.data.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.data.repository.MirroredProxyRepository
import dev.bonki.bonkigram.core.domain.repository.AccentColorRepository
import dev.bonki.bonkigram.core.domain.repository.AccountFreezeRepository
import dev.bonki.bonkigram.core.domain.repository.AccountRepository
import dev.bonki.bonkigram.core.domain.repository.AiTextRepository
import dev.bonki.bonkigram.core.domain.repository.AppLockRepository
import dev.bonki.bonkigram.core.domain.repository.ArchiveSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.AttachmentRepository
import dev.bonki.bonkigram.core.domain.repository.AuthRepository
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
import dev.bonki.bonkigram.core.domain.repository.DirectMessagesTopicRepository
import dev.bonki.bonkigram.core.domain.repository.DownloadsRepository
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
import dev.bonki.bonkigram.core.domain.repository.LocalChatNamesRepository
import dev.bonki.bonkigram.core.domain.repository.LoginEmailRepository
import dev.bonki.bonkigram.core.domain.repository.MentionRepository
import dev.bonki.bonkigram.core.domain.repository.MessageActionRepository
import dev.bonki.bonkigram.core.domain.repository.MessageInteractionRepository
import dev.bonki.bonkigram.core.domain.repository.MessageRepository
import dev.bonki.bonkigram.core.domain.repository.MessageThreadRepository
import dev.bonki.bonkigram.core.domain.repository.MiniAppConsentRepository
import dev.bonki.bonkigram.core.domain.repository.MiniAppRepository
import dev.bonki.bonkigram.core.domain.repository.NetworkUsageRepository
import dev.bonki.bonkigram.core.domain.repository.NotesAndNamesRepository
import dev.bonki.bonkigram.core.domain.repository.NotesLocalChatNamesRepository
import dev.bonki.bonkigram.core.domain.repository.NotificationRepository
import dev.bonki.bonkigram.core.domain.repository.NotificationSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.OauthLoginRepository
import dev.bonki.bonkigram.core.domain.repository.OutgoingMediaRepository
import dev.bonki.bonkigram.core.domain.repository.PasskeyRepository
import dev.bonki.bonkigram.core.domain.repository.PersonalChannelRepository
import dev.bonki.bonkigram.core.domain.repository.PhoneNumberChangeRepository
import dev.bonki.bonkigram.core.domain.repository.PinnedMessageRepository
import dev.bonki.bonkigram.core.domain.repository.PollRepository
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
 * The active account's repositories (`docs/adr/0031-multiple-accounts.md`), for everything outside [AccountComponent]:
 * view models, workers, services and the app's own singletons. Unscoped: each lookup asks [Accounts] again, so a view
 * model made after a switch gets the new account's. One function per repository, hence `TooManyFunctions`.
 */
@Suppress("TooManyFunctions")
@Module
@InstallIn(SingletonComponent::class)
object ActiveAccountModule {
    @Provides
    fun authRepository(accounts: Accounts): AuthRepository = accounts.active.authRepository()

    @Provides
    fun chatCountRepository(accounts: Accounts): ChatCountRepository = accounts.active.chatCountRepository()

    @Provides
    fun chatLockRepository(accounts: Accounts): ChatLockRepository = accounts.active.chatLockRepository()

    @Provides
    fun connectionRepository(accounts: Accounts): ConnectionRepository = accounts.active.connectionRepository()

    @Provides
    fun countryRepository(accounts: Accounts): CountryRepository = accounts.active.countryRepository()

    @Provides
    fun userRepository(accounts: Accounts): UserRepository = accounts.active.userRepository()

    @Provides
    fun fileRepository(accounts: Accounts): FileRepository = accounts.active.fileRepository()

    @Provides
    fun fileStreamRepository(accounts: Accounts): FileStreamRepository = accounts.active.fileStreamRepository()

    @Provides
    fun transferRepository(accounts: Accounts): TransferRepository = accounts.active.transferRepository()

    @Provides
    fun chatRepository(accounts: Accounts): ChatRepository = accounts.active.chatRepository()

    @Provides
    fun messageRepository(accounts: Accounts): MessageRepository = accounts.active.messageRepository()

    @Provides
    fun messageActionRepository(accounts: Accounts): MessageActionRepository = accounts.active.messageActionRepository()

    @Provides
    fun sponsoredMessageRepository(accounts: Accounts): SponsoredMessageRepository =
        accounts.active.sponsoredMessageRepository()

    @Provides
    fun pinnedMessageRepository(accounts: Accounts): PinnedMessageRepository = accounts.active.pinnedMessageRepository()

    @Provides
    fun scheduledMessageRepository(accounts: Accounts): ScheduledMessageRepository =
        accounts.active.scheduledMessageRepository()

    @Provides
    fun forumTopicRepository(accounts: Accounts): ForumTopicRepository = accounts.active.forumTopicRepository()

    @Provides
    fun savedMessagesTopicRepository(accounts: Accounts): SavedMessagesTopicRepository =
        accounts.active.savedMessagesTopicRepository()

    @Provides
    fun directMessagesTopicRepository(accounts: Accounts): DirectMessagesTopicRepository =
        accounts.active.directMessagesTopicRepository()

    @Provides
    fun messageThreadRepository(accounts: Accounts): MessageThreadRepository = accounts.active.messageThreadRepository()

    @Provides
    fun messageInteractionRepository(accounts: Accounts): MessageInteractionRepository =
        accounts.active.messageInteractionRepository()

    @Provides
    fun attachmentRepository(accounts: Accounts): AttachmentRepository = accounts.active.attachmentRepository()

    @Provides
    fun voiceNoteRepository(accounts: Accounts): VoiceNoteRepository = accounts.active.voiceNoteRepository()

    @Provides
    fun videoNoteRepository(accounts: Accounts): VideoNoteRepository = accounts.active.videoNoteRepository()

    @Provides
    fun chatActionRepository(accounts: Accounts): ChatActionRepository = accounts.active.chatActionRepository()

    @Provides
    fun emojiEffectRepository(accounts: Accounts): EmojiEffectRepository = accounts.active.emojiEffectRepository()

    @Provides
    fun chatMediaRepository(accounts: Accounts): ChatMediaRepository = accounts.active.chatMediaRepository()

    @Provides
    fun outgoingMediaRepository(accounts: Accounts): OutgoingMediaRepository = accounts.active.outgoingMediaRepository()

    @Provides
    fun groupRepository(accounts: Accounts): GroupRepository = accounts.active.groupRepository()

    @Provides
    fun searchRepository(accounts: Accounts): SearchRepository = accounts.active.searchRepository()

    @Provides
    fun mentionRepository(accounts: Accounts): MentionRepository = accounts.active.mentionRepository()

    @Provides
    fun unreadPostsRepository(accounts: Accounts): UnreadPostsRepository = accounts.active.unreadPostsRepository()

    @Provides
    fun contactRepository(accounts: Accounts): ContactRepository = accounts.active.contactRepository()

    @Provides
    fun contactSyncRepository(accounts: Accounts): ContactSyncRepository = accounts.active.contactSyncRepository()

    @Provides
    fun chatCreationRepository(accounts: Accounts): ChatCreationRepository = accounts.active.chatCreationRepository()

    @Provides
    fun storageRepository(accounts: Accounts): StorageRepository = accounts.active.storageRepository()

    @Provides
    fun privacyRepository(accounts: Accounts): PrivacyRepository = accounts.active.privacyRepository()

    @Provides
    fun archiveSettingsRepository(accounts: Accounts): ArchiveSettingsRepository =
        accounts.active.archiveSettingsRepository()

    @Provides
    fun blockListRepository(accounts: Accounts): BlockListRepository = accounts.active.blockListRepository()

    @Provides
    fun userProfileRepository(accounts: Accounts): UserProfileRepository = accounts.active.userProfileRepository()

    @Provides
    fun groupInfoRepository(accounts: Accounts): GroupInfoRepository = accounts.active.groupInfoRepository()

    @Provides
    fun groupAdministrationRepository(accounts: Accounts): GroupAdministrationRepository =
        accounts.active.groupAdministrationRepository()

    @Provides
    fun inviteLinkRepository(accounts: Accounts): InviteLinkRepository = accounts.active.inviteLinkRepository()

    @Provides
    fun chatJoinRepository(accounts: Accounts): ChatJoinRepository = accounts.active.chatJoinRepository()

    @Provides
    fun chatBoostRepository(accounts: Accounts): ChatBoostRepository = accounts.active.chatBoostRepository()

    @Provides
    fun storyPostRepository(accounts: Accounts): StoryPostRepository = accounts.active.storyPostRepository()

    @Provides
    fun storyAlbumRepository(accounts: Accounts): StoryAlbumRepository = accounts.active.storyAlbumRepository()

    @Provides
    fun profileMusicRepository(accounts: Accounts): ProfileMusicRepository = accounts.active.profileMusicRepository()

    @Provides
    fun sharedMediaRepository(accounts: Accounts): SharedMediaRepository = accounts.active.sharedMediaRepository()

    @Provides
    fun sessionRepository(accounts: Accounts): SessionRepository = accounts.active.sessionRepository()

    @Provides
    fun chatFolderRepository(accounts: Accounts): ChatFolderRepository = accounts.active.chatFolderRepository()

    @Provides
    fun accountRepository(accounts: Accounts): AccountRepository = accounts.active.accountRepository()

    @Provides
    fun phoneNumberChangeRepository(accounts: Accounts): PhoneNumberChangeRepository =
        accounts.active.phoneNumberChangeRepository()

    @Provides
    fun loginEmailRepository(accounts: Accounts): LoginEmailRepository = accounts.active.loginEmailRepository()

    @Provides
    fun joinRequestRepository(accounts: Accounts): JoinRequestRepository = accounts.active.joinRequestRepository()

    @Provides
    fun chatEventLogRepository(accounts: Accounts): ChatEventLogRepository = accounts.active.chatEventLogRepository()

    @Provides
    fun chatStatisticsRepository(accounts: Accounts): ChatStatisticsRepository =
        accounts.active.chatStatisticsRepository()

    @Provides
    fun chatSettingsRepository(accounts: Accounts): ChatSettingsRepository = accounts.active.chatSettingsRepository()

    @Provides
    fun reactionNotificationRepository(accounts: Accounts): ReactionNotificationRepository =
        accounts.active.reactionNotificationRepository()

    @Provides
    fun accountFreezeRepository(accounts: Accounts): AccountFreezeRepository = accounts.active.accountFreezeRepository()

    @Provides
    fun oauthLoginRepository(accounts: Accounts): OauthLoginRepository = accounts.active.oauthLoginRepository()

    @Provides
    fun quickReactionRepository(accounts: Accounts): QuickReactionRepository = accounts.active.quickReactionRepository()

    @Provides
    fun birthdayRepository(accounts: Accounts): BirthdayRepository = accounts.active.birthdayRepository()

    @Provides
    fun connectedWebsiteRepository(accounts: Accounts): ConnectedWebsiteRepository =
        accounts.active.connectedWebsiteRepository()

    @Provides
    fun passkeyRepository(accounts: Accounts): PasskeyRepository = accounts.active.passkeyRepository()

    @Provides
    fun contactJoinedRepository(accounts: Accounts): ContactJoinedRepository = accounts.active.contactJoinedRepository()

    @Provides
    fun dataOptionsRepository(accounts: Accounts): DataOptionsRepository = accounts.active.dataOptionsRepository()

    @Provides
    fun frequentContactsRepository(accounts: Accounts): FrequentContactsRepository =
        accounts.active.frequentContactsRepository()

    @Provides
    fun personalChannelRepository(accounts: Accounts): PersonalChannelRepository =
        accounts.active.personalChannelRepository()

    /** The active account's proxies, each change made on every account too (owner decision 2026-11-27). */
    @Provides
    fun proxyRepository(repository: MirroredProxyRepository): ProxyRepository = repository

    @Provides
    fun networkUsageRepository(accounts: Accounts): NetworkUsageRepository = accounts.active.networkUsageRepository()

    @Provides
    fun twoStepVerificationRepository(accounts: Accounts): TwoStepVerificationRepository =
        accounts.active.twoStepVerificationRepository()

    @Provides
    fun sendAsRepository(accounts: Accounts): SendAsRepository = accounts.active.sendAsRepository()

    @Provides
    fun chatSearchRepository(accounts: Accounts): ChatSearchRepository = accounts.active.chatSearchRepository()

    @Provides
    fun botButtonRepository(accounts: Accounts): BotButtonRepository = accounts.active.botButtonRepository()

    @Provides
    fun pollRepository(accounts: Accounts): PollRepository = accounts.active.pollRepository()

    @Provides
    fun checklistRepository(accounts: Accounts): ChecklistRepository = accounts.active.checklistRepository()

    @Provides
    fun chatActionBarRepository(accounts: Accounts): ChatActionBarRepository = accounts.active.chatActionBarRepository()

    @Provides
    fun suggestedPostRepository(accounts: Accounts): SuggestedPostRepository = accounts.active.suggestedPostRepository()

    @Provides
    fun giveawayRepository(accounts: Accounts): GiveawayRepository = accounts.active.giveawayRepository()

    @Provides
    fun botInfoRepository(accounts: Accounts): BotInfoRepository = accounts.active.botInfoRepository()

    @Provides
    fun slowModeRepository(accounts: Accounts): SlowModeRepository = accounts.active.slowModeRepository()

    @Provides
    fun linkPreviewRepository(accounts: Accounts): LinkPreviewRepository = accounts.active.linkPreviewRepository()

    @Provides
    fun inlineBotRepository(accounts: Accounts): InlineBotRepository = accounts.active.inlineBotRepository()

    @Provides
    fun miniAppRepository(accounts: Accounts): MiniAppRepository = accounts.active.miniAppRepository()

    @Provides
    fun miniAppConsentRepository(accounts: Accounts): MiniAppConsentRepository =
        accounts.active.miniAppConsentRepository()

    @Provides
    fun secretChatRepository(accounts: Accounts): SecretChatRepository = accounts.active.secretChatRepository()

    @Provides
    fun communityRepository(accounts: Accounts): CommunityRepository = accounts.active.communityRepository()

    @Provides
    fun accentColorRepository(accounts: Accounts): AccentColorRepository = accounts.active.accentColorRepository()

    @Provides
    fun wallpaperRepository(accounts: Accounts): WallpaperRepository = accounts.active.wallpaperRepository()

    @Provides
    fun aiTextRepository(accounts: Accounts): AiTextRepository = accounts.active.aiTextRepository()

    @Provides
    fun stickerSetCreationRepository(accounts: Accounts): StickerSetCreationRepository =
        accounts.active.stickerSetCreationRepository()

    @Provides
    fun stickerMakerRepository(accounts: Accounts): StickerMakerRepository = accounts.active.stickerMakerRepository()

    @Provides
    fun welcomeMessageRepository(accounts: Accounts): WelcomeMessageRepository =
        accounts.active.welcomeMessageRepository()

    @Provides
    fun storyRepository(accounts: Accounts): StoryRepository = accounts.active.storyRepository()

    @Provides
    fun callRepository(accounts: Accounts): CallRepository = accounts.active.callRepository()

    @Provides
    fun callHistoryRepository(accounts: Accounts): CallHistoryRepository = accounts.active.callHistoryRepository()

    @Provides
    fun downloadsRepository(accounts: Accounts): DownloadsRepository = accounts.active.downloadsRepository()

    @Provides
    fun groupCallRepository(accounts: Accounts): GroupCallRepository = accounts.active.groupCallRepository()

    @Provides
    fun conferenceCallRepository(accounts: Accounts): ConferenceCallRepository =
        accounts.active.conferenceCallRepository()

    @Provides
    fun profileRepository(accounts: Accounts): ProfileRepository = accounts.active.profileRepository()

    @Provides
    fun notificationRepository(accounts: Accounts): NotificationRepository = accounts.active.notificationRepository()

    @Provides
    fun notificationSettingsRepository(accounts: Accounts): NotificationSettingsRepository =
        accounts.active.notificationSettingsRepository()

    @Provides
    fun stickerRepository(accounts: Accounts): StickerRepository = accounts.active.stickerRepository()

    @Provides
    fun recentStickersRepository(accounts: Accounts): RecentStickersRepository =
        accounts.active.recentStickersRepository()

    @Provides
    fun emojiSearchRepository(accounts: Accounts): EmojiSearchRepository = accounts.active.emojiSearchRepository()

    @Provides
    fun savedGifRepository(accounts: Accounts): SavedGifRepository = accounts.active.savedGifRepository()

    @Provides
    fun savedMessagesTagRepository(accounts: Accounts): SavedMessagesTagRepository =
        accounts.active.savedMessagesTagRepository()

    @Provides
    fun stickerSetRepository(accounts: Accounts): StickerSetRepository = accounts.active.stickerSetRepository()

    @Provides
    fun linkRepository(accounts: Accounts): LinkRepository = accounts.active.linkRepository()

    @Provides
    fun shareRepository(accounts: Accounts): ShareRepository = accounts.active.shareRepository()

    @Provides
    fun translationRepository(accounts: Accounts): TranslationRepository = accounts.active.translationRepository()

    @Provides
    fun transcriptRepository(accounts: Accounts): TranscriptRepository = accounts.active.transcriptRepository()

    @Provides
    fun reminderRepository(accounts: Accounts): ReminderRepository = accounts.active.reminderRepository()

    @Provides
    fun birthdayReminderRepository(accounts: Accounts): BirthdayReminderRepository =
        accounts.active.birthdayReminderRepository()

    @Provides
    fun chatNoteRepository(accounts: Accounts): ChatNoteRepository = accounts.active.chatNoteRepository()

    @Provides
    fun unansweredDismissalRepository(accounts: Accounts): UnansweredDismissalRepository =
        accounts.active.unansweredDismissalRepository()

    @Provides
    fun chatOpeningsRepository(accounts: Accounts): ChatOpeningsRepository = accounts.active.chatOpeningsRepository()

    /** The active account's own names for chats, while the setting shows them (`REQUIREMENTS.md` FR-X20). */
    @Provides
    fun localChatNamesRepository(
        accounts: Accounts,
        notesAndNames: NotesAndNamesRepository,
    ): LocalChatNamesRepository = NotesLocalChatNamesRepository(accounts.active.chatNoteRepository(), notesAndNames)

    @Provides
    fun bookmarkRepository(accounts: Accounts): BookmarkRepository = accounts.active.bookmarkRepository()

    @Provides
    fun snippetRepository(accounts: Accounts): SnippetRepository = accounts.active.snippetRepository()

    @Provides
    fun keywordHitRepository(accounts: Accounts): KeywordHitRepository = accounts.active.keywordHitRepository()

    @Provides
    fun customEmojiRepository(accounts: Accounts): CustomEmojiRepository = accounts.active.customEmojiRepository()

    @Provides
    fun chatExportRepository(accounts: Accounts): ChatExportRepository = accounts.active.chatExportRepository()

    @Provides
    fun chatExporter(accounts: Accounts): ChatExporter = accounts.active.chatExporter()

    @Provides
    fun pushRepository(accounts: Accounts): PushRepository = accounts.active.pushRepository()
}
