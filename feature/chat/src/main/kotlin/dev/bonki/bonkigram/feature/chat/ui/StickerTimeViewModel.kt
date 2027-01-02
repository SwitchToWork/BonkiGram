package dev.bonki.bonkigram.feature.chat.ui

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.bonki.bonkigram.core.domain.repository.HideStickerTimeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Whether a sticker's bubble shows no time (Settings → Bonki features, [HideStickerTimeRepository]): apart from
 * `ChatViewModel`, as the setting is the device's, not the chat's; the conversation's route hands it to the bubbles
 * through [LocalHideStickerTime].
 */
@HiltViewModel
class StickerTimeViewModel
    @Inject
    constructor(
        repository: HideStickerTimeRepository,
    ) : ViewModel() {
        /** "Hide time on stickers": on while a sticker shows no time. */
        val hidden: StateFlow<Boolean> =
            repository.enabled.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), false)

        private companion object {
            const val STOP_TIMEOUT_MILLIS = 5_000L
        }
    }

/**
 * Whether a sticker's bubble hides its time ("Hide time on stickers"): the conversation's route provides the setting;
 * elsewhere it is off.
 */
internal val LocalHideStickerTime = staticCompositionLocalOf { false }
