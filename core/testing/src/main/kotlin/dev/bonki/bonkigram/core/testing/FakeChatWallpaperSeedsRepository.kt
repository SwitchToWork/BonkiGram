package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.model.ChatWallpaperSeeds
import dev.bonki.bonkigram.core.domain.repository.ChatWallpaperSeedsRepository

/** [ChatWallpaperSeedsRepository] into [appearance]'s settings, as the settings file keeps them; each in [writes]. */
class FakeChatWallpaperSeedsRepository(
    private val appearance: FakeAppearanceRepository,
) : ChatWallpaperSeedsRepository {
    val writes = mutableListOf<ChatWallpaperSeeds>()

    override suspend fun setSeeds(seeds: ChatWallpaperSeeds): Outcome<Unit> {
        writes += seeds
        appearance.save(appearance.current.copy(chatWallpaperSeeds = seeds))
        return Outcome.Success(Unit)
    }
}
