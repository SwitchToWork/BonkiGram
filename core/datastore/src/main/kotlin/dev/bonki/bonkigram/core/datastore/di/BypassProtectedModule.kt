package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreBypassProtectedRepository
import dev.bonki.bonkigram.core.domain.repository.BypassProtectedRepository

/** "Protected chats" (entinyGram's protected chats bypass), in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface BypassProtectedModule {
    @Binds
    fun bypassProtectedRepository(repository: DataStoreBypassProtectedRepository): BypassProtectedRepository
}
