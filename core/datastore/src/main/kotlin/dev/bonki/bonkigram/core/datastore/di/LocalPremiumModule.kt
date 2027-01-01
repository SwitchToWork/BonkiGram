package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreLocalPremiumRepository
import dev.bonki.bonkigram.core.domain.repository.LocalPremiumRepository

/** Local Telegram Premium (AyuGram, entinyGram E047), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface LocalPremiumModule {
    @Binds
    fun localPremiumRepository(repository: DataStoreLocalPremiumRepository): LocalPremiumRepository
}
