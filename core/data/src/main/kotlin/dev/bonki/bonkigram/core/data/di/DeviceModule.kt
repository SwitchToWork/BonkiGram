package dev.bonki.bonkigram.core.data.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.data.account.AccountsSignedInUsers
import dev.bonki.bonkigram.core.data.account.SignedInUsers
import dev.bonki.bonkigram.core.data.backup.AndroidBackupDocuments
import dev.bonki.bonkigram.core.data.backup.AndroidBackupKeyStore
import dev.bonki.bonkigram.core.data.backup.BackupDocuments
import dev.bonki.bonkigram.core.data.backup.BackupKeyStore
import dev.bonki.bonkigram.core.data.backup.DocumentBackupFolderRepository
import dev.bonki.bonkigram.core.data.backup.KeystoreAutomaticBackupRepository
import dev.bonki.bonkigram.core.data.backup.LocalBackupRepository
import dev.bonki.bonkigram.core.data.emoji.AndroidEmojiCatalogRepository
import dev.bonki.bonkigram.core.data.repository.AndroidBatterySaverRepository
import dev.bonki.bonkigram.core.data.repository.AndroidDeviceContactsRepository
import dev.bonki.bonkigram.core.data.repository.AndroidDeviceLanguageDetector
import dev.bonki.bonkigram.core.data.repository.AndroidDeviceLocationRepository
import dev.bonki.bonkigram.core.data.repository.AndroidDeviceTextFinder
import dev.bonki.bonkigram.core.data.repository.AndroidNetworkRepository
import dev.bonki.bonkigram.core.data.repository.AndroidPickedPhotoRepository
import dev.bonki.bonkigram.core.data.repository.AndroidPickedSongRepository
import dev.bonki.bonkigram.core.data.repository.AndroidPictureFiles
import dev.bonki.bonkigram.core.data.repository.AndroidSharedStorageRepository
import dev.bonki.bonkigram.core.data.repository.AndroidWebViewSupportRepository
import dev.bonki.bonkigram.core.data.repository.DefaultAccountGraphs
import dev.bonki.bonkigram.core.data.repository.DefaultAppLockRepository
import dev.bonki.bonkigram.core.data.repository.DefaultAutoDownloadPolicy
import dev.bonki.bonkigram.core.data.repository.DefaultDemoRepository
import dev.bonki.bonkigram.core.data.repository.DefaultDeviceAccountsRepository
import dev.bonki.bonkigram.core.data.repository.DefaultDevicePushRepository
import dev.bonki.bonkigram.core.data.repository.DefaultPowerSavingPolicy
import dev.bonki.bonkigram.core.data.repository.DocumentDownloadsFolderRepository
import dev.bonki.bonkigram.core.data.repository.FilePhotoDrawingRepository
import dev.bonki.bonkigram.core.data.repository.InMemoryShownChatListRepository
import dev.bonki.bonkigram.core.data.transcription.AndroidVoiceTranscriber
import dev.bonki.bonkigram.core.domain.repository.AccountGraphs
import dev.bonki.bonkigram.core.domain.repository.AppLockRepository
import dev.bonki.bonkigram.core.domain.repository.AutoDownloadPolicy
import dev.bonki.bonkigram.core.domain.repository.AutomaticBackupRepository
import dev.bonki.bonkigram.core.domain.repository.BackupFolderRepository
import dev.bonki.bonkigram.core.domain.repository.BackupRepository
import dev.bonki.bonkigram.core.domain.repository.BatterySaverRepository
import dev.bonki.bonkigram.core.domain.repository.DemoRepository
import dev.bonki.bonkigram.core.domain.repository.DeviceAccountsRepository
import dev.bonki.bonkigram.core.domain.repository.DeviceContactsRepository
import dev.bonki.bonkigram.core.domain.repository.DeviceLanguageDetector
import dev.bonki.bonkigram.core.domain.repository.DeviceLocationRepository
import dev.bonki.bonkigram.core.domain.repository.DevicePushRepository
import dev.bonki.bonkigram.core.domain.repository.DeviceTextFinder
import dev.bonki.bonkigram.core.domain.repository.DownloadsFolderRepository
import dev.bonki.bonkigram.core.domain.repository.EmojiCatalogRepository
import dev.bonki.bonkigram.core.domain.repository.NetworkRepository
import dev.bonki.bonkigram.core.domain.repository.PhotoDrawingRepository
import dev.bonki.bonkigram.core.domain.repository.PickedPhotoRepository
import dev.bonki.bonkigram.core.domain.repository.PickedSongRepository
import dev.bonki.bonkigram.core.domain.repository.PictureFiles
import dev.bonki.bonkigram.core.domain.repository.PowerSavingPolicy
import dev.bonki.bonkigram.core.domain.repository.SharedStorageRepository
import dev.bonki.bonkigram.core.domain.repository.ShownChatListRepository
import dev.bonki.bonkigram.core.domain.repository.VoiceTranscriber
import dev.bonki.bonkigram.core.domain.repository.WebViewSupportRepository

/**
 * What belongs to the device rather than to an account (`docs/adr/0031-multiple-accounts.md`): the network, Battery
 * Saver, the phone's contacts and location, shared storage, the emoji the fonts draw, the passcode lock. One instance
 * for every account.
 */
@Suppress("TooManyFunctions")
@Module
@InstallIn(SingletonComponent::class)
interface DeviceModule {
    /** The passcode lock is the app's: one for every account. */
    @Binds
    fun appLockRepository(repository: DefaultAppLockRepository): AppLockRepository

    @Binds
    fun deviceAccountsRepository(repository: DefaultDeviceAccountsRepository): DeviceAccountsRepository

    @Binds
    fun accountGraphs(graphs: DefaultAccountGraphs): AccountGraphs

    /** Backups hold the settings and every account (docs/adr/0039): one for the device. */
    @Binds
    fun backupRepository(repository: LocalBackupRepository): BackupRepository

    @Binds
    fun backupDocuments(documents: AndroidBackupDocuments): BackupDocuments

    @Binds
    fun backupFolderRepository(repository: DocumentBackupFolderRepository): BackupFolderRepository

    @Binds
    fun backupKeyStore(keys: AndroidBackupKeyStore): BackupKeyStore

    @Binds
    fun automaticBackupRepository(repository: KeystoreAutomaticBackupRepository): AutomaticBackupRepository

    /** The demo is the device's: it shows instead of the accounts while it is on (docs/adr/0034). */
    @Binds
    fun demoRepository(repository: DefaultDemoRepository): DemoRepository

    @Binds
    fun devicePushRepository(repository: DefaultDevicePushRepository): DevicePushRepository

    @Binds
    fun signedInUsers(users: AccountsSignedInUsers): SignedInUsers

    @Binds
    fun deviceContactsRepository(repository: AndroidDeviceContactsRepository): DeviceContactsRepository

    @Binds
    fun pickedPhotoRepository(repository: AndroidPickedPhotoRepository): PickedPhotoRepository

    /** A photo editor's long drawing is the device's, as the editor's saved state is (docs/adr/0054). */
    @Binds
    fun photoDrawingRepository(repository: FilePhotoDrawingRepository): PhotoDrawingRepository

    @Binds
    fun pickedSongRepository(repository: AndroidPickedSongRepository): PickedSongRepository

    @Binds
    fun pictureFiles(files: AndroidPictureFiles): PictureFiles

    @Binds
    fun sharedStorageRepository(repository: AndroidSharedStorageRepository): SharedStorageRepository

    @Binds
    fun downloadsFolderRepository(repository: DocumentDownloadsFolderRepository): DownloadsFolderRepository

    @Binds
    fun deviceLocationRepository(repository: AndroidDeviceLocationRepository): DeviceLocationRepository

    @Binds
    fun webViewSupportRepository(repository: AndroidWebViewSupportRepository): WebViewSupportRepository

    @Binds
    fun emojiCatalogRepository(repository: AndroidEmojiCatalogRepository): EmojiCatalogRepository

    @Binds
    fun networkRepository(repository: AndroidNetworkRepository): NetworkRepository

    @Binds
    fun autoDownloadPolicy(policy: DefaultAutoDownloadPolicy): AutoDownloadPolicy

    @Binds
    fun batterySaverRepository(repository: AndroidBatterySaverRepository): BatterySaverRepository

    @Binds
    fun powerSavingPolicy(policy: DefaultPowerSavingPolicy): PowerSavingPolicy

    @Binds
    fun deviceLanguageDetector(detector: AndroidDeviceLanguageDetector): DeviceLanguageDetector

    @Binds
    fun deviceTextFinder(finder: AndroidDeviceTextFinder): DeviceTextFinder

    @Binds
    fun voiceTranscriber(transcriber: AndroidVoiceTranscriber): VoiceTranscriber

    /** The Chats tab's shown list is the app's, whichever account shows. */
    @Binds
    fun shownChatListRepository(repository: InMemoryShownChatListRepository): ShownChatListRepository
}
