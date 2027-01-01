package dev.bonki.bonkigram.core.data.di

import dagger.Binds
import dagger.BindsOptionalOf
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.data.repository.TdlibPushRepository
import dev.bonki.bonkigram.core.domain.repository.PushDistributors
import dev.bonki.bonkigram.core.domain.repository.PushRepository
import dev.bonki.bonkigram.core.domain.repository.PushTokenSource
import dev.bonki.bonkigram.core.domain.repository.UnifiedPushTester

/**
 * Push notifications (`docs/adr/0004-push-delivery.md`). The push service is optional: `:app`'s `gms` flavor binds a
 * [PushTokenSource] (Firebase Cloud Messaging), `foss` binds none, and [TdlibPushRepository] then does nothing.
 */
@Module
@InstallIn(SingletonComponent::class)
interface PushModule {
    @BindsOptionalOf
    fun pushTokenSource(): PushTokenSource

    /** The UnifiedPush distributors, which `foss` binds (`docs/adr/0043-unifiedpush-for-foss.md`). */
    @BindsOptionalOf
    fun pushDistributors(): PushDistributors

    /** The UnifiedPush test push, which `foss` binds too. */
    @BindsOptionalOf
    fun unifiedPushTester(): UnifiedPushTester
}
