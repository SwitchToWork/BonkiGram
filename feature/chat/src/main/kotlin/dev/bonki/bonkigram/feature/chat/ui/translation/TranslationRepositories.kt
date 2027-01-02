package dev.bonki.bonkigram.feature.chat.ui.translation

import dev.bonki.bonkigram.core.domain.repository.AppLanguageRepository
import dev.bonki.bonkigram.core.domain.repository.AutoTranslateOff
import dev.bonki.bonkigram.core.domain.repository.AutoTranslateRepository
import dev.bonki.bonkigram.core.domain.repository.DeviceLanguageDetector
import dev.bonki.bonkigram.core.domain.repository.HiddenTranslateBarsRepository
import dev.bonki.bonkigram.core.domain.repository.TextTranslationRepository
import dev.bonki.bonkigram.core.domain.repository.TranslationRepository
import javax.inject.Inject

/**
 * What the conversation's message translation ([ChatTranslation]) works with: Telegram's translation
 * ([translations]), the device's languages and its detection of a text's language ([detector]), BonkiGram's own
 * language, which translations go into ([appLanguage]), the chats whose translate bar the user closed ([hiddenBars]),
 * and translating with Google instead of Telegram ([textTranslator], entinyGram FE040). One parameter of
 * `ChatViewModel` for them, which already takes one repository per kind of data it combines.
 */
class TranslationRepositories
    @Inject
    constructor(
        val translations: TranslationRepository,
        val detector: DeviceLanguageDetector,
        val appLanguage: AppLanguageRepository,
        val hiddenBars: HiddenTranslateBarsRepository,
        val textTranslator: TextTranslationRepository,
        // "Auto-translate chats" (entinyGram's auto translate all); off where not wired.
        val autoTranslate: AutoTranslateRepository = AutoTranslateOff,
    )
