package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreDownloadsFolderSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.DownloadsFolderSettingsRepository

/** The folder chosen for "Save to Downloads", in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface DownloadsFolderModule {
    @Binds
    fun downloadsFolderSettingsRepository(
        repository: DataStoreDownloadsFolderSettingsRepository,
    ): DownloadsFolderSettingsRepository
}
