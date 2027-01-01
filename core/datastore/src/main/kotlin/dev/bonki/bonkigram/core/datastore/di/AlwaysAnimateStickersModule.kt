package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreAlwaysAnimateStickersRepository
import dev.bonki.bonkigram.core.domain.repository.AlwaysAnimateStickersRepository

/** "Animate stickers always": stickers play whatever power saving says, in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface AlwaysAnimateStickersModule {
    @Binds
    fun alwaysAnimateStickersRepository(
        repository: DataStoreAlwaysAnimateStickersRepository,
    ): AlwaysAnimateStickersRepository
}
