package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreMessageMenuSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.MessageMenuSettingsRepository

/** Where a message's actions open, in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface MessageMenuSettingsModule {
    @Binds
    fun messageMenuSettingsRepository(repository: DataStoreMessageMenuSettingsRepository): MessageMenuSettingsRepository
}
