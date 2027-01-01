package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer

/** How far a row gives under a switch that just turned: a small give, then back to its size on the motion spring. */
private const val PULSE_SCALE = 0.97f

/**
 * Gives this row a small spring pulse each time [checked] changes (not on the first time it shows), on the motion
 * scheme's fast spatial spring: the row answers the switch's turn before the thumb settles. Drawn in the graphics
 * layer, so it neither recomposes nor lays out the row again.
 */
@Composable
internal fun Modifier.togglePulse(checked: Boolean): Modifier {
    val scale = remember { Animatable(1f) }
    var shown by remember { mutableStateOf(false) }
    val spring = MaterialTheme.motionScheme.fastSpatialSpec<Float>()
    LaunchedEffect(checked) {
        if (!shown) {
            shown = true
        } else {
            scale.snapTo(PULSE_SCALE)
            scale.animateTo(1f, spring)
        }
    }
    return graphicsLayer {
        scaleX = scale.value
        scaleY = scale.value
    }
}
