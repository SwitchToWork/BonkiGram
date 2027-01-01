package dev.bonki.bonkigram.feature.settings.ui.chats

import dev.bonki.bonkigram.core.domain.repository.ListenSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.MessageMenuSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.MiniAppSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.SwipeToReplySettingsRepository
import javax.inject.Inject

/**
 * The Chats page's Messages settings kept in repositories of their own: whether messages can be listened to ([listen],
 * `REQUIREMENTS.md` FR-X26), whether bots' Mini Apps open ([miniApps], FR-X30), where a message's actions open
 * ([menu], FR-C6) and which way it is swiped to reply ([swipeToReply], FR-X33).
 */
class MessageOptions
    @Inject
    constructor(
        val listen: ListenSettingsRepository,
        val miniApps: MiniAppSettingsRepository,
        val menu: MessageMenuSettingsRepository,
        val swipeToReply: SwipeToReplySettingsRepository,
    )
