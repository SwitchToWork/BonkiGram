package dev.bonki.bonkigram.feature.chat.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import dev.bonki.bonkigram.core.ui.component.SponsoredSheet
import dev.bonki.bonkigram.core.ui.component.SponsoredSheetActions
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.chat.ui.preview.SponsoredPreviewData
import dev.bonki.bonkigram.core.ui.component.SponsoredMessageSheet as SharedSponsoredMessageSheet

/**
 * The conversation's "About this ad": `core:ui`'s shared sheet ([SharedSponsoredMessageSheet]), its actions sent as
 * [SponsoredEvent]s to the view model, which closes it once a report is done.
 */
@Composable
internal fun SponsoredMessageSheet(
    sheet: SponsoredSheet,
    onEvent: (ChatEvent) -> Unit,
) {
    val currentOnEvent by rememberUpdatedState(onEvent)
    val actions =
        remember {
            SponsoredSheetActions(
                onDismiss = { currentOnEvent(SponsoredEvent.DismissInfo) },
                onReport = { currentOnEvent(SponsoredEvent.Report) },
                onChooseOption = { currentOnEvent(SponsoredEvent.ChooseReportOption(it)) },
                onBack = { currentOnEvent(SponsoredEvent.BackToInfo) },
            )
        }
    SharedSponsoredMessageSheet(sheet, actions)
}

@BonkiGramPreviews
@Composable
private fun SponsoredMessageSheetInfoPreview() {
    BonkiGramPreview { SponsoredMessageSheet(SponsoredPreviewData.info, onEvent = {}) }
}

@BonkiGramPreviews
@Composable
private fun SponsoredMessageSheetReportPreview() {
    BonkiGramPreview { SponsoredMessageSheet(SponsoredPreviewData.reportStep, onEvent = {}) }
}
