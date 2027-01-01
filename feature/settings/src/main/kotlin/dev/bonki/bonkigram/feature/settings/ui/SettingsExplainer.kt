package dev.bonki.bonkigram.feature.settings.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.bonki.bonkigram.core.ui.illustration.Illustration
import dev.bonki.bonkigram.core.ui.illustration.IllustrationScene
import dev.bonki.bonkigram.core.ui.illustration.Illustrations
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

/**
 * A feature page's explainer (`docs/adr/0046-illustrations.md` point 8): its 120 × 120 [scene], first on the page and
 * centred above its first group. It shows each time the page opens. It is decorative, like every illustration, and
 * cannot be dismissed: the page's groups and footers carry its meaning.
 */
@Composable
internal fun SettingsExplainer(
    scene: IllustrationScene,
    modifier: Modifier = Modifier,
) {
    Box(modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { Illustration(scene) }
}

@BonkiGramPreviews
@Composable
private fun SettingsExplainerPreview() {
    BonkiGramPreview { SettingsExplainer(Illustrations.s42) }
}
