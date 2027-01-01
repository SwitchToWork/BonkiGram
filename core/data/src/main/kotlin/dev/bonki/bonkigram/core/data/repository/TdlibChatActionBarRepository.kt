package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.common.result.map
import dev.bonki.bonkigram.core.data.di.AccountScoped
import dev.bonki.bonkigram.core.domain.repository.ChatActionBarRepository
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import org.drinkless.tdlib.TdApi
import javax.inject.Inject

/**
 * [ChatActionBarRepository] on `removeChatActionBar` and `sharePhoneNumber`, without a cache: TDLib reports the bar
 * gone with `updateChatActionBar`, which [TdlibChatRepository] applies to the chat.
 */
@AccountScoped
class TdlibChatActionBarRepository
    @Inject
    constructor(
        private val client: TdlibClient,
    ) : ChatActionBarRepository {
        override suspend fun dismiss(chatId: Long): Outcome<Unit> =
            client.request(TdApi.RemoveChatActionBar(chatId)).map {}

        override suspend fun sharePhoneNumber(userId: Long): Outcome<Unit> =
            client.request(TdApi.SharePhoneNumber(userId)).map {}
    }
