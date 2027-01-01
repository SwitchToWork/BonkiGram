package dev.bonki.bonkigram.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import dev.bonki.bonkigram.core.common.BonkiGramDispatchers.IO
import dev.bonki.bonkigram.core.common.Dispatcher
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.model.FormattedText
import dev.bonki.bonkigram.core.domain.repository.TextTranslationRepository
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import javax.inject.Inject
import javax.inject.Singleton

/**
 * [TextTranslationRepository] on Google's translate endpoint (`translate.googleapis.com/translate_a/single`, the one
 * the browser page calls), in the app's settings ([SettingsDataStore]). A file that cannot be read and a missing key
 * read as off.
 */
@Singleton
class DataStoreGoogleTranslateRepository
    @Inject
    constructor(
        @param:SettingsDataStore private val dataStore: DataStore<Preferences>,
        @param:Dispatcher(IO) private val io: CoroutineDispatcher,
    ) : TextTranslationRepository {
        override val enabled: Flow<Boolean> =
            dataStore.data
                .catch { error -> if (error is IOException) emit(emptyPreferences()) else throw error }
                .map { it[GOOGLE_TRANSLATE] ?: false }
                .distinctUntilChanged()

        override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> =
            try {
                dataStore.edit { it[GOOGLE_TRANSLATE] = enabled }
                Outcome.Success(Unit)
            } catch (error: IOException) {
                Outcome.Failure(DomainError.Unknown(code = 0, message = "Settings not saved: ${error.message}"))
            }

        override suspend fun translate(
            text: String,
            toLanguage: String,
        ): Outcome<FormattedText> =
            withContext(io) {
                try {
                    val connection =
                        (URL(endpoint(text, toLanguage)).openConnection() as HttpURLConnection).apply {
                            connectTimeout = TIMEOUT_MILLIS
                            readTimeout = TIMEOUT_MILLIS
                            setRequestProperty("Accept", "application/json")
                        }
                    try {
                        if (connection.responseCode != HttpURLConnection.HTTP_OK) {
                            Outcome.Failure(
                                DomainError.Unknown(
                                    code = connection.responseCode,
                                    message = "Google translate answered ${connection.responseCode}",
                                ),
                            )
                        } else {
                            val body = connection.inputStream.bufferedReader().use { it.readText() }
                            translated(body)?.let { Outcome.Success(FormattedText(it, persistentListOf())) }
                                ?: Outcome.Failure(
                                    DomainError.Unknown(code = 0, message = "Google translate answer unreadable"),
                                )
                        }
                    } finally {
                        connection.disconnect()
                    }
                } catch (_: IOException) {
                    Outcome.Failure(DomainError.Network)
                }
            }

        private fun endpoint(
            text: String,
            toLanguage: String,
        ): String =
            "$ENDPOINT?client=gtx&dt=t&sl=auto" +
                "&tl=${URLEncoder.encode(toLanguage, Charsets.UTF_8.name())}" +
                "&q=${URLEncoder.encode(text, Charsets.UTF_8.name())}"

        /** The translated text of a `translate_a/single` answer: its segments' first fields, joined. */
        private fun translated(body: String): String? =
            try {
                val segments = JSONArray(body).optJSONArray(0) ?: return null
                buildString {
                    for (index in 0 until segments.length()) {
                        segments.optJSONArray(index)?.optString(0)?.let(::append)
                    }
                }.takeIf { it.isNotEmpty() }
            } catch (_: Exception) {
                null
            }

        private companion object {
            const val ENDPOINT = "https://translate.googleapis.com/translate_a/single"
            const val TIMEOUT_MILLIS = 10_000
        }
    }

// The key in the settings file; renaming it loses what users saved under it.
private val GOOGLE_TRANSLATE = booleanPreferencesKey("bonki.google_translate")
