package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.data.di.AccountScoped
import dev.bonki.bonkigram.core.domain.model.Sticker
import dev.bonki.bonkigram.core.domain.repository.RecentStickersRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

/**
 * [RecentStickersRepository] kept in this account's memory: the 200 stickers the user sent, newest first, for as long
 * as the account is on the device. Telegram's own list stays 30; this one goes ahead of it in the sticker panel.
 */
@AccountScoped
class LocalRecentStickersRepository
    @Inject
    constructor() : RecentStickersRepository {
        private val stickers = MutableStateFlow<List<Sticker>>(emptyList())

        override val recent: Flow<List<Sticker>> = stickers

        override suspend fun remember(sticker: Sticker) {
            stickers.update { list ->
                (listOf(sticker) + list.filterNot { it.file.id == sticker.file.id }).take(RecentStickersRepository.MAX)
            }
        }
    }
