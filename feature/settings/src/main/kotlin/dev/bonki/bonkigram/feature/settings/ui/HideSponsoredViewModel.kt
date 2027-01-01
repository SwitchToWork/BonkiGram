package dev.bonki.bonkigram.feature.settings.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.common.result.onFailure
import dev.bonki.bonkigram.core.domain.repository.HideSponsoredRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Privacy and security's "Hide sponsored messages" (entinyGram FE012), off by default ([HideSponsoredRepository]): null
 * until read, then the setting; a change that cannot be saved is an error.
 */
@HiltViewModel
class HideSponsoredViewModel
    @Inject
    constructor(
        private val repository: HideSponsoredRepository,
    ) : ViewModel() {
        val hidden: StateFlow<Boolean?> =
            repository.hidden.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), null)

        private val errorChannel = Channel<DomainError>(Channel.BUFFERED)
        val errors: Flow<DomainError> = errorChannel.receiveAsFlow()

        fun onCheckedChange(hidden: Boolean) {
            viewModelScope.launch { repository.setHidden(hidden).onFailure { errorChannel.trySend(it) } }
        }

        private companion object {
            const val STOP_TIMEOUT_MILLIS = 5_000L
        }
    }
