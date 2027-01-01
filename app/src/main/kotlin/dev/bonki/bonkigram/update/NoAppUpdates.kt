package dev.bonki.bonkigram.update

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.model.AppUpdate
import dev.bonki.bonkigram.core.domain.model.AppUpdateCheck
import dev.bonki.bonkigram.core.domain.model.AppUpdateDownload
import dev.bonki.bonkigram.core.domain.model.AppUpdateDownloadResult
import dev.bonki.bonkigram.core.domain.model.AppUpdateStatus
import dev.bonki.bonkigram.core.domain.model.StoredAppUpdate
import dev.bonki.bonkigram.core.domain.repository.AppUpdateDownloader
import dev.bonki.bonkigram.core.domain.repository.AppUpdateDownloads
import dev.bonki.bonkigram.core.domain.repository.AppUpdateRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/** The updater of a build that does not update itself, as the one in Google Play: it is never active. */
internal object NoAppUpdates : AppUpdateRepository, AppUpdateDownloads, AppUpdateDownloader {
    override val isActive: Flow<Boolean> = flowOf(false)
    override val status: Flow<AppUpdateStatus> = flowOf(AppUpdateStatus())

    override suspend fun setChecksDaily(enabled: Boolean): Outcome<Unit> = Outcome.Success(Unit)

    override suspend fun check(): AppUpdateCheck = AppUpdateCheck.Failed

    override suspend fun checkIfDue() = Unit

    override suspend fun hideCard() = Unit

    override fun download(update: AppUpdate): Flow<AppUpdateDownload> = flowOf(AppUpdateDownload.NotStarted())

    override fun start(update: AppUpdate) = Unit

    override fun cancel(update: AppUpdate) = Unit

    override suspend fun stored(update: AppUpdate) = StoredAppUpdate(bytes = 0, isReady = false)

    override suspend fun download(
        update: AppUpdate,
        onProgress: suspend (bytes: Long) -> Unit,
    ): AppUpdateDownloadResult = AppUpdateDownloadResult.NoConnection

    override suspend fun keepOnly(update: AppUpdate?) = Unit
}
