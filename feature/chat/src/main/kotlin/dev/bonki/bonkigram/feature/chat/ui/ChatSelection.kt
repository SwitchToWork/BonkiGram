package dev.bonki.bonkigram.feature.chat.ui

import androidx.lifecycle.SavedStateHandle
import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.model.ChatHistory
import dev.bonki.bonkigram.core.domain.model.Message
import dev.bonki.bonkigram.core.domain.model.MessageProperties
import dev.bonki.bonkigram.core.domain.model.MessageSender
import dev.bonki.bonkigram.core.domain.repository.MessageActionRepository
import dev.bonki.bonkigram.core.ui.text.UiText
import dev.bonki.bonkigram.feature.chat.ui.composer.textOrCaption
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.collections.immutable.toImmutableSet
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.transformLatest
import kotlinx.coroutines.launch

/**
 * Selection mode of a conversation (`REQUIREMENTS.md` FR-C6 "select"; `docs/DESIGN_SYSTEM.md` §6 "Selection mode"),
 * for `ChatViewModel`: which messages are selected and what the selection toolbar offers for them ([state]).
 *
 * - **Selecting**: "Select" in a message's actions starts it ([select]); then a tap or a long press on a message
 *   selects it or no longer ([toggle]), an album as a whole. A finger held beside a message starts it too, or goes on
 *   with it, and slides over others ([slide]). At most [MAX_SELECTED] are selected; an album that would pass that is
 *   not, and a snackbar says so. Deselecting the last one ends it, as do the close button and back ([clear]).
 * - **Kept** in the [savedState] by message id, so selection mode survives rotation and process death. A deleted
 *   message drops out at once, and the next change keeps only the others. One the history no longer holds, as it
 *   keeps a bounded window of messages while the user scrolls on, stays selected as it was last loaded ([held]), so
 *   the toolbar's actions take every selected message; after process death, only loaded ones are.
 * - **Toolbar** ([actionsFor]): copying where every message may be saved and one has a text, forwarding, saving
 *   their files to Downloads where every one may be saved and has a file (and its photos and videos to the gallery
 *   where there are some), unpinning where every one is pinned,
 *   reporting and deleting where TDLib allows it for every one of them (`getMessageProperties`, asked for all at
 *   once, from memory; `REQUIREMENTS.md` FR-X14). While TDLib answers for a changed selection, the toolbar keeps
 *   what it offered; so it does while a finger slides, until it rests or is up: only then TDLib is asked again.
 * - **Acting** ([perform]) asks TDLib again, as the properties change with time, and runs the action on the selected
 *   messages, oldest first, only if it is still allowed for all of them; else a snackbar says it is not available.
 *
 * [current] gives the latest chat and history, from the view model's flows; null while the chat is not known. Runs in
 * [scope], the view model's, on the main thread.
 */
internal class ChatSelection(
    private val chatId: Long,
    private val repository: MessageActionRepository,
    private val savedState: SavedStateHandle,
    private val scope: CoroutineScope,
    private val current: suspend () -> ActionContext?,
    private val onEffect: (ChatEffect) -> Unit,
) {
    private val ids: Flow<LongArray> = savedState.getStateFlow(KEY_SELECTION, LongArray(0))

    private val selected: Set<Long>
        get() = savedState.get<LongArray>(KEY_SELECTION)?.toSet().orEmpty()

    /** Selects with a finger held beside a message, and the messages it slides over. */
    val slide =
        SelectionSlide(
            scope,
            current,
            selected = { selected },
            write = ::write,
        ) { onEffect(SelectionEffect.LimitReached) }

    /** The selected messages as last loaded, by id; changed on the main thread only, as everything here. */
    private val held = HashMap<Long, Message>()

    /**
     * Selection mode with the selected messages of [history] and the toolbar's actions for them; null while none of
     * them is loaded.
     */
    @OptIn(ExperimentalCoroutinesApi::class)
    fun state(history: Flow<ChatHistory>): Flow<MessageSelection?> =
        flow {
            var offered: ImmutableList<MessageAction> = persistentListOf()
            var offeredFor: List<Message> = emptyList()
            val selection =
                combine(ids, history, slide.state) { ids, history, slide -> selectedIn(history, ids.toSet()) to slide }
                    .distinctUntilChanged()
                    .transformLatest { (messages, slide) ->
                        if (messages.isEmpty()) {
                            offered = persistentListOf()
                            offeredFor = messages
                            emit(null)
                        } else {
                            val messageIds = messages.map { it.id }.toImmutableSet()
                            emit(MessageSelection(messageIds, offered, slide.isFull))
                            if (messages != offeredFor) {
                                if (slide.isActive && offeredFor.isNotEmpty()) delay(REST_MILLIS)
                                offered = actionsFor(messages, reportsFailure = false)?.first ?: persistentListOf()
                                offeredFor = messages
                                emit(MessageSelection(messageIds, offered, slide.isFull))
                            }
                        }
                    }
            emitAll(selection)
        }.distinctUntilChanged()

    /** Starts selection mode with [messageIds] (a message, or an album's every item), or adds them to it. */
    fun select(messageIds: List<Long>) {
        scope.launch {
            val history = current()?.history ?: return@launch
            val loaded = history.messages.mapTo(HashSet()) { it.id }
            add(messageIds.filter { it in loaded }, to = selectedIn(history, selected).mapTo(LinkedHashSet()) { it.id })
        }
    }

    /** Selects message [messageId] (an album's every item), or deselects it if it is; drops deleted messages. */
    fun toggle(messageId: Long) {
        scope.launch {
            val context = current() ?: return@launch
            val message = context.history.messages.findById(messageId) ?: return@launch
            val unit = context.albumOf(message).map { it.id }
            val ids = selectedIn(context.history, selected).mapTo(LinkedHashSet()) { it.id }
            if (ids.containsAll(unit)) write(ids - unit.toSet()) else add(unit, to = ids)
        }
    }

    /** Selects [unit], a message or an album's every item, on top of [to]; if that is too many, only says so. */
    private fun add(
        unit: List<Long>,
        to: Set<Long>,
    ) {
        val ids = to.plusWithinLimit(listOf(unit))
        if (ids.containsAll(unit)) write(ids) else onEffect(SelectionEffect.LimitReached)
    }

    /** Ends selection mode. */
    fun clear() {
        savedState[KEY_SELECTION] = LongArray(0)
    }

    /**
     * Copies the texts of [messages] (oldest first) and ends selection mode: one text as it is, several under their
     * senders and times ([SelectionEffect.CopyMessages]).
     */
    fun copy(
        context: ActionContext,
        messages: List<Message>,
    ) {
        val withText = messages.filter { it.textOrCaption.text.isNotEmpty() }
        val single = withText.singleOrNull()
        onEffect(
            if (single != null) {
                ChatEffect.CopyText(single.textOrCaption.text)
            } else {
                val copied = withText.map { CopiedMessage(context.senderNameOf(it), it.date, it.textOrCaption.text) }
                SelectionEffect.CopyMessages(copied.toImmutableList())
            },
        )
        clear()
    }

    /**
     * Runs [block] with the selected loaded messages, oldest first, if TDLib allows [action] for all of them now; else
     * says it is not available. Nothing outside selection mode.
     */
    fun perform(
        action: MessageAction,
        block: suspend (ActionContext, List<Message>, List<MessageProperties>) -> Unit,
    ) {
        scope.launch {
            val context = current() ?: return@launch
            val messages = selectedIn(context.history, selected)
            if (messages.isEmpty()) return@launch
            val (allowed, properties) = actionsFor(messages, reportsFailure = true) ?: return@launch
            // Fresh: the selection may have changed while TDLib answered.
            val now = current() ?: return@launch
            if (action in allowed && selectedIn(now.history, selected) == messages) {
                block(now, messages, properties)
            } else {
                onEffect(ChatEffect.ActionUnavailable)
            }
        }
    }

    private fun write(ids: Set<Long>) {
        savedState[KEY_SELECTION] = ids.toLongArray()
    }

    /**
     * The messages of [history] among [ids], and those [held] beyond the run of messages it holds, oldest first. The
     * run has no gaps, so a selected message missing within it, or past an end the run reaches, was deleted.
     */
    private fun selectedIn(
        history: ChatHistory,
        ids: Set<Long>,
    ): List<Message> {
        val loaded = history.messages.filter { it.id in ids }
        loaded.forEach { held[it.id] = it }
        val loadedIds = loaded.mapTo(HashSet()) { it.id }
        val newest = history.messages.firstOrNull()?.id
        val oldest = history.messages.lastOrNull()?.id

        fun beyond(id: Long) =
            if (newest == null || oldest == null) {
                !(history.reachedStart && history.reachedEnd)
            } else {
                (id > newest && !history.reachedEnd) || (id < oldest && !history.reachedStart)
            }
        held.keys.retainAll { it in ids && (it in loadedIds || beyond(it)) }
        return (loaded + held.filterKeys { it !in loadedIds }.values).sortedBy { it.id }
    }

    /**
     * What the toolbar offers for [messages], in its order, with TDLib's properties of each; null when TDLib could not
     * tell (a snackbar says why if [reportsFailure]; the toolbar then offers nothing).
     */
    private suspend fun actionsFor(
        messages: List<Message>,
        reportsFailure: Boolean,
    ): Pair<ImmutableList<MessageAction>, List<MessageProperties>>? {
        val answers =
            coroutineScope {
                messages
                    .map { message ->
                        async { repository.properties(chatId, message.id) }
                    }.awaitAll()
            }
        val failure = answers.firstNotNullOfOrNull { it as? Outcome.Failure }
        if (failure != null) {
            if (reportsFailure) onEffect(ChatEffect.ShowError(failure.error))
            return null
        }
        val properties = answers.map { (it as Outcome.Success<MessageProperties>).value }
        val actions =
            buildList {
                if (canCopy(messages, properties)) add(MessageAction.Copy)
                if (canForward(messages, properties)) add(MessageAction.Forward)
                if (canSave(messages, properties)) {
                    add(MessageAction.SaveToDownloads)
                    if (messages.any { it.galleryFile != null }) add(MessageAction.SaveToGallery)
                }
                if (messages.all { it.isPinned } && properties.all { it.canBePinned }) add(MessageAction.Unpin)
                if (properties.all { it.canBeReported }) add(MessageAction.Report)
                if (canDelete(messages, properties)) add(MessageAction.Delete)
            }
        return actions.toImmutableList() to properties
    }

    internal companion object {
        /** The selected message ids, which survive process death. */
        const val KEY_SELECTION = "chat.selection"

        /** A finger that has passed no message for this long rests. */
        const val REST_MILLIS = 300L
    }
}

/** The full name of [message]'s sender, or the chat's title for the chat itself; "Someone" while unknown. */
private fun ActionContext.senderNameOf(message: Message): UiText =
    when (val sender = message.sender) {
        is MessageSender.User -> {
            fullNameOf(users[sender.userId])
        }

        is MessageSender.Chat -> {
            fullNameOf(
                if (sender.chatId ==
                    chat.id
                ) {
                    ChatRef(chat.id, chat.title, chat.photo)
                } else {
                    null
                },
            )
        }
    }

/** Whether the selection may be deleted: where TDLib allows it for every message, or all are kept deleted. */
private fun canDelete(
    messages: List<Message>,
    properties: List<MessageProperties>,
): Boolean =
    messages.zip(properties).all { (message, property) ->
        property.canBeDeletedOnlyForSelf || property.canBeDeletedForAllUsers || message.isDeleted
    }

/**
 * Whether the selection may be copied: every message the chat lets be saved, or kept as deleted on this device
 * (entinyGram FE002) — a selection of both works, each message on its own terms.
 */
private fun canCopy(
    messages: List<Message>,
    properties: List<MessageProperties>,
): Boolean =
    messages.zip(properties).all { (message, property) -> property.canBeSaved || message.isDeleted } &&
        messages.any { it.textOrCaption.text.isNotEmpty() }

/**
 * Whether the selection may be forwarded: every message TDLib forwards, or kept as deleted with text, which goes to
 * the target chat as a copy.
 */
private fun canForward(
    messages: List<Message>,
    properties: List<MessageProperties>,
): Boolean =
    messages.zip(properties).all { (message, property) ->
        property.canBeForwarded || (message.isDeleted && message.textOrCaption.text.isNotBlank())
    }

/** Whether the selection's files may be saved to Downloads: every message the chat lets be saved, or kept deleted. */
private fun canSave(
    messages: List<Message>,
    properties: List<MessageProperties>,
): Boolean =
    messages.zip(properties).all { (message, property) -> property.canBeSaved || message.isDeleted } &&
        messages.all { it.downloadsFile != null }
