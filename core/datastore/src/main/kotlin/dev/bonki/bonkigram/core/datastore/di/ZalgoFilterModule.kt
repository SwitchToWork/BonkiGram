package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreZalgoFilterRepository
import dev.bonki.bonkigram.core.domain.repository.ZalgoFilterRepository

/** Zalgo filter (entinyGram FE114), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface ZalgoFilterModule {
    @Binds
    fun zalgoFilterRepository(repository: DataStoreZalgoFilterRepository): ZalgoFilterRepository
}
