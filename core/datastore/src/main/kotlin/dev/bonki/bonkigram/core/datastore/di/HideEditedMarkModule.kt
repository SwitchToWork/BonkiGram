package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreHideEditedMarkRepository
import dev.bonki.bonkigram.core.domain.repository.HideEditedMarkRepository

/** Hide edited mark (AyuGram's custom marks), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface HideEditedMarkModule {
    @Binds
    fun hideEditedMarkRepository(repository: DataStoreHideEditedMarkRepository): HideEditedMarkRepository
}
