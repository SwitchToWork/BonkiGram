package dev.bonki.bonkigram.buildlogic

import java.io.StringReader
import java.util.Properties

/**
 * Telegram API credentials from the git-ignored `secrets.properties` in the repository root, exposed to
 * `:app` as `BuildConfig.TELEGRAM_API_ID` / `TELEGRAM_API_HASH` (`docs/ARCHITECTURE.md`, Build & modules).
 *
 * A missing file, or the placeholder CI writes when the repository has no secrets (`0` and 32 zeroes), falls back to
 * the credentials the forks ship with (entinyGram's `BuildVars.APP_ID` / `APP_HASH`), as those forks do. A malformed
 * file still fails the build. Errors name the offending key but never echo a value (CLAUDE.md rule 1).
 */
class TelegramSecrets private constructor(
    val apiId: Int,
    val apiHash: String,
) {
    companion object {
        const val FILE_NAME = "secrets.properties"
        const val API_ID = "TELEGRAM_API_ID"
        const val API_HASH = "TELEGRAM_API_HASH"

        private const val WHERE_TO_GET =
            "with the api_id and api_hash from https://my.telegram.org (see docs/OWNER_SETUP.md)"

        /** entinyGram's `BuildVars.APP_ID`, the credentials the fork ships with; 0 in a file means "none given". */
        const val FALLBACK_API_ID = 38159064

        /** entinyGram's `BuildVars.APP_HASH`, the credentials the fork ships with. */
        const val FALLBACK_API_HASH = "d0372642fc663849324f887acf9a64c5"

        private val NON_NEGATIVE_INT = Regex("[0-9]+")
        private val HEX_32 = Regex("[0-9a-fA-F]{32}")

        /** The credentials of the forks ([FALLBACK_API_ID], [FALLBACK_API_HASH]): what an unset file gets. */
        fun fallback(): TelegramSecrets = TelegramSecrets(FALLBACK_API_ID, FALLBACK_API_HASH)

        /** [contents] is the text of `secrets.properties`, or null if the file does not exist. */
        fun parse(contents: String?): TelegramSecrets {
            if (contents == null) return fallback()
            val properties = Properties().apply { load(StringReader(contents)) }
            val rawId = properties.getProperty(API_ID)?.trim()?.takeIf(String::isNotEmpty)
            val rawHash = properties.getProperty(API_HASH)?.trim()?.takeIf(String::isNotEmpty)
            val apiId = rawId?.takeIf(NON_NEGATIVE_INT::matches)?.toIntOrNull()
            val apiHash = rawHash?.takeIf(HEX_32::matches)

            check(apiId != null && apiHash != null) {
                val problems =
                    listOfNotNull(
                        problem(API_ID, rawId, apiId, "must be a non-negative integer"),
                        problem(API_HASH, rawHash, apiHash, "must be exactly 32 hexadecimal characters"),
                    )
                "$FILE_NAME is invalid: ${problems.joinToString("; ")}. " +
                    "Use the format of secrets.properties.example $WHERE_TO_GET."
            }
            // CI writes 0 when the repository has no TELEGRAM_API_ID secret: the forks' credentials go in its place.
            if (apiId == 0) return fallback()
            return TelegramSecrets(apiId, apiHash)
        }

        private fun problem(
            key: String,
            raw: String?,
            parsed: Any?,
            requirement: String,
        ): String? =
            when {
                raw == null -> "$key is missing or empty"
                parsed == null -> "$key $requirement"
                else -> null
            }
    }
}
