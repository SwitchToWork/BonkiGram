package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.common.ApplicationScope
import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.common.result.map
import dev.bonki.bonkigram.core.data.di.AccountScoped
import dev.bonki.bonkigram.core.domain.repository.DataOptionsRepository
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import org.drinkless.tdlib.TdApi
import javax.inject.Inject

/**
 * [DataOptionsRepository] on TDLib: its option `prefer_ipv6`, read with `getOption` once per collection and followed
 * through `updateOption`, to which it subscribes first; and `clearAllDraftMessages` without secret chats. No cache, as
 * TDLib keeps both.
 */
@AccountScoped
class TdlibDataOptionsRepository
    @Inject
    constructor(
        private val client: TdlibClient,
        @ApplicationScope scope: CoroutineScope,
    ) : DataOptionsRepository {
        override val prefersIpv6: Flow<Boolean> = client.booleanOption(PREFER_IPV6, scope)

        override suspend fun setPrefersIpv6(prefers: Boolean): Outcome<Unit> =
            client.setBooleanOption(PREFER_IPV6, prefers)

        override suspend fun deleteCloudDrafts(): Outcome<Unit> =
            client.request(TdApi.ClearAllDraftMessages(true)).map {}

        private companion object {
            const val PREFER_IPV6 = "prefer_ipv6"
        }
    }
