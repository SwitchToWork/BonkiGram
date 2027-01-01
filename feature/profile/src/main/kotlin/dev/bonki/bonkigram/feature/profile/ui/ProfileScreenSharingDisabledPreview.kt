package dev.bonki.bonkigram.feature.profile.ui

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.profile.ui.preview.ProfilePreviewData

/** A private chat with "Disable sharing" on: the Info group says so. */
@BonkiGramPreviews
@Composable
private fun ProfileScreenSharingDisabledPreview() {
    ProfileScreenPreviewContent(ProfilePreviewData.sharingDisabled)
}
