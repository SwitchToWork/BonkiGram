package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreHideSponsoredRepository
import dev.bonki.bonkigram.core.domain.repository.HideSponsoredRepository

/** Hide sponsored messages (entinyGram FE012), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface HideSponsoredModule {
    @Binds
    fun hideSponsoredRepository(repository: DataStoreHideSponsoredRepository): HideSponsoredRepository
}
