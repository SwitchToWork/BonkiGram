package dev.bonki.bonkigram.feature.settings.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.common.result.onFailure
import dev.bonki.bonkigram.core.domain.repository.PrivateDnsRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Private DNS (entinyGram's Private DNS setting): the DNS-over-TLS hostname the device resolves through
 * ([PrivateDnsRepository]), null until read, then the host as saved; empty while off.
 */
@HiltViewModel
class PrivateDnsViewModel
    @Inject
    constructor(
        private val repository: PrivateDnsRepository,
    ) : ViewModel() {
        /** The host saved, empty while off; null until read. */
        val host: StateFlow<String?> =
            repository.host.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), null)

        private val errorChannel = Channel<DomainError>(Channel.BUFFERED)

        /** Settings changes that could not be saved, each once. */
        val errors: Flow<DomainError> = errorChannel.receiveAsFlow()

        /** Saves [host] (empty turns Private DNS off); a change that cannot be saved is an error. */
        fun onHostChange(host: String) {
            viewModelScope.launch {
                repository.setHost(host).onFailure { errorChannel.trySend(it) }
            }
        }

        private companion object {
            const val STOP_TIMEOUT_MILLIS = 5_000L
        }
    }
