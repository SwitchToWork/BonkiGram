package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.model.SavedDownloadsFolder
import dev.bonki.bonkigram.core.domain.repository.DownloadsFolderSettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow

/** [DownloadsFolderSettingsRepository] in memory; [failure] makes saving fail. */
class FakeDownloadsFolderSettingsRepository : DownloadsFolderSettingsRepository {
    override val folder = MutableStateFlow<SavedDownloadsFolder?>(null)

    /** What saving fails with; null saves. */
    var failure: DomainError? = null

    override suspend fun setFolder(folder: SavedDownloadsFolder?): Outcome<Unit> {
        failure?.let { return Outcome.Failure(it) }
        this.folder.value = folder
        return Outcome.Success(Unit)
    }
}
