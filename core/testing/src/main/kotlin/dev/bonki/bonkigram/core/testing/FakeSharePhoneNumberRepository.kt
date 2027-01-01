package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.repository.SharePhoneNumberRepository
import kotlinx.coroutines.flow.MutableStateFlow

/** [SharePhoneNumberRepository] in memory, off at first as in the app. */
class FakeSharePhoneNumberRepository(
    enabled: Boolean = false,
) : SharePhoneNumberRepository {
    override val enabled = MutableStateFlow(enabled)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> {
        this.enabled.value = enabled
        return Outcome.Success(Unit)
    }
}
