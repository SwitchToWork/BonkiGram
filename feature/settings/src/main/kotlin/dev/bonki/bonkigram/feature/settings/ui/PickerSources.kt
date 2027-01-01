package dev.bonki.bonkigram.feature.settings.ui

import dev.bonki.bonkigram.core.domain.repository.ChatLockRepository
import dev.bonki.bonkigram.core.domain.repository.ChatRepository
import dev.bonki.bonkigram.core.domain.repository.SearchRepository
import dev.bonki.bonkigram.core.domain.usecase.PickableChats
import javax.inject.Inject

/**
 * What a picker of chats reads ([PickableChats]): the chats, the search for them and which of them are locked away. One
 * parameter for the view models that show one.
 */
class PickerSources
    @Inject
    constructor(
        val chats: ChatRepository,
        val search: SearchRepository,
        val chatLock: ChatLockRepository,
    )
