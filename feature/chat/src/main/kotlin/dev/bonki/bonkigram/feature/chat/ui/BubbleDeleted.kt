package dev.bonki.bonkigram.feature.chat.ui

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer

/** How light a message kept as deleted is drawn (entinyGram E053): the bubble's content, its mark and its time. */
private const val DELETED_ALPHA = 0.6f

/**
 * A message kept as deleted is drawn a little lighter (entinyGram E053): it is not part of the chat any more. Drawn in
 * the graphics layer, so nothing recomposes for it.
 */
internal fun Modifier.deletedDim(isDeleted: Boolean): Modifier =
    if (isDeleted) graphicsLayer { alpha = DELETED_ALPHA } else this
