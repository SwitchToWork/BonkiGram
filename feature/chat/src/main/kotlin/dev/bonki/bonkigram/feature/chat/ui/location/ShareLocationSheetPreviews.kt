package dev.bonki.bonkigram.feature.chat.ui.location

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.core.ui.theme.spacing
import dev.bonki.bonkigram.feature.chat.ui.preview.LocationPreviewData

// Previews of every step of the "Location" sheet ([ShareLocationContent]), light and dark.

@BonkiGramPreviews
@Composable
private fun ShareLocationPermissionPreview() {
    BonkiGramPreview { ShareLocationPreviewContent(ShareLocationUiState.Permission()) }
}

@BonkiGramPreviews
@Composable
private fun ShareLocationDeniedPreview() {
    BonkiGramPreview { ShareLocationPreviewContent(ShareLocationUiState.Permission(deniedForGood = true)) }
}

@BonkiGramPreviews
@Composable
private fun ShareLocationSearchingPreview() {
    BonkiGramPreview { ShareLocationPreviewContent(ShareLocationUiState.Locating()) }
}

@BonkiGramPreviews
@Composable
private fun ShareLocationFoundPreview() {
    BonkiGramPreview { ShareLocationPreviewContent(LocationPreviewData.found) }
}

@BonkiGramPreviews
@Composable
private fun ShareLocationRefiningPreview() {
    BonkiGramPreview { ShareLocationPreviewContent(LocationPreviewData.refining) }
}

@BonkiGramPreviews
@Composable
private fun ShareLocationApproximatePreview() {
    BonkiGramPreview { ShareLocationPreviewContent(LocationPreviewData.approximate) }
}

@BonkiGramPreviews
@Composable
private fun ShareLocationNotFoundPreview() {
    BonkiGramPreview { ShareLocationPreviewContent(ShareLocationUiState.NotFound) }
}

@Composable
private fun ShareLocationPreviewContent(state: ShareLocationUiState) {
    ShareLocationContent(
        state = state,
        canSchedule = true,
        canOpenMaps = true,
        onEvent = {},
        onSend = { _, _ -> },
        onSchedule = {},
        modifier = Modifier.padding(top = MaterialTheme.spacing.large),
    )
}
