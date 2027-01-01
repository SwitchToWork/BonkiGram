package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.repository.BirthdaysRowRepository
import kotlinx.coroutines.flow.MutableStateFlow

/** [BirthdaysRowRepository] in memory, on at first as in the app. */
class FakeBirthdaysRowRepository(
    enabled: Boolean = true,
) : BirthdaysRowRepository {
    override val enabled = MutableStateFlow(enabled)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> {
        this.enabled.value = enabled
        return Outcome.Success(Unit)
    }
}
