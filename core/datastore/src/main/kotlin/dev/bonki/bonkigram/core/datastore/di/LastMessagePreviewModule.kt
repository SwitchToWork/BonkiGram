package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreLastMessagePreviewRepository
import dev.bonki.bonkigram.core.domain.repository.LastMessagePreviewRepository

/** Hide the last message preview in the chat list (entinyGram FE014), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface LastMessagePreviewModule {
    @Binds
    fun lastMessagePreviewRepository(repository: DataStoreLastMessagePreviewRepository): LastMessagePreviewRepository
}
