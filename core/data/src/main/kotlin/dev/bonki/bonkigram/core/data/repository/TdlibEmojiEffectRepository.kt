package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.common.ApplicationScope
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.data.di.AccountScoped
import dev.bonki.bonkigram.core.data.mapper.toSticker
import dev.bonki.bonkigram.core.data.updates.updateRouter
import dev.bonki.bonkigram.core.data.updates.updatesOf
import dev.bonki.bonkigram.core.domain.model.EmojiEffectTap
import dev.bonki.bonkigram.core.domain.model.Sticker
import dev.bonki.bonkigram.core.domain.repository.EmojiEffectRepository
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.mapNotNull
import org.drinkless.tdlib.TdApi
import javax.inject.Inject

/**
 * [EmojiEffectRepository] on TDLib's `clickAnimatedEmojiMessage` and `updateAnimatedEmojiMessageClicked`. Nothing is
 * cached, so it is no `TdlibUpdateCache`: an update reaches only who collects [taps] as it comes.
 */
@AccountScoped
class TdlibEmojiEffectRepository
    @Inject
    constructor(
        private val client: TdlibClient,
        @ApplicationScope scope: CoroutineScope,
    ) : EmojiEffectRepository {
        override val taps: Flow<EmojiEffectTap> =
            client
                .updateRouter(scope)
                .updatesOf<TdApi.UpdateAnimatedEmojiMessageClicked>()
                .mapNotNull { update ->
                    update.sticker?.toSticker()?.let { EmojiEffectTap(update.chatId, update.messageId, it) }
                }

        override suspend fun tap(
            chatId: Long,
            messageId: Long,
        ): Outcome<Sticker?> =
            when (val effect = client.request(TdApi.ClickAnimatedEmojiMessage(chatId, messageId))) {
                is Outcome.Success -> Outcome.Success(effect.value.toSticker())

                // "Returns … a 404 error if usual animation needs to be played" (td_api.tl).
                is Outcome.Failure -> if (effect.error == DomainError.NotFound) Outcome.Success(null) else effect
            }
    }
