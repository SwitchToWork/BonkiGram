package dev.bonki.bonkigram.feature.settings.ui.profilecolor

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import dev.bonki.bonkigram.core.domain.model.AccentColorOption
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList

/** Sample "Your color" pages for previews and goldens. */
internal object ProfileColorPreviewData {
    val content =
        ProfileColorUiState.Content(
            userId = 7,
            name = "YamTee",
            photo = null,
            current = 5,
            chosen = 0,
            colors = (0..6).map { AccentColorOption(it, it) }.toImmutableList(),
            premiumColors =
                persistentListOf(AccentColorOption(8, 0), AccentColorOption(9, 4), AccentColorOption(10, 2)),
        )
}

internal class ProfileColorStates : PreviewParameterProvider<ProfileColorUiState> {
    override val values = sequenceOf(ProfileColorPreviewData.content, ProfileColorUiState.Loading)
}

@BonkiGramPreviews
@Composable
private fun ProfileColorScreenPreview(
    @PreviewParameter(ProfileColorStates::class) state: ProfileColorUiState,
) {
    BonkiGramPreview { ProfileColorScreen(state, onEvent = {}, onBack = {}) }
}
