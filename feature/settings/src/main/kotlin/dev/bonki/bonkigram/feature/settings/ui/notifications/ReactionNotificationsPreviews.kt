package dev.bonki.bonkigram.feature.settings.ui.notifications

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.domain.model.ReactionNotificationSettings
import dev.bonki.bonkigram.core.domain.model.ReactionNotificationSource
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@BonkiGramPreviews
@Composable
private fun ReactionNotificationsScreenPreview() {
    BonkiGramPreview {
        ReactionNotificationsScreen(
            ReactionNotificationsPreviewStates.content,
            onEvent = {},
            onBack = {},
        )
    }
}

@BonkiGramPreviews
@Composable
private fun ReactionNotificationsScreenLoadingPreview() {
    BonkiGramPreview {
        ReactionNotificationsScreen(
            ReactionNotificationsPreviewStates.loading,
            onEvent = {},
            onBack = {},
        )
    }
}
