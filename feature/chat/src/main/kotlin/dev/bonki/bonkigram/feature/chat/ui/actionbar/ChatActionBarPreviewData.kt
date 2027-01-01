package dev.bonki.bonkigram.feature.chat.ui.actionbar

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.domain.model.AccountInfo
import dev.bonki.bonkigram.core.domain.model.ChatActionBar
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

/** The action bars the previews and goldens show. */
internal object ChatActionBarPreviewData {
    /** Someone new wrote first: March 2024, a German number, a name changed on Oct 3, 2026. */
    val reportAddBlock =
        ActionBarUi(
            ChatActionBar.ReportAddBlock(
                canUnarchive = false,
                account = AccountInfo(3, 2024, "DE", lastNameChangeDate = 1_759_500_000L),
            ),
            name = "Ada",
        )

    val sharePhoneNumber = ActionBarUi(ChatActionBar.SharePhoneNumber, name = "Ada")

    val joinRequest =
        ActionBarUi(ChatActionBar.JoinRequest("Rust Berlin", isChannel = false, requestDate = 1_761_100_000L), "Ada")

    val reportSpam = ActionBarUi(ChatActionBar.ReportSpam(canUnarchive = true), name = null)
}

@BonkiGramPreviews
@Composable
private fun ChatActionBarReportAddBlockPreview() {
    BonkiGramPreview { ActionBarSlot(ChatActionBarPreviewData.reportAddBlock, onEvent = {}, PaddingValues()) }
}

@BonkiGramPreviews
@Composable
private fun ChatActionBarSharePhonePreview() {
    BonkiGramPreview { ActionBarSlot(ChatActionBarPreviewData.sharePhoneNumber, onEvent = {}, PaddingValues()) }
}

@BonkiGramPreviews
@Composable
private fun ChatActionBarJoinRequestPreview() {
    BonkiGramPreview { ActionBarSlot(ChatActionBarPreviewData.joinRequest, onEvent = {}, PaddingValues()) }
}

@BonkiGramPreviews
@Composable
private fun BlockAlertPreview() {
    BonkiGramPreview { BlockAlert(name = "Ada", onEvent = {}) }
}
