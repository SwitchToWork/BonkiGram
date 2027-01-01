package dev.bonki.bonkigram.feature.settings.ui.backup

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.domain.model.BackupFileInfo
import dev.bonki.bonkigram.core.domain.model.BackupFrequency
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import java.time.Instant

private val LastBackup =
    BackupFileInfo(
        document = "content://tree/backups/1",
        name = "BonkiGram backup 2026-11-18.pgbackup",
        modifiedAt = Instant.parse("2026-11-18T10:00:00Z"),
        sizeBytes = 18_432,
    )

@Composable
private fun Sample(state: BackupUiState) {
    BonkiGramPreview { BackupScreen(state = state, onEvent = {}, onPickFolder = {}, onPickFile = {}, onBack = {}) }
}

@BonkiGramPreviews
@Composable
private fun BackupLoadingPreview() = Sample(BackupUiState.Loading)

@BonkiGramPreviews
@Composable
private fun BackupNoFolderPreview() = Sample(BackupUiState.Content())

/** A folder just picked: weekly backups chosen, waiting for the first backup with a password. */
@BonkiGramPreviews
@Composable
private fun BackupNoBackupYetPreview() =
    Sample(BackupUiState.Content(folderName = "Backups", automatic = BackupFrequency.Weekly))

@BonkiGramPreviews
@Composable
private fun BackupContentPreview() =
    Sample(
        BackupUiState.Content(
            folderName = "Backups",
            lastBackup = LastBackup,
            automatic = BackupFrequency.Weekly,
            automaticReady = true,
        ),
    )

@BonkiGramPreviews
@Composable
private fun BackupAutomaticOffPreview() =
    Sample(BackupUiState.Content(folderName = "Backups", lastBackup = LastBackup, automatic = BackupFrequency.Off))

@BonkiGramPreviews
@Composable
private fun BackupBackingUpPreview() =
    Sample(BackupUiState.Content(folderName = "Backups", lastBackup = LastBackup, backingUp = true))
