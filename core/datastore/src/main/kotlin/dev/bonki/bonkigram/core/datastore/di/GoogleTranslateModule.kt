package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreGoogleTranslateRepository
import dev.bonki.bonkigram.core.domain.repository.TextTranslationRepository

/** Translating with Google instead of Telegram (entinyGram FE040), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface GoogleTranslateModule {
    @Binds
    fun textTranslationRepository(repository: DataStoreGoogleTranslateRepository): TextTranslationRepository
}
