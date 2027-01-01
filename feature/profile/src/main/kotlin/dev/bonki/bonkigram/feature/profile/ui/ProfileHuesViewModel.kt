package dev.bonki.bonkigram.feature.profile.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.bonki.bonkigram.core.domain.repository.AccentColorRepository
import dev.bonki.bonkigram.core.ui.theme.profileHueIndices
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Which sender hue each of Telegram's profile colors is drawn in ([profileHueIndices], `docs/DESIGN_SYSTEM.md` §13.12),
 * worked out once each time TDLib announces the colors; the route hands [hueIndices] to the header through
 * [LocalProfileHues]. Apart from the page's view model, so the colors arriving recompose the header alone.
 */
@HiltViewModel
class ProfileHuesViewModel
    @Inject
    constructor(
        accentColors: AccentColorRepository,
    ) : ViewModel() {
        val hueIndices: StateFlow<ImmutableMap<Int, Int>> =
            accentColors.profileColors
                .map(::profileHueIndices)
                .stateIn(
                    viewModelScope,
                    SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                    profileHueIndices(accentColors.profileColors.value),
                )

        private companion object {
            const val STOP_TIMEOUT_MILLIS = 5_000L
        }
    }
