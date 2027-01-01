package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreUnreadFirstRepository
import dev.bonki.bonkigram.core.domain.repository.UnreadFirstRepository

/** Unread chats first (entinyGram), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface UnreadFirstModule {
    @Binds
    fun unreadFirstRepository(repository: DataStoreUnreadFirstRepository): UnreadFirstRepository
}
