package dev.bonki.bonkigram.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.repository.LocalPinnedChatsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

/**
 * [LocalPinnedChatsRepository] in the app's settings ([SettingsDataStore]): the chat ids joined by commas, newest
 * first. A file that cannot be read and a missing key read as none.
 */
@Singleton
class DataStoreLocalPinnedChatsRepository
    @Inject
    constructor(
        @param:SettingsDataStore private val dataStore: DataStore<Preferences>,
    ) : LocalPinnedChatsRepository {
        override val pinned: Flow<List<Long>> =
            dataStore.data
                .catch { error -> if (error is IOException) emit(emptyPreferences()) else throw error }
                .map { preferences -> preferences.pins() }
                .distinctUntilChanged()

        override suspend fun pin(chatId: Long): Outcome<Unit> =
            edit { list -> (listOf(chatId) + list.filterNot { it == chatId }).take(MAX_PINS) }

        override suspend fun unpin(chatId: Long): Outcome<Unit> = edit { list -> list.filterNot { it == chatId } }

        /** Replaces the list with [change] of it. */
        private suspend fun edit(change: (List<Long>) -> List<Long>): Outcome<Unit> =
            try {
                dataStore.edit { preferences ->
                    val current =
                        preferences[LOCAL_PINS].orEmpty().split(SEPARATOR).mapNotNull { it.toLongOrNull() }
                    preferences[LOCAL_PINS] = change(current).joinToString(SEPARATOR)
                }
                Outcome.Success(Unit)
            } catch (error: IOException) {
                Outcome.Failure(DomainError.Unknown(code = 0, message = "Settings not saved: ${error.message}"))
            }

        private companion object {
            /** As many as the chat list can show pinned; more would never be reached. */
            const val MAX_PINS = 100
        }
    }

/** The chat ids pinned locally in this settings file, newest first. */
private fun Preferences.pins(): List<Long> =
    this[LOCAL_PINS].orEmpty().split(SEPARATOR).mapNotNull { it.toLongOrNull() }

/** What the ids are joined by in the settings file. */
private const val SEPARATOR = ","

// The key in the settings file; renaming it loses what users saved under it.
private val LOCAL_PINS = stringPreferencesKey("bonki.local_pinned_chats")
