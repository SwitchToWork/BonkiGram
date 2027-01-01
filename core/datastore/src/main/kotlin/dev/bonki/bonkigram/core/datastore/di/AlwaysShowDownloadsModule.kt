package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreAlwaysShowDownloadsRepository
import dev.bonki.bonkigram.core.domain.repository.AlwaysShowDownloadsRepository

/** "Always show download": the Chats header's Downloads button always shows, in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface AlwaysShowDownloadsModule {
    @Binds
    fun alwaysShowDownloadsRepository(repository: DataStoreAlwaysShowDownloadsRepository): AlwaysShowDownloadsRepository
}
