package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.model.SwipeToReplyDirection
import dev.bonki.bonkigram.core.domain.repository.SwipeToReplySettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow

/** [SwipeToReplySettingsRepository] in memory, toward the end at first, as in the app. */
class FakeSwipeToReplySettingsRepository(
    direction: SwipeToReplyDirection = SwipeToReplyDirection.TowardEnd,
) : SwipeToReplySettingsRepository {
    override val direction = MutableStateFlow(direction)

    override suspend fun setDirection(direction: SwipeToReplyDirection): Outcome<Unit> {
        this.direction.value = direction
        return Outcome.Success(Unit)
    }
}
