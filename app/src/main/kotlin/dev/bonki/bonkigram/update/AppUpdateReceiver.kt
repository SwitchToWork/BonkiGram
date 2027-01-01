package dev.bonki.bonkigram.update

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.common.ApplicationScope
import dev.bonki.bonkigram.core.data.update.UpdateInstallAnswers
import dev.bonki.bonkigram.core.domain.model.AppInfo
import dev.bonki.bonkigram.core.domain.repository.AppUpdateDownloads
import dev.bonki.bonkigram.core.domain.repository.AppUpdateInstaller
import dev.bonki.bonkigram.core.notifications.finishUpdate
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * What Android tells of an update (`docs/adr/0056-in-app-updater.md`): its answers to an installation, and that this
 * app was replaced ([finishUpdate]). Only in the overlay manifest of the builds that update themselves, and not
 * exported: Android itself reaches it all the same.
 */
class AppUpdateReceiver : BroadcastReceiver() {
    override fun onReceive(
        context: Context,
        intent: Intent,
    ) {
        val parts = EntryPointAccessors.fromApplication(context.applicationContext, Dependencies::class.java)
        when (intent.action) {
            ACTION_STATUS -> {
                (parts.appUpdateInstaller() as? UpdateInstallAnswers)?.onStatus(intent)
            }

            Intent.ACTION_MY_PACKAGE_REPLACED -> {
                val pending = goAsync()
                parts.applicationScope().launch {
                    try {
                        finishUpdate(context, parts.appInfo(), parts.appUpdateDownloads())
                    } finally {
                        pending.finish()
                    }
                }
            }
        }
    }

    /** What the receiver takes from the app's graph. */
    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface Dependencies {
        fun appInfo(): AppInfo

        fun appUpdateInstaller(): AppUpdateInstaller

        fun appUpdateDownloads(): AppUpdateDownloads

        @ApplicationScope
        fun applicationScope(): CoroutineScope
    }

    companion object {
        private const val ACTION_STATUS = "dev.bonki.bonkigram.action.UPDATE_STATUS"

        /** The explicit broadcast that Android answers an installation with. */
        fun statusIntent(context: Context): Intent =
            Intent(context, AppUpdateReceiver::class.java).setAction(ACTION_STATUS)
    }
}
