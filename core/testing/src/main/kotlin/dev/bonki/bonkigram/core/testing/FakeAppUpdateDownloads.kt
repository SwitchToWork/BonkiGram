package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.domain.model.AppUpdate
import dev.bonki.bonkigram.core.domain.model.AppUpdateDownload
import dev.bonki.bonkigram.core.domain.repository.AppUpdateDownloads
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/** [AppUpdateDownloads] whose one download is at [state], which a test moves; what is asked for is in [calls]. */
class FakeAppUpdateDownloads(
    state: AppUpdateDownload = AppUpdateDownload.NotStarted(),
) : AppUpdateDownloads {
    val state = MutableStateFlow(state)

    /** "start 2.10.0", "cancel 2.10.0" and "keep 2.10.0", in order. */
    val calls = mutableListOf<String>()

    override fun download(update: AppUpdate): Flow<AppUpdateDownload> = state

    override fun start(update: AppUpdate) {
        calls += "start ${update.versionName}"
    }

    override fun cancel(update: AppUpdate) {
        calls += "cancel ${update.versionName}"
    }

    override suspend fun keepOnly(update: AppUpdate?) {
        calls += "keep ${update?.versionName}"
    }
}
