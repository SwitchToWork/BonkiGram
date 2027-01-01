package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.repository.IncognitoKeyboardRepository
import kotlinx.coroutines.flow.MutableStateFlow

/** [IncognitoKeyboardRepository] in memory, off at first as in the app. */
class FakeIncognitoKeyboardRepository(
    enabled: Boolean = false,
) : IncognitoKeyboardRepository {
    override val enabled = MutableStateFlow(enabled)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> {
        this.enabled.value = enabled
        return Outcome.Success(Unit)
    }
}
