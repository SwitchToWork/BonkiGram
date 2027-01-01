package dev.bonki.bonkigram.feature.profile.ui

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.core.ui.preview.BonkiGramVariantPreviews
import dev.bonki.bonkigram.feature.profile.ui.preview.ProfilePreviewData

/** Someone not in the contacts who wrote first: the card above the actions, and their phone number hidden. */
@BonkiGramPreviews
@BonkiGramVariantPreviews
@Composable
private fun ProfileScreenStrangerPreview() {
    ProfileScreenPreviewContent(ProfilePreviewData.stranger, ProfilePreviewData.emptyMedia)
}
