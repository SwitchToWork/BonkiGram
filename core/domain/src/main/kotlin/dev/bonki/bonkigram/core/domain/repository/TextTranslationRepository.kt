package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.model.FormattedText
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Translating a text with Google's translate endpoint instead of Telegram's (entinyGram FE040: translation without
 * Telegram Premium), while the setting is on. Only the text of the one message goes to Google, nothing else about it.
 */
interface TextTranslationRepository {
    /** Whether translation goes to Google, then every change. Never fails: unreadable settings read as off. */
    val enabled: Flow<Boolean>

    /** Saves it; fails with `DomainError.Unknown` if it cannot be written (a full disk). */
    suspend fun setEnabled(enabled: Boolean): Outcome<Unit>

    /**
     * [text] in [toLanguage], a code of [TranslationRepository.targetLanguageOf]. The answer has no entities: Google
     * returns plain text. Fails with `DomainError.Network` without an answer, `DomainError.Unknown` for one it cannot
     * read.
     */
    suspend fun translate(
        text: String,
        toLanguage: String,
    ): Outcome<FormattedText>
}

/**
 * A [TextTranslationRepository] that is always off: the default of code built without the setting (previews, tests).
 */
object TextTranslationOff : TextTranslationRepository {
    override val enabled: Flow<Boolean> = flowOf(false)

    override suspend fun setEnabled(enabled: Boolean): Outcome<Unit> = Outcome.Success(Unit)

    override suspend fun translate(
        text: String,
        toLanguage: String,
    ): Outcome<FormattedText> = Outcome.Failure(DomainError.Unknown(code = 0, message = "Google translation is off"))
}
