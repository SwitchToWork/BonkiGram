package dev.bonki.bonkigram.core.ui.theme

import android.content.res.Configuration
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.LocalRippleThemeConfiguration
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.RippleDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalConfiguration
import dev.bonki.bonkigram.core.domain.model.ChatAppearance
import dev.bonki.bonkigram.core.domain.model.ChatWallpaperSeeds
import dev.bonki.bonkigram.core.domain.model.Contrast
import dev.bonki.bonkigram.core.domain.model.ThemeMode
import dev.bonki.bonkigram.core.domain.model.ThemePalette
import dev.bonki.bonkigram.core.ui.component.LocalScreenTopInset
import dev.bonki.bonkigram.core.ui.haptics.LocalAppHaptics
import dev.bonki.bonkigram.core.ui.haptics.WindowHaptics
import dev.bonki.bonkigram.core.ui.haptics.rememberAppHaptics

/**
 * Root theme of every BonkiGram screen (`docs/DESIGN_SYSTEM.md` §1): Material 3 Expressive with the
 * expressive motion scheme, Google Sans Flex, the expressive shape scale, [BonkiGramColors],
 * [BonkiGramSpacing] and [BonkiGramSizes].
 *
 * The typography follows the system's "Bold text" setting (Android 12+) without doubling it, and sets text a grade
 * heavier with high contrast; see [bonkigramTypography]. Its tracking follows the app language's script ([trackingOf]):
 * Material's for languages Google Sans Flex does not draw. Text from people all in one script takes that script's
 * ([typographyFor], [ChatStyle.messageTextFor]).
 *
 * When a setting changes, every color role cross-fades to the new scheme on the motion scheme's default effects spring
 * ([animateColorScheme]); the first scheme shows at once, so the app never starts with a crossfade.
 *
 * Ripples are the Material 3 state layers (hover 8%, pressed 10%, dragged 16%); keyboard focus shows Material 3
 * Expressive's inset focus ring rather than a 10% focus layer (`docs/DESIGN_SYSTEM.md` §2.3).
 * Compose scales every animation, springs included, by the system animator duration scale, and a scale of 0 makes them
 * finish immediately; shape morphs and container transforms also step aside then (`isReducedMotion`).
 *
 * It also provides the app's touch vibrations ([LocalAppHaptics]).
 *
 * @param dynamicColor Material You colors on Android 12+; the colors of [palette] otherwise or when false.
 * @param palette the color theme used without the wallpaper's colors (`docs/DESIGN_SYSTEM.md` §2.1).
 * @param contrast used where the system has no contrast setting (before Android 14); from Android 14 the system's
 *   contrast level replaces it ([systemContrastOrNull]), for the colors and the typography alike.
 * @param amoled true-black surfaces in dark theme.
 * @param chat how conversations look ([ChatStyle], `MaterialTheme.chatStyle`): message text size, bubble corners and
 *   wallpaper. * @param chatWallpaperSeeds the active account's chat wallpaper seeds while the colors come from it
 *   ([themeWallpaperSeeds], ADR 0045): its scheme for the current mode, made off the main thread unless prepared
 *   ([prepareChatWallpaperSchemes]); [palette]'s colors without a seed for that mode.
 */
@Composable
fun BonkiGramTheme(
    themeMode: ThemeMode = ThemeMode.System,
    dynamicColor: Boolean = true,
    palette: ThemePalette = ThemePalette.BonkiGram,
    contrast: Contrast = Contrast.Standard,
    amoled: Boolean = false,
    chat: ChatAppearance = ChatAppearance(),
    chatWallpaperSeeds: ChatWallpaperSeeds? = null,
    content: @Composable () -> Unit,
) {
    val dark = themeMode.isDark()
    val effectiveContrast = systemContrastOrNull() ?: contrast
    val basicScheme = rememberBonkiGramColorScheme(dark, dynamicColor, palette, effectiveContrast, amoled)
    // The chat wallpaper's colors where they are chosen and it has a seed; the basic colors otherwise (ADR 0045).
    val targetScheme =
        rememberChatWallpaperScheme(chatWallpaperSeeds, dark, effectiveContrast, amoled) ?: basicScheme
    val colorScheme =
        animateColorScheme(
            target = targetScheme,
            animationSpec = ExpressiveMotionScheme.defaultEffectsSpec(),
        )
    val categories =
        remember(targetScheme, dark, effectiveContrast) { categoryPalette(targetScheme, dark, effectiveContrast) }
    val amoledBlack = dark && amoled
    val bonkigramColors =
        remember(colorScheme, dark, categories, amoledBlack) {
            bonkigramColors(colorScheme, dark, categories, amoledBlack)
        }
    val settings =
        remember(dynamicColor, palette, contrast, amoled, dark, chat, chatWallpaperSeeds) {
            ThemeSettings(dynamicColor, palette, contrast, amoled, dark && amoled, chat, dark, chatWallpaperSeeds)
        }
    val fontWeightAdjustment = LocalConfiguration.current.fontWeightAdjustmentOrZero()
    val tracking = rememberAppTracking()
    val typographies =
        remember(fontWeightAdjustment, effectiveContrast) {
            scriptTypographies(fontWeightAdjustment, effectiveContrast)
        }
    val messageText =
        remember(chat.textScale, fontWeightAdjustment, effectiveContrast) {
            messageTextByScript(chat.textScale, fontWeightAdjustment, effectiveContrast)
        }
    val conversationStyle =
        remember(chat, tracking, messageText, colorScheme) {
            chatStyle(chat, messageText.of(tracking), BonkiGramShapes, colorScheme, messageText)
        }
    val experimentalTypography = bonkigramExperimentalTypography(fontWeightAdjustment, effectiveContrast)
    // The outermost theme's window covers the screen; a theme applied again inside a dialog keeps its inset.
    val screenTopInset = LocalScreenTopInset.current ?: WindowInsets.safeDrawing.only(WindowInsetsSides.Top)
    MaterialExpressiveTheme(
        colorScheme = colorScheme,
        motionScheme = ExpressiveMotionScheme,
        shapes = BonkiGramShapes,
        typography = typographies.of(tracking),
    ) {
        CompositionLocalProvider(
            LocalBonkiGramColors provides bonkigramColors,
            LocalBonkiGramSpacing provides DefaultSpacing,
            LocalBonkiGramSizes provides DefaultSizes,
            LocalRippleThemeConfiguration provides RippleDefaults.InsetFocusRingThemeConfiguration,
            LocalThemeSettings provides settings,
            LocalChatStyle provides conversationStyle,
            LocalExperimentalTypography provides experimentalTypography,
            LocalScriptTypographies provides typographies,
            LocalScreenTopInset provides screenTopInset,
            LocalAppHaptics provides rememberAppHaptics(),
            // Compose's own vibrations, a long press and the selection of text, go through the same place.
            content = { WindowHaptics(content) },
        )
    }
}

/**
 * [content] in the dark theme of the enclosing [BonkiGramTheme], with its colors, contrast and AMOLED settings,
 * whatever the theme mode: for immersive media, such as the media viewer, which shows photos and videos on black in
 * light theme too, so the media is what stands out, and its chrome and components are legible on the `scrim` behind
 * them.
 */
@Composable
fun BonkiGramDarkTheme(content: @Composable () -> Unit) {
    val settings = LocalThemeSettings.current
    BonkiGramTheme(
        themeMode = ThemeMode.Dark,
        dynamicColor = settings.dynamicColor,
        palette = settings.palette,
        contrast = settings.contrast,
        amoled = settings.amoled,
        chat = settings.chat,
        chatWallpaperSeeds = settings.chatWallpaperSeeds,
        content = content,
    )
}

/**
 * What [BonkiGramTheme] was given besides its theme mode, for [BonkiGramDarkTheme], whether its surfaces are true
 * black ([amoledBlack]: dark with AMOLED black on), and whether it is [dark].
 */
internal data class ThemeSettings(
    val dynamicColor: Boolean,
    val palette: ThemePalette,
    val contrast: Contrast,
    val amoled: Boolean,
    val amoledBlack: Boolean,
    val chat: ChatAppearance,
    val dark: Boolean = false,
    val chatWallpaperSeeds: ChatWallpaperSeeds? = null,
)

internal val LocalThemeSettings =
    staticCompositionLocalOf {
        ThemeSettings(
            dynamicColor = true,
            palette = ThemePalette.BonkiGram,
            contrast = Contrast.Standard,
            amoled = false,
            amoledBlack = false,
            chat = ChatAppearance(),
        )
    }

/**
 * Whether the enclosing [BonkiGramTheme] shows true-black surfaces: dark, with AMOLED black on (`docs/DESIGN_SYSTEM.md`
 * §2.1). For the few places whose roles differ then, e.g. settings pages, which turn black and move their rows onto
 * `surfaceContainer` (§2.2).
 */
@Composable
@ReadOnlyComposable
fun isAmoledBlack(): Boolean = LocalThemeSettings.current.amoledBlack

/**
 * Whether the enclosing [BonkiGramTheme] is dark right now: for what differs between the themes beyond their colors,
 * e.g. the account's wallpaper for dark theme and its dimming (`docs/DESIGN_SYSTEM.md` §6 "Chat appearance").
 */
@Composable
@ReadOnlyComposable
fun isDarkTheme(): Boolean = LocalThemeSettings.current.dark

/** Whether this mode resolves to the dark theme right now. */
@Composable
fun ThemeMode.isDark(): Boolean =
    when (this) {
        ThemeMode.System -> isSystemInDarkTheme()
        ThemeMode.Light -> false
        ThemeMode.Dark -> true
    }

/** The "Bold text" weight adjustment of Android 12+ (300 while it is on), or 0. */
private fun Configuration.fontWeightAdjustmentOrZero(): Int =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
        fontWeightAdjustment != Configuration.FONT_WEIGHT_ADJUSTMENT_UNDEFINED
    ) {
        fontWeightAdjustment
    } else {
        0
    }

internal val ExpressiveMotionScheme = MotionScheme.expressive()
private val DefaultSpacing = BonkiGramSpacing()
private val DefaultSizes = BonkiGramSizes()

/** The experimental look's display styles ([ExperimentalTypography]), provided by [BonkiGramTheme]. */
val LocalExperimentalTypography = staticCompositionLocalOf { bonkigramExperimentalTypography() }

/** The [ExperimentalTypography] provided by [BonkiGramTheme], for the experimental look only (§13). */
val MaterialTheme.experimentalTypography: ExperimentalTypography
    @Composable
    @ReadOnlyComposable
    get() = LocalExperimentalTypography.current
