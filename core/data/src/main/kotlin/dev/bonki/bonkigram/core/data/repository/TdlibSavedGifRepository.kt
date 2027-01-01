package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.common.ApplicationScope
import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.common.result.map
import dev.bonki.bonkigram.core.data.di.AccountScoped
import dev.bonki.bonkigram.core.data.mapper.toAnimation
import dev.bonki.bonkigram.core.data.updates.updateRouter
import dev.bonki.bonkigram.core.domain.model.Animation
import dev.bonki.bonkigram.core.domain.repository.SavedGifRepository
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import org.drinkless.tdlib.TdApi
import javax.inject.Inject

/**
 * [SavedGifRepository] on TDLib: `getSavedAnimations`, read again on `updateSavedAnimations` (which carries only file
 * ids), `removeSavedAnimation` by the file's id, and the option `animation_search_bot_username`. TDLib keeps the
 * saved GIFs in its database, so no cache of its own.
 */
@AccountScoped
class TdlibSavedGifRepository
    @Inject
    constructor(
        private val client: TdlibClient,
        @ApplicationScope private val scope: CoroutineScope,
    ) : SavedGifRepository {
        override fun savedGifs(): Flow<Outcome<List<Animation>>> =
            client.updateRouter(scope).readOn(setOf(TdApi.UpdateSavedAnimations::class)) {
                client.request(TdApi.GetSavedAnimations()).map { result ->
                    result.animations.orEmpty().map { it.toAnimation() }
                }
            }

        override suspend fun removeSaved(gif: Animation): Outcome<Unit> =
            client.request(TdApi.RemoveSavedAnimation(TdApi.InputFileId(gif.file.id))).map { }

        override suspend fun searchBotUsername(): Outcome<String?> =
            client.request(TdApi.GetOption(SEARCH_BOT_OPTION)).map { value ->
                (value as? TdApi.OptionValueString)?.value?.takeIf { it.isNotBlank() }
            }

        private companion object {
            const val SEARCH_BOT_OPTION = "animation_search_bot_username"
        }
    }
