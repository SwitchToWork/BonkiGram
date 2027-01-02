package dev.bonki.bonkigram.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.repository.DisableSecureFlagRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

/** [DisableSecureFlagRepository] in the app's settings ([SettingsDataStore]); a missing key reads as off. */
@Singleton
class DataStoreDisableSecureFlagRepository
    @Inject
    constructor(
        @param:SettingsDataStore private val dataStore: DataStore<Preferences>,
    ) : DisableSecureFlagRepository {
        override val enabled: Flow<Boolean> =
            dataStore.data
                .catch { error -> if (error is IOException) emit(emptyPreferences()) else throw error }
                .map { it[DISABLE_SECURE_FLAG] ?: false }
                .distinctUntilChanged()

        override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> =
            try {
                dataStore.edit { it[DISABLE_SECURE_FLAG] = enabled }
                Outcome.Success(Unit)
            } catch (error: IOException) {
                Outcome.Failure(DomainError.Unknown(code = 0, message = "Settings not saved: ${error.message}"))
            }
    }

// The key in the settings file; renaming it loses what users saved under it.
private val DISABLE_SECURE_FLAG = booleanPreferencesKey("bonki.disable_secure_flag")
