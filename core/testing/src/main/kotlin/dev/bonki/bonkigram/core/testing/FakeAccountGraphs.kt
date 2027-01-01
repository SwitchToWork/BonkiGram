package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.domain.repository.AccountGraph
import dev.bonki.bonkigram.core.domain.repository.AccountGraphs
import dev.bonki.bonkigram.core.domain.repository.AccountRepositories
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.flow.MutableStateFlow

/** [AccountGraphs] for tests: the accounts as set ([accountList]), the shown one's slot as set ([active]). */
class FakeAccountGraphs(
    accounts: ImmutableList<AccountGraph> = persistentListOf(),
    activeSlot: Int = 0,
) : AccountGraphs {
    val accountList = MutableStateFlow(accounts)
    val active = MutableStateFlow(activeSlot)

    override val accounts = accountList
    override val activeSlot = active

    override fun repositories(slot: Int): AccountRepositories? =
        accountList.value.firstOrNull { it.slot == slot }?.repositories
}
