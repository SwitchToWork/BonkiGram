package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreAutoTranslateRepository
import dev.bonki.bonkigram.core.domain.repository.AutoTranslateRepository

/** "Auto-translate chats" (entinyGram's auto translate all), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface AutoTranslateModule {
    @Binds
    fun autoTranslateRepository(repository: DataStoreAutoTranslateRepository): AutoTranslateRepository
}
