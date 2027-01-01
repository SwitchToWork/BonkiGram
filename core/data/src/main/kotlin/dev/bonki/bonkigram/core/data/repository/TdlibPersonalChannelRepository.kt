package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.common.result.map
import dev.bonki.bonkigram.core.data.di.AccountScoped
import dev.bonki.bonkigram.core.domain.repository.PersonalChannelRepository
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import org.drinkless.tdlib.TdApi
import javax.inject.Inject

/** [PersonalChannelRepository] on TDLib's `getSuitablePersonalChats` and `setPersonalChat`; no cache. */
@AccountScoped
class TdlibPersonalChannelRepository
    @Inject
    constructor(
        private val client: TdlibClient,
    ) : PersonalChannelRepository {
        override suspend fun candidates(): Outcome<ImmutableList<Long>> =
            client.request(TdApi.GetSuitablePersonalChats()).map { chats ->
                chats.chatIds
                    ?.toList()
                    .orEmpty()
                    .toImmutableList()
            }

        override suspend fun setPersonalChannel(chatId: Long): Outcome<Unit> =
            client.request(TdApi.SetPersonalChat(chatId)).map {}
    }
