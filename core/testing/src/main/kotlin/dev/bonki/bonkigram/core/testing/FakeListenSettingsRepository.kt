package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.repository.ListenSettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow

/** [ListenSettingsRepository] in memory, on at first as in the app. */
class FakeListenSettingsRepository(
    enabled: Boolean = true,
) : ListenSettingsRepository {
    override val enabled = MutableStateFlow(enabled)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> {
        this.enabled.value = enabled
        return Outcome.Success(Unit)
    }
}
