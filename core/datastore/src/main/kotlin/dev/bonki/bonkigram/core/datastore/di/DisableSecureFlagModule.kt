package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreDisableSecureFlagRepository
import dev.bonki.bonkigram.core.domain.repository.DisableSecureFlagRepository

/** "Disable FLAG_SECURE" (entinyGram's screenshot bypass), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface DisableSecureFlagModule {
    @Binds
    fun disableSecureFlagRepository(repository: DataStoreDisableSecureFlagRepository): DisableSecureFlagRepository
}
