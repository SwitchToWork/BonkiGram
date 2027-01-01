package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.domain.model.Sticker
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * The recent stickers kept on this device (inugram's "show all recent stickers", entinyGram I036): Telegram keeps 30
 * recent stickers per account; BonkiGram keeps the [MAX] the user sent here, newest first, ahead of Telegram's list.
 */
interface RecentStickersRepository {
    /** The stickers the user sent on this device, newest first, up to [MAX]. */
    val recent: Flow<List<Sticker>>

    /** Puts [sticker] first, dropping the oldest past [MAX]. */
    suspend fun remember(sticker: Sticker)

    companion object {
        /** The recent stickers kept: Telegram's own list holds 30. */
        const val MAX = 200
    }
}

/** A [RecentStickersRepository] that keeps nothing: the default of code built without it (previews, tests). */
object RecentStickersOff : RecentStickersRepository {
    override val recent: Flow<List<Sticker>> = flowOf(emptyList())

    override suspend fun remember(sticker: Sticker) = Unit
}
