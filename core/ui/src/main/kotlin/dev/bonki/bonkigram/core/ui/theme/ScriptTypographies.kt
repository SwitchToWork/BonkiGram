package dev.bonki.bonkigram.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import dev.bonki.bonkigram.core.domain.model.Contrast

/** The theme's typography with each [Tracking], for [typographyFor]: both cached by [bonkigramTypography]. */
@Immutable
internal class ScriptTypographies(
    val googleSansFlex: Typography,
    val material: Typography,
) {
    fun of(tracking: Tracking): Typography = if (tracking == Tracking.Material) material else googleSansFlex
}

internal fun scriptTypographies(
    fontWeightAdjustment: Int,
    contrast: Contrast,
) = ScriptTypographies(
    googleSansFlex = bonkigramTypography(fontWeightAdjustment, contrast, Tracking.GoogleSansFlex),
    material = bonkigramTypography(fontWeightAdjustment, contrast, Tracking.Material),
)

internal val LocalScriptTypographies = staticCompositionLocalOf<ScriptTypographies?> { null }
