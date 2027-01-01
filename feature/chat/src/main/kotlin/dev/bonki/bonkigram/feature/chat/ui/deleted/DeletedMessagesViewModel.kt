package dev.bonki.bonkigram.feature.chat.ui.deleted

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.bonki.bonkigram.core.domain.model.Message
import dev.bonki.bonkigram.core.domain.repository.MessageRepository
import dev.bonki.bonkigram.core.navigation.DeletedMessagesRoute
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * The deleted archive of the chat [DeletedMessagesRoute] names: the messages it kept as deleted
 * ([MessageRepository.deletedMessages]), newest first, and forgetting one for good.
 */
@HiltViewModel
class DeletedMessagesViewModel
    @Inject
    constructor(
        savedStateHandle: SavedStateHandle,
        private val messages: MessageRepository,
    ) : ViewModel() {
        private val chatId: Long = savedStateHandle.toRoute<DeletedMessagesRoute>().chatId

        val deleted: StateFlow<List<Message>> =
            messages
                .deletedMessages(chatId)
                .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), emptyList())

        /** Forgets message [messageId] of the archive: it is gone from this device for good. */
        fun forget(messageId: Long) {
            viewModelScope.launch { messages.forgetDeleted(chatId, listOf(messageId)) }
        }

        private companion object {
            const val STOP_TIMEOUT_MILLIS = 5_000L
        }
    }
