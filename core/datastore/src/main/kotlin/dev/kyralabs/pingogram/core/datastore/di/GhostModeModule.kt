package dev.kyralabs.pingogram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.kyralabs.pingogram.core.datastore.DataStoreGhostModeRepository
import dev.kyralabs.pingogram.core.domain.repository.GhostModeRepository

/** Ghost mode (entinyGram FE001), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface GhostModeModule {
    @Binds
    fun ghostModeRepository(repository: DataStoreGhostModeRepository): GhostModeRepository
}
