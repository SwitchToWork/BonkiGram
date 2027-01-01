package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreHideOnlineRepository
import dev.bonki.bonkigram.core.domain.repository.HideOnlineRepository

/** Hide online indicator (entinyGram FE068), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface HideOnlineModule {
    @Binds
    fun hideOnlineRepository(repository: DataStoreHideOnlineRepository): HideOnlineRepository
}
