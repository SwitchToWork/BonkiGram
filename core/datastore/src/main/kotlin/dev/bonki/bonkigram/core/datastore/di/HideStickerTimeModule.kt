package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreHideStickerTimeRepository
import dev.bonki.bonkigram.core.domain.repository.HideStickerTimeRepository

/** "Hide time on stickers" (entinyGram's sticker time mode), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface HideStickerTimeModule {
    @Binds
    fun hideStickerTimeRepository(repository: DataStoreHideStickerTimeRepository): HideStickerTimeRepository
}
