package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.common.result.map
import dev.bonki.bonkigram.core.data.di.AccountScoped
import dev.bonki.bonkigram.core.data.mapper.toNetworkUsage
import dev.bonki.bonkigram.core.domain.model.NetworkUsage
import dev.bonki.bonkigram.core.domain.repository.NetworkUsageRepository
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import org.drinkless.tdlib.TdApi
import javax.inject.Inject

/**
 * [NetworkUsageRepository] on TDLib's `getNetworkStatistics` (every session since the last reset, not only this one)
 * and `resetNetworkStatistics`, both answered from TDLib's database.
 */
@AccountScoped
class TdlibNetworkUsageRepository
    @Inject
    constructor(
        private val client: TdlibClient,
    ) : NetworkUsageRepository {
        override suspend fun usage(): Outcome<NetworkUsage> =
            client.request(TdApi.GetNetworkStatistics(false)).map { it.toNetworkUsage() }

        override suspend fun reset(): Outcome<Unit> = client.request(TdApi.ResetNetworkStatistics()).map {}
    }
