package dev.bonki.bonkigram.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import javax.inject.Inject

/**
 * Makes the in-app updater's store where BonkiGram updates itself (`docs/adr/0056-in-app-updater.md`). The other
 * builds never call it, so R8 leaves [DataStoreAppUpdateStore] out of them.
 */
class AppUpdateStoreFactory
    @Inject
    constructor(
        @param:SettingsDataStore private val dataStore: DataStore<Preferences>,
    ) {
        fun create(): DataStoreAppUpdateStore = DataStoreAppUpdateStore(dataStore)
    }
