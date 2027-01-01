package dev.bonki.bonkigram.core.datastore.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.datastore.DataStoreSignUpPrivacyRepository
import dev.bonki.bonkigram.core.domain.repository.SignUpPrivacyRepository

/** Sign-up privacy (entinyGram FE009, E417): registering asks Telegram not to notify contacts, in the settings file. */
@Module
@InstallIn(SingletonComponent::class)
interface SignUpPrivacyModule {
    @Binds
    fun signUpPrivacyRepository(repository: DataStoreSignUpPrivacyRepository): SignUpPrivacyRepository
}
