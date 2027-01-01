package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreArchiveRowRepository
import dev.bonki.bonkigram.core.datastore.DataStoreChatListSettingsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreChatsShownFirstRepository
import dev.bonki.bonkigram.core.datastore.DataStoreComposerSettingsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreDoubleTapSettingsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreHiddenPinsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreHiddenTranslateBarsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreRecentEmojiRepository
import dev.bonki.bonkigram.core.datastore.DataStoreStickerSettingsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreWelcomePackRepository
import dev.bonki.bonkigram.core.domain.repository.ArchiveRowRepository
import dev.bonki.bonkigram.core.domain.repository.ChatListSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.ChatsShownFirstRepository
import dev.bonki.bonkigram.core.domain.repository.ComposerSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.DoubleTapSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.HiddenPinsRepository
import dev.bonki.bonkigram.core.domain.repository.HiddenTranslateBarsRepository
import dev.bonki.bonkigram.core.domain.repository.RecentEmojiRepository
import dev.bonki.bonkigram.core.domain.repository.StickerSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.WelcomePackRepository

/**
 * The repositories of the settings file ([DataStoreModule]) that conversations and the chat list read: the composer's,
 * the bars', the chat list's own settings, the archive row's, the chats the forward and share sheets show first, and
 * the stickers' (suggestions, looping).
 * Those of what the screen shows of the user's chats are [ChatPrivacyModule]'s.
 */
@Module
@InstallIn(SingletonComponent::class)
interface ChatPreferencesModule {
    @Binds
    fun composerSettingsRepository(repository: DataStoreComposerSettingsRepository): ComposerSettingsRepository

    @Binds
    fun doubleTapSettingsRepository(repository: DataStoreDoubleTapSettingsRepository): DoubleTapSettingsRepository

    @Binds
    fun recentEmojiRepository(repository: DataStoreRecentEmojiRepository): RecentEmojiRepository

    @Binds
    fun hiddenPinsRepository(repository: DataStoreHiddenPinsRepository): HiddenPinsRepository

    @Binds
    fun archiveRowRepository(repository: DataStoreArchiveRowRepository): ArchiveRowRepository

    @Binds
    fun hiddenTranslateBarsRepository(repository: DataStoreHiddenTranslateBarsRepository): HiddenTranslateBarsRepository

    @Binds
    fun welcomePackRepository(repository: DataStoreWelcomePackRepository): WelcomePackRepository

    @Binds
    fun chatListSettingsRepository(repository: DataStoreChatListSettingsRepository): ChatListSettingsRepository

    @Binds
    fun chatsShownFirstRepository(repository: DataStoreChatsShownFirstRepository): ChatsShownFirstRepository

    @Binds
    fun stickerSettingsRepository(repository: DataStoreStickerSettingsRepository): StickerSettingsRepository
}
