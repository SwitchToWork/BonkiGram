package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreLocalPinnedChatsRepository
import dev.bonki.bonkigram.core.domain.repository.LocalPinnedChatsRepository

/** Chats pinned beyond Telegram's limit on this device (entinyGram's unlimited pinned chats), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface LocalPinnedChatsModule {
    @Binds
    fun localPinnedChatsRepository(repository: DataStoreLocalPinnedChatsRepository): LocalPinnedChatsRepository
}
