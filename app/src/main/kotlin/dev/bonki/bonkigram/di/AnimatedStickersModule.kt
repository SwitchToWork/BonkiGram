package dev.bonki.bonkigram.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.BuildConfig
import dev.bonki.bonkigram.core.common.ApplicationScope
import dev.bonki.bonkigram.core.domain.repository.AlwaysAnimateStickersRepository
import dev.bonki.bonkigram.core.domain.repository.PowerSavingPolicy
import dev.bonki.bonkigram.core.domain.repository.StickerSettingsRepository
import dev.bonki.bonkigram.core.ui.memory.trimWhenUiHidden
import dev.bonki.bonkigram.core.ui.sticker.AnimatedStickers
import dev.bonki.bonkigram.core.ui.sticker.LottieStickerDecoder
import dev.bonki.bonkigram.core.ui.sticker.StickerFileDecoder
import dev.bonki.bonkigram.core.ui.sticker.VideoStickerDecoder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Singleton

/**
 * The player of animated stickers (`core:ui` [AnimatedStickers], `docs/adr/0008-lottie-for-animated-stickers.md`),
 * which `MainActivity` hands to the composition. It plays the shown account's files ([ShownAccount]), and forgets its
 * animations whenever that changes or a TDLib closes, as the image loader does: file ids belong to one TDLib instance.
 * Power saving holds them at their first frame (`PowerSaving.stillStickers`), and video stickers also while it turns
 * autoplay off (`PowerSaving.noAutoplay`), as they are videos too. With "Loop animated stickers" off each plays once
 * (`StickerSettings.loop`). Once the app's screens are out of sight, it keeps a quarter of its caches
 * ([trimWhenUiHidden]).
 */
@Module
@InstallIn(SingletonComponent::class)
object AnimatedStickersModule {
    @Suppress("LongParameterList") // The app's own collaborators the player is made from.
    @Provides
    @Singleton
    fun animatedStickers(
        @ApplicationContext context: Context,
        shown: ShownAccount,
        powerSaving: PowerSavingPolicy,
        stickerSettings: StickerSettingsRepository,
        alwaysAnimateStickers: AlwaysAnimateStickersRepository,
        @ApplicationScope scope: CoroutineScope,
    ): AnimatedStickers =
        AnimatedStickers(
            files = ActiveAccountFiles(shown),
            decoder = StickerFileDecoder(animated = LottieStickerDecoder(), video = VideoStickerDecoder()),
            // "Animate stickers always" (Settings → Bonki features) plays them whatever power saving says.
            still =
                combine(powerSaving.inEffect, alwaysAnimateStickers.enabled) { effect, always ->
                    effect.stillStickers && !always
                }.stateIn(scope, SharingStarted.Eagerly, initialValue = false),
            loop =
                stickerSettings.settings
                    .map { it.loop }
                    .stateIn(scope, SharingStarted.Eagerly, initialValue = true),
            videoStill =
                combine(powerSaving.inEffect, alwaysAnimateStickers.enabled) { effect, always ->
                    (effect.stillStickers || effect.noAutoplay) && !always
                }.stateIn(scope, SharingStarted.Eagerly, initialValue = false),
            videoPlayable = { VideoStickerDecoder.playsHere },
            logProblems = BuildConfig.DEBUG,
            onUiHidden = context::trimWhenUiHidden,
        ).also { stickers ->
            scope.launch { shown.staleFiles().collect { stickers.clear() } }
        }
}
