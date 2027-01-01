package dev.bonki.bonkigram.feature.chat.ui

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.bonki.bonkigram.core.domain.repository.HideEditedMarkRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Whether a bubble shows its "edited" mark (Settings → Bonky features, [HideEditedMarkRepository]): apart from
 * `ChatViewModel`, as the setting is the device's, not the chat's; the conversation's route hands it to the bubbles
 * through [LocalHideEditedMark].
 */
@HiltViewModel
class EditedMarkViewModel
    @Inject
    constructor(
        repository: HideEditedMarkRepository,
    ) : ViewModel() {
        /** "Hide edited mark": on while the mark is hidden. */
        val hidden: StateFlow<Boolean> =
            repository.hidden.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), false)

        private companion object {
            const val STOP_TIMEOUT_MILLIS = 5_000L
        }
    }

/**
 * Whether bubbles hide their "edited" mark ("Hide edited mark"): the conversation's route provides the setting;
 * elsewhere it is off.
 */
internal val LocalHideEditedMark = staticCompositionLocalOf { false }
