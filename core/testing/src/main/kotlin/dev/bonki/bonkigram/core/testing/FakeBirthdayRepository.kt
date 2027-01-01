package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.domain.model.CloseBirthday
import dev.bonki.bonkigram.core.domain.repository.BirthdayRepository
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** [BirthdayRepository] in memory: tests set [announced] to play Telegram's update. */
class FakeBirthdayRepository(
    initial: ImmutableList<CloseBirthday> = persistentListOf(),
) : BirthdayRepository {
    val announced = MutableStateFlow(initial)

    override val closeBirthdays: StateFlow<ImmutableList<CloseBirthday>> = announced
}
