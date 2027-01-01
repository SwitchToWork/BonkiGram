package dev.bonki.bonkigram.core.notifications

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import dev.bonki.bonkigram.core.common.Dispatcher
import dev.bonki.bonkigram.core.common.BonkiGramDispatchers.IO
import dev.bonki.bonkigram.core.domain.repository.AccountGraphs
import dev.bonki.bonkigram.core.domain.repository.AccountRepositories
import dev.bonki.bonkigram.core.domain.repository.AppearanceRepository
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Each account's avatars ([AvatarIcons]), drawn from its own files (`docs/adr/0031-multiple-accounts.md`): a file id
 * names another file in each account, so a notification's pictures come from the account it is about, whichever
 * account or demo the screens show. Kept per slot while the same account holds it ([SlotCache]).
 */
@Singleton
internal class AccountAvatars
    @Inject
    constructor(
        @param:ApplicationContext private val context: Context,
        private val graphs: AccountGraphs,
        private val appearance: AppearanceRepository,
        @param:Dispatcher(IO) private val ioDispatcher: CoroutineDispatcher,
    ) {
        private val bySlot = SlotCache<AccountRepositories, AvatarIcons>()

        /** The avatars of the account in [slot]; null when it is not on the device. */
        fun of(slot: Int): AvatarIcons? = graphs.repositories(slot)?.let { of(slot, it) }

        /** The avatars of [account], which holds [slot]. */
        fun of(
            slot: Int,
            account: AccountRepositories,
        ): AvatarIcons =
            bySlot.get(slot, account) { AvatarIcons(context, account.fileRepository(), appearance, ioDispatcher) }
    }
