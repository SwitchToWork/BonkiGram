package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreKeepDeletedMessagesRepository
import dev.bonki.bonkigram.core.domain.repository.KeepDeletedMessagesRepository

/** Keep deleted messages (entinyGram FE002), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface KeepDeletedMessagesModule {
    @Binds
    fun keepDeletedMessagesRepository(repository: DataStoreKeepDeletedMessagesRepository): KeepDeletedMessagesRepository
}
