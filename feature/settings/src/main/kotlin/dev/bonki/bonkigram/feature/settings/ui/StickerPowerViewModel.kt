package dev.bonki.bonkigram.feature.settings.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.bonki.bonkigram.core.domain.repository.PowerSavingPolicy
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Whether power saving is holding stickers still right now ([PowerSaving.stillStickers]): what the Bonki features page
 * says beside the device's video sticker decoder, so a sticker that never moves says why.
 */
@HiltViewModel
class StickerPowerViewModel
    @Inject
    constructor(
        powerSaving: PowerSavingPolicy,
    ) : ViewModel() {
        /** Null until power saving is known, then whether it holds animated and video stickers still. */
        val heldStill: StateFlow<Boolean?> =
            powerSaving.inEffect
                .map { it.stillStickers }
                .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), null)

        private companion object {
            const val STOP_TIMEOUT_MILLIS = 5_000L
        }
    }
