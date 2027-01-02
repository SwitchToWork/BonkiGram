package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStorePrivateDnsRepository
import dev.bonki.bonkigram.core.domain.repository.PrivateDnsRepository

/** Private DNS (the DNS-over-TLS hostname the device resolves through), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface PrivateDnsModule {
    @Binds
    fun privateDnsRepository(repository: DataStorePrivateDnsRepository): PrivateDnsRepository
}
