package dev.bonki.bonkigram.feature.chat.ui.bot

import dev.bonki.bonkigram.core.domain.repository.BotInfoRepository
import dev.bonki.bonkigram.core.domain.repository.SnippetRepository
import dev.bonki.bonkigram.core.domain.usecase.CheckMiniApp
import javax.inject.Inject

/**
 * Where what "/" brings up in the composer comes from: the chat's bots and their commands ([bots]) and the account's
 * snippets (`REQUIREMENTS.md` FR-X2, [snippets]), which [ChatBotCommands] suggests together, the commands first; and
 * whether the bots' Mini Apps open (FR-X30, [miniApps], the check every entry point shares), for their menu and
 * keyboard buttons.
 */
class SlashSources
    @Inject
    constructor(
        val bots: BotInfoRepository,
        val snippets: SnippetRepository,
        val miniApps: CheckMiniApp,
    )
