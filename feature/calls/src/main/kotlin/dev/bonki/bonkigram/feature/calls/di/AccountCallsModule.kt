package dev.bonki.bonkigram.feature.calls.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.domain.repository.CallRepository
import dev.bonki.bonkigram.feature.calls.AccountCallUsers
import dev.bonki.bonkigram.feature.calls.AllAccounts
import dev.bonki.bonkigram.feature.calls.AllAccountsCallRepository
import dev.bonki.bonkigram.feature.calls.CallUsers

/** The calls of every account (`docs/adr/0031-multiple-accounts.md`): their repository and their people. */
@Module
@InstallIn(SingletonComponent::class)
internal interface AccountCallsModule {
    @Binds
    @AllAccounts
    fun allAccountsCalls(calls: AllAccountsCallRepository): CallRepository

    @Binds
    fun callUsers(users: AccountCallUsers): CallUsers
}
