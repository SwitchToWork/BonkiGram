package dev.bonki.bonkigram.core.tdlib.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.tdlib.AccountSlot
import dev.bonki.bonkigram.core.tdlib.AndroidTdlibParametersProvider
import dev.bonki.bonkigram.core.tdlib.DatabaseKeyProvider
import dev.bonki.bonkigram.core.tdlib.DefaultTdlibClient
import dev.bonki.bonkigram.core.tdlib.KeystoreDatabaseKeyProvider
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import dev.bonki.bonkigram.core.tdlib.TdlibParametersProvider

/** Needs a `TdlibConfig` and the `@Dispatcher` bindings, which `:app` provides. */
@Module
@InstallIn(SingletonComponent::class)
interface TdlibModule {
    @Binds
    fun tdlibClient(client: DefaultTdlibClient): TdlibClient

    @Binds
    fun parametersProvider(provider: AndroidTdlibParametersProvider): TdlibParametersProvider

    @Binds
    fun databaseKeyProvider(provider: KeystoreDatabaseKeyProvider): DatabaseKeyProvider

    companion object {
        /** One account until the account component (`docs/adr/0031-multiple-accounts.md`, stage 2) provides its own. */
        @Provides
        fun accountSlot(): AccountSlot = AccountSlot.First
    }
}
