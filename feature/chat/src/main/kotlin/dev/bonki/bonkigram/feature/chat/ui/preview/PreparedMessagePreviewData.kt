package dev.bonki.bonkigram.feature.chat.ui.preview

import dev.bonki.bonkigram.core.domain.model.InlineResult
import dev.bonki.bonkigram.core.domain.model.Minithumbnail
import dev.bonki.bonkigram.core.ui.text.UiText
import dev.bonki.bonkigram.core.ui.text.durationUiText
import dev.bonki.bonkigram.feature.chat.R
import dev.bonki.bonkigram.feature.chat.ui.bots.PreparedMessageSheet
import dev.bonki.bonkigram.feature.chat.ui.content.ContentPreviewData
import dev.bonki.bonkigram.feature.chat.ui.inline.InlineResultEntry
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList

/**
 * The sheet of a message Pizza Bot prepared for its Mini App, for previews and screenshot tests: an article with a chat
 * picked, a photo and a video, the message being read, and no chat to send it to.
 */
internal object PreparedMessagePreviewData {
    private const val QUERY_ID = 1L
    private const val WAIT_SECONDS = 24L
    private val botName = UiText.Plain("Pizza Bot")

    /** The forward sheet's chats but the secret chat, which never gets a bot's message. */
    private val targets = ForwardPreviewData.targets.filterNot { it.isSecret }.toImmutableList()

    private fun sheet(result: InlineResult) =
        PreparedMessageSheet(botName = botName, message = InlineResultEntry(QUERY_ID, result), targets = targets)

    /** An order, as a row, with the second chat picked: "Send" shows. */
    val article =
        sheet(
            InlineResult.Article(
                id = "order",
                url = "https://pizza.example/orders/42",
                title = "Order #42",
                description = "2 × Margherita, ready at 19:30",
                thumbnail = null,
            ),
        ).copy(selectedId = targets[1].chatId)

    /** A photo, its blurred [minithumbnail] standing in for the picture. */
    fun photo(minithumbnail: Minithumbnail?) =
        sheet(InlineResult.Photo("photo", ContentPreviewData.photo(minithumbnail).photo, "Margherita", ""))

    /** A video, its blurred [minithumbnail] standing in for the picture. */
    fun video(minithumbnail: Minithumbnail?) =
        sheet(InlineResult.Video("video", ContentPreviewData.video(minithumbnail).video, "How it is made", ""))

    /** The message is being read. */
    val loading = PreparedMessageSheet(botName = botName, isLoading = true)

    /** Send was refused: the group picked is in slow mode and the user still has to wait. */
    val refused =
        targets[2].let { group ->
            article.copy(
                selectedId = group.chatId,
                refusal = UiText.resource(R.string.forward_slow_mode_wait, group.title, durationUiText(WAIT_SECONDS)),
            )
        }

    /** The user can write in none of the kinds of chats the bot allows. */
    val empty = article.copy(targets = persistentListOf(), selectedId = null)
}
