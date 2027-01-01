package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreGhostModeRepository
import dev.bonki.bonkigram.core.domain.repository.GhostModeRepository

/** Ghost mode (entinyGram FE001), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface GhostModeModule {
    @Binds
    fun ghostModeRepository(repository: DataStoreGhostModeRepository): GhostModeRepository
}
