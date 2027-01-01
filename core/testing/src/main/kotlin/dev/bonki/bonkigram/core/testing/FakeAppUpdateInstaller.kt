package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.domain.model.AppUpdate
import dev.bonki.bonkigram.core.domain.model.AppUpdateInstall
import dev.bonki.bonkigram.core.domain.repository.AppUpdateInstaller
import kotlinx.coroutines.flow.MutableStateFlow

/** [AppUpdateInstaller] that a test moves; [installed] and [opened] are the versions it was asked for. */
class FakeAppUpdateInstaller : AppUpdateInstaller {
    override val state = MutableStateFlow(AppUpdateInstall.Idle)
    override val isInCall = MutableStateFlow(false)

    /** What Android says: whether BonkiGram may install apps, and whether its own installer can be opened. */
    var allowed = true
    var opensInstaller = true

    val installed = mutableListOf<String>()
    val opened = mutableListOf<String>()

    override fun isAllowed(): Boolean = allowed

    override fun install(update: AppUpdate) {
        installed += update.versionName
        state.value = AppUpdateInstall.Installing
    }

    override fun openInstaller(update: AppUpdate): Boolean {
        opened += update.versionName
        return opensInstaller
    }
}
