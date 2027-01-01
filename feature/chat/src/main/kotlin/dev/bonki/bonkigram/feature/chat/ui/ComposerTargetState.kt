package dev.bonki.bonkigram.feature.chat.ui

import dev.bonki.bonkigram.core.domain.model.Message
import dev.bonki.bonkigram.feature.chat.ui.composer.ComposerLinkStrip
import dev.bonki.bonkigram.feature.chat.ui.composer.ComposerMode
import dev.bonki.bonkigram.feature.chat.ui.thread.composer

/**
 * The composer's mode with the messages fetched for its bar, of this chat by id and of another chat, and the preview
 * of its text's first link ([linkStrip]).
 */
internal class ComposerTargetState(
    val mode: ComposerMode,
    val targets: Map<Long, Message?>,
    val elsewhere: Message?,
    val linkStrip: ComposerLinkStrip? = null,
)
