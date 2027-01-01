package dev.bonki.bonkigram.core.datastore.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStoreFile
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.common.Dispatcher
import dev.bonki.bonkigram.core.common.BonkiGramDispatchers.IO
import dev.bonki.bonkigram.core.datastore.DataStoreAccountNotificationsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreAppearanceRepository
import dev.bonki.bonkigram.core.datastore.DataStoreAutoDownloadRepository
import dev.bonki.bonkigram.core.datastore.DataStoreBackupSettingsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreCallSettingsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreChatWallpaperSeedsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreContactSyncSettingsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreKeepConnectedRepository
import dev.bonki.bonkigram.core.datastore.DataStoreKeywordAlertsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreMutedWordsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreNotificationPromptRepository
import dev.bonki.bonkigram.core.datastore.DataStorePasscodeRepository
import dev.bonki.bonkigram.core.datastore.DataStorePlaybackSettingsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreSettingsBackupRepository
import dev.bonki.bonkigram.core.datastore.DataStoreTranscriptionSettingsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreUnifiedPushRepository
import dev.bonki.bonkigram.core.datastore.DataStoreViewerHintsRepository
import dev.bonki.bonkigram.core.datastore.DataStoreWallpaperSeedRepository
import dev.bonki.bonkigram.core.datastore.SettingsDataStore
import dev.bonki.bonkigram.core.domain.repository.AccountNotificationsRepository
import dev.bonki.bonkigram.core.domain.repository.AppearanceRepository
import dev.bonki.bonkigram.core.domain.repository.AutoDownloadRepository
import dev.bonki.bonkigram.core.domain.repository.BackupSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.CallSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.ChatWallpaperSeedsRepository
import dev.bonki.bonkigram.core.domain.repository.ContactSyncSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.KeepConnectedRepository
import dev.bonki.bonkigram.core.domain.repository.KeywordAlertsRepository
import dev.bonki.bonkigram.core.domain.repository.MutedWordsRepository
import dev.bonki.bonkigram.core.domain.repository.NotificationPromptRepository
import dev.bonki.bonkigram.core.domain.repository.PasscodeRepository
import dev.bonki.bonkigram.core.domain.repository.PlaybackSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.SettingsBackupRepository
import dev.bonki.bonkigram.core.domain.repository.TranscriptionSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.UnifiedPushRepository
import dev.bonki.bonkigram.core.domain.repository.ViewerHintsRepository
import dev.bonki.bonkigram.core.domain.repository.WallpaperSeedRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import javax.inject.Singleton

/**
 * The app's settings file, a Preferences DataStore in `filesDir/datastore/settings.preferences_pb` (never backed up:
 * the app allows no backup), and the repositories on it. One instance per process: DataStore refuses two for one
 * file. It reads and writes on the IO dispatcher, in a scope that lives as long as the process.
 */
@Module
@InstallIn(SingletonComponent::class)
@Suppress("TooManyFunctions") // One binding per settings repository, as RepositoryModule has one per repository.
interface DataStoreModule {
    @Binds
    fun appearanceRepository(repository: DataStoreAppearanceRepository): AppearanceRepository

    @Binds
    fun wallpaperSeedRepository(repository: DataStoreWallpaperSeedRepository): WallpaperSeedRepository

    @Binds
    fun chatWallpaperSeedsRepository(repository: DataStoreChatWallpaperSeedsRepository): ChatWallpaperSeedsRepository

    @Binds
    fun notificationPromptRepository(repository: DataStoreNotificationPromptRepository): NotificationPromptRepository

    @Binds
    fun viewerHintsRepository(repository: DataStoreViewerHintsRepository): ViewerHintsRepository

    @Binds
    fun keepConnectedRepository(repository: DataStoreKeepConnectedRepository): KeepConnectedRepository

    @Binds
    fun unifiedPushRepository(repository: DataStoreUnifiedPushRepository): UnifiedPushRepository

    @Binds
    fun accountNotificationsRepository(
        repository: DataStoreAccountNotificationsRepository,
    ): AccountNotificationsRepository

    @Binds
    fun playbackSettingsRepository(repository: DataStorePlaybackSettingsRepository): PlaybackSettingsRepository

    @Binds
    fun settingsBackupRepository(repository: DataStoreSettingsBackupRepository): SettingsBackupRepository

    @Binds
    fun backupSettingsRepository(repository: DataStoreBackupSettingsRepository): BackupSettingsRepository

    @Binds
    fun keywordAlertsRepository(repository: DataStoreKeywordAlertsRepository): KeywordAlertsRepository

    @Binds
    fun mutedWordsRepository(repository: DataStoreMutedWordsRepository): MutedWordsRepository

    @Binds
    fun transcriptionSettingsRepository(
        repository: DataStoreTranscriptionSettingsRepository,
    ): TranscriptionSettingsRepository

    @Binds
    fun callSettingsRepository(repository: DataStoreCallSettingsRepository): CallSettingsRepository

    @Binds
    fun passcodeRepository(repository: DataStorePasscodeRepository): PasscodeRepository

    @Binds
    fun autoDownloadRepository(repository: DataStoreAutoDownloadRepository): AutoDownloadRepository

    @Binds
    fun contactSyncSettingsRepository(
        repository: DataStoreContactSyncSettingsRepository,
    ): ContactSyncSettingsRepository

    companion object {
        @Provides
        @Singleton
        @SettingsDataStore
        fun settingsDataStore(
            @ApplicationContext context: Context,
            @Dispatcher(IO) ioDispatcher: CoroutineDispatcher,
        ): DataStore<Preferences> =
            PreferenceDataStoreFactory.create(
                // A corrupt file starts over with the defaults rather than failing every read.
                corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
                scope = CoroutineScope(SupervisorJob() + ioDispatcher),
                produceFile = { context.preferencesDataStoreFile(SETTINGS_FILE) },
            )

        private const val SETTINGS_FILE = "settings"
    }
}
