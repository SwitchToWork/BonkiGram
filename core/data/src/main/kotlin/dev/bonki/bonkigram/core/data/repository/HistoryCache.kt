package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.data.mapper.toInteractionInfo
import dev.bonki.bonkigram.core.data.mapper.toMessage
import dev.bonki.bonkigram.core.data.mapper.toMessageContent
import dev.bonki.bonkigram.core.data.mapper.toPoll
import dev.bonki.bonkigram.core.data.mapper.toReplyMarkup
import dev.bonki.bonkigram.core.data.mapper.toSuggestedPost
import dev.bonki.bonkigram.core.domain.model.ChatHistory
import dev.bonki.bonkigram.core.domain.model.Message
import dev.bonki.bonkigram.core.domain.model.MessageContent
import dev.bonki.bonkigram.core.domain.model.MessageTopic
import dev.bonki.bonkigram.core.domain.model.Poll
import dev.bonki.bonkigram.core.domain.model.ReplyTo
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.PersistentMap
import kotlinx.collections.immutable.mutate
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.persistentMapOf
import kotlinx.collections.immutable.toPersistentList
import kotlinx.collections.immutable.toPersistentMap
import org.drinkless.tdlib.TdApi

/** Windows kept at most, unless more are observed or loading (`docs/PERFORMANCE.md` §3: an LRU of 3 chats). */
private const val MAX_WINDOWS = 3

/**
 * Messages a window holds at most (`docs/PERFORMANCE.md` §3, six pages): loading a page past it drops as many from the
 * other end, which pages load again when the list comes back there.
 */
internal const val MAX_WINDOW_MESSAGES = 300

/** Deleted messages kept per chat (entinyGram FE002), newest first. */
private const val KEPT_DELETED_PER_CHAT = 200

/** Messages remembered per chat, so one deleted while its chat is closed can still be kept. */
private const val RECENT_PER_CHAT = 50

/** Chats whose newest messages are remembered at most. */
private const val MAX_RECENT_CHATS = 200

/**
 * The state of [TdlibMessageRepository]: a [HistoryWindow] per history ([HistoryKey]: a chat, or one of its forum
 * topics or message threads), for the histories being observed or loaded, which are never evicted, and for the most
 * recently used others, up to [MAX_WINDOWS] windows in all; [clock] counts the uses. Updates of chats without a window
 * are ignored: their history is loaded when someone looks at it again. An update of a chat applies to each of its
 * windows; a new message joins only those of the topic it is in ([HistoryKey.holds]). `updatePoll` names no chat: the
 * poll it carries replaces the poll of every message that shows it, in every window, as a poll can be in several
 * messages (forwarded, in other chats).
 */
@Suppress("TooManyFunctions") // The cache's own changes, each one small.
internal data class HistoryCache(
    val windows: PersistentMap<HistoryKey, HistoryWindow> = persistentMapOf(),
    val clock: Long = 0,
    /** Keep deleted messages (entinyGram FE002): a deleted message stays, marked, instead of going. */
    val keepDeleted: Boolean = false,
    /**
     * Keep deleted messages (entinyGram FE002): the messages kept, marked deleted, by chat, whether or not the chat was
     * open when they were deleted; they show in the chat when it opens ([HistoryWindow.keeping]).
     */
    val keptDeleted: PersistentMap<Long, PersistentList<Message>> = persistentMapOf(),
    /** The newest messages seen in each chat, to keep one that is deleted while its chat is closed. */
    val recent: PersistentMap<Long, RecentMessages> = persistentMapOf(),
) {
    fun reduce(update: TdApi.Update): HistoryCache {
        // Keep deleted messages (entinyGram FE002): kept for every chat, open or not.
        val kept = if (keepDeleted) keepingDeleted(update) else this
        val keys =
            if (update is TdApi.UpdatePoll) {
                windows.keys
            } else {
                val chatId = update.historyChatId()
                if (chatId == null) emptySet() else windows.keys.filter { it.chatId == chatId }
            }
        // The windows are looked for before the update is mapped: most updates are of chats no one has open.
        val change = if (keys.isEmpty()) null else update.toHistoryChange(keepDeleted)
        if (change == null) return kept
        return keys
            .fold(kept) { cache, key ->
                val within = change.within(key)
                if (within == null) cache else cache.changing(key) { window -> window.applying(within) }
            }
    }

    /**
     * Keep deleted messages (entinyGram FE002): each new message is remembered for its chat, so one deleted while the
     * chat is closed is kept too, marked deleted, and shows when the chat opens.
     */
    private fun keepingDeleted(update: TdApi.Update): HistoryCache =
        when (update) {
            is TdApi.UpdateNewMessage -> {
                remembering(update.message)
            }

            is TdApi.UpdateMessageSendSucceeded -> {
                remembering(update.message)
            }

            is TdApi.UpdateDeleteMessages -> {
                if (update.fromCache || update.messageIds.isEmpty()) {
                    this
                } else {
                    keeping(update.chatId, update.messageIds.toSet())
                }
            }

            else -> {
                this
            }
        }

    /** Remembers [message] as one of the newest of its chat, to keep it should it be deleted. */
    private fun remembering(message: TdApi.Message): HistoryCache {
        val chatId = message.chatId
        val known = recent[chatId]?.messages.orEmpty()
        val within =
            when {
                known.any { it.id == message.id } -> {
                    return this
                }

                chatId in recent || recent.size < MAX_RECENT_CHATS -> {
                    recent
                }

                // Only when the list is full: looking for the least recently seen chat walks every chat remembered.
                else -> {
                    recent.entries.minByOrNull { it.value.lastUsed }?.let { recent.removing(it.key) } ?: recent
                }
            }
        // Kept as TDLib sent it: mapping a message is what the conversation does, not every update of every chat.
        val messages = (persistentListOf(message) + known).take(RECENT_PER_CHAT).toPersistentList()
        return copy(recent = within.putting(chatId, RecentMessages(messages, clock + 1)), clock = clock + 1)
    }

    /**
     * Keeps [ids] of [chatId], deleted now: their messages, from its windows or what was remembered of the chat, go
     * into [keptDeleted] marked deleted.
     */
    private fun keeping(
        chatId: Long,
        ids: Set<Long>,
    ): HistoryCache {
        val fromWindows =
            windows.filterKeys { it.chatId == chatId }.values.flatMap { window ->
                window.messages.filter { it.id in ids }
            }
        val fromRecent =
            recent[chatId]
                ?.messages
                .orEmpty()
                .filter { it.id in ids }
                .map { it.toMessage() }
        val found = (fromWindows + fromRecent).distinctBy { it.id }
        if (found.isEmpty()) return this
        return kept(chatId, ids, found)
    }

    /** Keeps [found] (deleted now) with what was kept of [chatId] before, marked deleted. */
    private fun kept(
        chatId: Long,
        ids: Set<Long>,
        found: List<Message>,
    ): HistoryCache {
        val marked = found.map { if (it.isDeleted) it else it.copy(isDeleted = true) }
        val kept =
            (marked + keptDeleted[chatId].orEmpty())
                .distinctBy { it.id }
                .sortedByDescending { it.id }
                .take(KEPT_DELETED_PER_CHAT)
        val left = recent[chatId]
        return copy(
            keptDeleted = keptDeleted.putting(chatId, kept.toPersistentList()),
            recent =
                if (left == null) {
                    recent
                } else {
                    val leftMessages = left.messages.filter { it.id !in ids }.toPersistentList()
                    recent.putting(chatId, left.copy(messages = leftMessages))
                },
        )
    }

    /**
     * Removes [messageIds] from every window of [chatId]: messages kept as deleted that the user deletes for good
     * ("Keep deleted messages"). Nothing is asked of TDLib, which deleted them already.
     */
    fun removingMessages(
        chatId: Long,
        messageIds: Set<Long>,
    ): HistoryCache =
        windows.keys
            .filter { it.chatId == chatId }
            .fold(this) { cache, key ->
                cache.changing(key) { window -> window.applying(HistoryChange.Remove(messageIds)) }
            }

    /** One more collector observes [key]. */
    fun observing(key: HistoryKey) = using(key) { it.copy(collectors = it.collectors + 1) }

    /** One collector of [key] stopped; the window stays, as the most recently used. */
    fun releasing(key: HistoryKey): HistoryCache =
        // Gone already if TDLib closed in between.
        if (key in windows) using(key) { it.copy(collectors = it.collectors - 1) } else this

    /** Load [loadId] of [key] starts; the window is created if missing (a history loaded before it is observed). */
    fun startingLoad(
        key: HistoryKey,
        loadId: Long,
    ) = using(key) { it.copy(loadId = loadId, changesWhileLoading = persistentListOf()) }

    /**
     * Load [loadId] of [key] ends with [page], null if it failed, for which someone still waits if [isAwaited]
     * ([HistoryWindow.finishingLoad]). Ignored if the window is not the one the load started for: TDLib closed in
     * between.
     */
    fun finishingLoad(
        key: HistoryKey,
        loadId: Long,
        page: HistoryPage?,
        isAwaited: Boolean,
    ) = changing(key) { window ->
        if (window.loadId != loadId) {
            window
        } else {
            val loaded = window.finishingLoad(page, isAwaited)
            // Keep deleted messages (entinyGram FE002): those of the chat show again in its place, deleted while it
            // was closed too.
            if (page == null || !keepDeleted) {
                loaded
            } else {
                loaded.keeping(keptDeleted[key.chatId].orEmpty().filter(key::holds))
            }
        }
    }

    /** Only the windows someone observes, or waits for ([HistoryWindow.isInUse]). */
    fun trimmed() = copy(windows = windows.filterValues { it.isInUse }.toPersistentMap())

    /**
     * Keeps [message], fetched as the message a message of [chatId] replies to, with that chat's windows, if it has
     * any and the message belongs to the chat; a replied message of another chat gets none of this chat's updates.
     */
    fun keepingReplied(
        chatId: Long,
        message: Message,
    ) = if (message.chatId == chatId) {
        windows.keys
            .filter { it.chatId == chatId }
            .fold(this) { cache, key ->
                cache.changing(key) { window -> window.copy(replied = window.replied.putting(message.id, message)) }
            }
    } else {
        this
    }

    /** Replaces the window of [key], created if missing, with [transform] of it, as the most recent use. */
    private inline fun using(
        key: HistoryKey,
        transform: (HistoryWindow) -> HistoryWindow,
    ): HistoryCache {
        val window = transform(windows[key] ?: HistoryWindow()).copy(lastUsed = clock + 1)
        return copy(windows = windows.putting(key, window), clock = clock + 1).evicting()
    }

    /** Replaces the window of [key] with [transform] of it; the same instance if there is none, or no change. */
    inline fun changing(
        key: HistoryKey,
        transform: (HistoryWindow) -> HistoryWindow,
    ): HistoryCache {
        val window = windows[key] ?: return this
        val changed = transform(window)
        return if (changed === window) this else copy(windows = windows.putting(key, changed))
    }

    /** Drops the least recently used windows that are not in use while there are more than [MAX_WINDOWS]. */
    private fun evicting(): HistoryCache {
        val excess = windows.size - MAX_WINDOWS
        if (excess <= 0) return this
        val evicted =
            windows.entries
                .filterNot { it.value.isInUse }
                .sortedBy { it.value.lastUsed }
                .take(excess)
        return copy(windows = evicted.fold(windows) { remaining, (key) -> remaining.removing(key) })
    }
}

/** The windows of chat [chatId]'s histories: the chat's own and its topics'. */
internal fun HistoryCache.windowsOf(chatId: Long): List<HistoryWindow> =
    windows.filterKeys { it.chatId == chatId }.values.toList()

/**
 * The newest messages of one chat seen ([HistoryCache.recent]), with the [lastUsed] use of the chat so the least
 * recently seen chats are forgotten first.
 */
internal data class RecentMessages(
    val messages: PersistentList<TdApi.Message>,
    val lastUsed: Long,
)

/**
 * Which history a [HistoryWindow] holds: chat [chatId]'s own (every message of it), or that of its forum topic or
 * message thread [topic].
 */
internal data class HistoryKey(
    val chatId: Long,
    val topic: MessageTopic? = null,
) {
    /**
     * Whether [message], of this chat, belongs to this history: every message to the chat's own; to a topic's, those in
     * it (in the General topic also those without a topic); to a thread's, its replies, the message that starts it
     * excluded (its head, which the conversation shows itself); to a Saved Messages or direct messages topic's, those
     * in it.
     */
    fun holds(message: Message): Boolean =
        when (topic) {
            null -> true
            is MessageTopic.Forum -> message.topic == topic || (topic.isGeneral && message.topic == null)
            is MessageTopic.Thread -> message.topic == topic && message.id > topic.threadId
            is MessageTopic.SavedMessages -> message.topic == topic
            is MessageTopic.DirectMessages -> message.topic == topic
        }
}

/**
 * The loaded history of one chat: [messages] newest first (by id, descending), consecutive, without gaps;
 * [reachedStart] once they include its first message, [reachedEnd] while they include its newest one (true for an empty
 * window: nothing newer than nothing is missing). [collectors] counts who observes the window, [lastUsed] is the
 * [HistoryCache.clock] of its last use.
 *
 * While load [loadId] runs, the changes applied to the window are also kept in [changesWhileLoading], and applied again
 * once the page is merged: TDLib's answers and its updates reach the app on different paths, so an update TDLib sent
 * after computing the answer can arrive first, when the message it concerns is not loaded yet. Each change sets a
 * state rather than modifying one, so applying again one that came before the answer is harmless.
 *
 * [replied] holds the messages that loaded ones reply to, fetched because they are older than the loaded ones, by id;
 * the chat's updates keep them current like the [messages]. They go with the window.
 *
 * A window loaded around an older message ([HistoryPage.Kind.Replacing]) does not reach the newest message until newer
 * pages do: new messages stay out of it meanwhile, as messages between could be missing. So does one that reached it
 * once TDLib says that the chat has no last message ([HistoryChange.LastMessage]). [lostEnd] is true from then on,
 * until the chat has one again: a window emptied meanwhile is that of a cleared chat, not of one whose newer messages
 * are missing.
 *
 * While a load waits for the server, an empty window can show the newest messages on the device ([previewing]). The
 * page then replaces them like any others, unless [keepsMessages]: the user reads them, so it is dropped.
 *
 * So is a page that would replace the messages of a window someone observes, when nobody waits for it any more: an open
 * conversation whose jump another one replaced shows what the user went on to. One that nobody observes takes it, for
 * the conversation to open with.
 *
 * [windowId] is the load that last replaced loaded messages, 0 before any did ([ChatHistory.windowId]); [lastLoadId]
 * the last load that ended with a page ([ChatHistory.loadId]).
 */
@Suppress("TooManyFunctions") // The window's own changes, each one small.
internal data class HistoryWindow(
    val messages: PersistentList<Message> = persistentListOf(),
    val reachedStart: Boolean = false,
    val reachedEnd: Boolean = true,
    val collectors: Int = 0,
    val lastUsed: Long = 0,
    val loadId: Long? = null,
    val changesWhileLoading: PersistentList<HistoryChange> = persistentListOf(),
    val replied: PersistentMap<Long, Message> = persistentMapOf(),
    val windowId: Long = 0,
    val lastLoadId: Long = 0,
    val lostEnd: Boolean = false,
    val keepsMessages: Boolean = false,
) {
    val history get() = ChatHistory(messages, reachedStart, reachedEnd, windowId, lastLoadId)

    /**
     * Adds [messages], kept as deleted on this device (entinyGram FE002), that the loaded ones do not hold: each goes
     * in its place by id while it falls between the oldest and newest loaded message. The window's limit still holds.
     */
    fun keeping(messages: List<Message>): HistoryWindow {
        val oldest = this.messages.lastOrNull()?.id
        val newest = this.messages.firstOrNull()?.id
        val missing =
            if (oldest == null || newest == null) {
                emptyList()
            } else {
                messages.filter { message ->
                    message.id in oldest..newest && this.messages.none { it.id == message.id }
                }
            }
        return if (missing.isEmpty()) {
            this
        } else {
            val merged = (this.messages + missing).sortedByDescending { it.id }.take(MAX_WINDOW_MESSAGES)
            copy(messages = merged.toPersistentList())
        }
    }

    /** Someone observes the window, or waits for its load, whose page it must still be there for. */
    val isInUse get() = collectors > 0 || loadId != null

    /** Applies [change], from one of the chat's updates, for this window ([HistoryChange.within]). */
    fun applying(change: HistoryChange): HistoryWindow {
        val changed = applyingNow(change)
        // Kept even if it changed nothing yet: it may concern a message of the page being loaded.
        return if (loadId == null) changed else changed.copy(changesWhileLoading = changesWhileLoading.adding(change))
    }

    /**
     * Ends the load with [page], null if it failed, which leaves the messages as they are; [isAwaited] if someone, not
     * counting a prefetch, waits for it.
     */
    fun finishingLoad(
        page: HistoryPage?,
        isAwaited: Boolean,
    ): HistoryWindow {
        val done = copy(loadId = null, changesWhileLoading = persistentListOf(), keepsMessages = false)
        if (page == null) return done
        val isLeftToReader = !isAwaited && collectors > 0 && messages.isNotEmpty()
        val isDropped = (keepsMessages || isLeftToReader) && page.kind == HistoryPage.Kind.Replacing
        val merged = (if (isDropped) done else done.merging(page)).copy(lastLoadId = loadId ?: lastLoadId)
        // Filling an empty window replaces no run of messages.
        val replacing = page.kind == HistoryPage.Kind.Replacing && !isDropped && messages.isNotEmpty()
        val replaced = if (replacing) merged.copy(windowId = loadId ?: windowId) else merged
        return changesWhileLoading.fold(replaced) { window, change -> window.applyingNow(change) }
    }

    private fun applyingNow(change: HistoryChange): HistoryWindow =
        when (change) {
            is HistoryChange.Put -> {
                putting(change.message, change.replacedId)
            }

            is HistoryChange.Edit -> {
                editing(change.messageId, change.edit)
            }

            is HistoryChange.Remove -> {
                removing(change.messageIds)
            }

            is HistoryChange.MarkDeleted -> {
                markingDeleted(change.messageIds)
            }

            is HistoryChange.Unload -> {
                unloading(change.messageIds)
            }

            is HistoryChange.ReplacePoll -> {
                replacingPoll(change.poll)
            }

            // Newer messages than the loaded ones can be missing, which newer pages bring; with none loaded, the chat
            // can no longer be said to have none.
            is HistoryChange.LastMessage -> {
                when {
                    change.exists -> copy(lostEnd = false)
                    messages.isEmpty() -> copy(reachedStart = false)
                    else -> copy(reachedEnd = false, lostEnd = lostEnd || reachedEnd)
                }
            }
        }.applyingToReplied(change)

    /**
     * [change] on the [replied] messages: edits apply, and removed or unloaded ones go (TDLib sends no more updates of
     * unloaded ones; fetching them again brings them back). New messages never concern them.
     */
    private fun applyingToReplied(change: HistoryChange): HistoryWindow {
        if (replied.isEmpty()) return this
        val changed =
            when (change) {
                is HistoryChange.Put -> {
                    replied
                }

                is HistoryChange.Edit -> {
                    replied[change.messageId]?.let { replied.putting(change.messageId, change.edit(it)) } ?: replied
                }

                is HistoryChange.Remove -> {
                    replied.removingAll(change.messageIds)
                }

                is HistoryChange.Unload -> {
                    replied.removingAll(change.messageIds)
                }

                is HistoryChange.MarkDeleted -> {
                    change.messageIds.fold(replied) { map, id ->
                        map[id]?.let { map.putting(id, it.copy(isDeleted = true)) } ?: map
                    }
                }

                is HistoryChange.ReplacePoll -> {
                    replied.replacingPoll(change.poll)
                }

                is HistoryChange.LastMessage -> {
                    replied
                }
            }
        return if (changed == replied) this else copy(replied = changed)
    }

    /**
     * Puts [message] in its place by id, replacing [replacedId], a message being sent that got its final id or failed,
     * if it is loaded. A message older than every loaded one is left out while older ones are not loaded, and one newer
     * than every loaded one while newer ones are not, as messages between could be missing: loading pages brings it.
     */
    private fun putting(
        message: Message,
        replacedId: Long?,
    ): HistoryWindow {
        val replacedIndex = replacedId?.let(messages::indexOfId) ?: -1
        val oldestId = messages.lastOrNull()?.id
        val newestId = messages.firstOrNull()?.id
        val afterStart = reachedStart || (oldestId != null && message.id >= oldestId)
        val beforeEnd = reachedEnd || (newestId != null && message.id <= newestId)
        val belongs = replacedIndex >= 0 || (afterStart && beforeEnd)
        if (!belongs) return this
        val rest = if (replacedIndex >= 0) messages.removingAt(replacedIndex) else messages
        val keptIndex = if (replacedIndex >= 0) replacedIndex else messages.indexOfId(message.id)
        val placed = if (keptIndex >= 0) message.copy(keyId = messages[keptIndex].keyId) else message
        return copy(messages = rest.upserting(placed))
    }

    private fun editing(
        messageId: Long,
        edit: (Message) -> Message,
    ): HistoryWindow {
        val index = messages.indexOfId(messageId)
        if (index < 0) return this
        val edited = edit(messages[index])
        return if (edited == messages[index]) this else copy(messages = messages.replacingAt(index, edited))
    }

    private fun replacingPoll(poll: Poll): HistoryWindow {
        val replaced = messages.replacingPoll(poll)
        return if (replaced === messages) this else copy(messages = replaced)
    }

    /** The messages [messageIds] stay, each marked deleted. */
    private fun markingDeleted(messageIds: Set<Long>): HistoryWindow {
        val marked =
            messages.mutate { list ->
                for (index in list.indices) {
                    val message = list[index]
                    if (message.id in messageIds && !message.isDeleted) list[index] = message.copy(isDeleted = true)
                }
            }
        return if (marked == messages) this else copy(messages = marked)
    }

    private fun removing(messageIds: Set<Long>): HistoryWindow {
        val left = messages.removingAll { it.id in messageIds }
        return when {
            left.size == messages.size -> this

            left.isNotEmpty() -> copy(messages = left)

            // A cleared chat is empty at once. With newer messages missing it is not: nothing is loaded of it any more.
            else -> copy(messages = left, reachedStart = reachedStart && (reachedEnd || lostEnd), reachedEnd = true)
        }
    }

    /**
     * TDLib unloaded [messageIds] from its memory (`updateDeleteMessages.from_cache`, sent for chats that are not
     * open): they still exist, but TDLib sends no updates about them until it returns them again, so they would go
     * stale here. They are dropped with every older message, which keeps the window without gaps; loading older pages
     * brings them back. Applied again after a page, this may drop messages the page brought back, which costs a load.
     */
    private fun unloading(messageIds: Set<Long>): HistoryWindow {
        // Newest first, so this is the newest unloaded message.
        val index = messages.indexOfFirst { it.id in messageIds }
        if (index < 0) return this
        return copy(messages = messages.mutate { it.subList(index, it.size).clear() }, reachedStart = false)
    }

    /**
     * Adds the [page]'s messages to the loaded ones, or puts them in their place for a [HistoryPage.Kind.Replacing]
     * page. The loaded ones are as new as the changes applied to them, so only messages before or after them are added.
     * Past [MAX_WINDOW_MESSAGES], an older page drops the newest messages and a newer page the oldest: the list is at
     * the end the page loaded at, and the other end loads again when the list comes back to it.
     */
    private fun merging(page: HistoryPage): HistoryWindow =
        when (page.kind) {
            HistoryPage.Kind.Older -> {
                val oldestId = messages.lastOrNull()?.id ?: Long.MAX_VALUE
                val older = page.messages.filter { it.id < oldestId }.sortedByDescending { it.id }
                val merged = messages.addingAll(older)
                val excess = merged.size - MAX_WINDOW_MESSAGES
                if (excess <= 0) {
                    copy(messages = merged, reachedStart = page.reachedStart)
                } else {
                    val kept = merged.mutate { it.subList(0, excess).clear() }
                    copy(messages = kept, reachedStart = page.reachedStart, reachedEnd = false)
                }
            }

            HistoryPage.Kind.Newer -> {
                val newestId = messages.firstOrNull()?.id ?: Long.MIN_VALUE
                val newer = page.messages.filter { it.id > newestId }.sortedByDescending { it.id }
                val merged = messages.mutate { it.addAll(0, newer) }
                val excess = merged.size - MAX_WINDOW_MESSAGES
                if (excess <= 0) {
                    copy(messages = merged, reachedEnd = page.reachedEnd)
                } else {
                    val kept = merged.mutate { it.subList(MAX_WINDOW_MESSAGES, it.size).clear() }
                    copy(messages = kept, reachedStart = false, reachedEnd = page.reachedEnd)
                }
            }

            HistoryPage.Kind.Replacing -> {
                val sorted = page.messages.distinctBy { it.id }.sortedByDescending { it.id }
                copy(
                    messages = sorted.toPersistentList(),
                    reachedStart = page.reachedStart,
                    reachedEnd = page.reachedEnd,
                )
            }
        }
}

/**
 * Messages of a chat, in any order: older than the loaded ones, newer than them, or ones that replace them (the newest
 * page, a page around a message); and whether the window then reaches the chat's first message ([reachedStart]) and
 * its newest one ([reachedEnd]). An older page keeps the window's [reachedEnd], a newer one its [reachedStart].
 */
internal class HistoryPage(
    val messages: List<Message>,
    val kind: Kind,
    val reachedStart: Boolean = false,
    val reachedEnd: Boolean = false,
) {
    enum class Kind {
        Older,
        Newer,
        Replacing,
    }
}

/** What an update changes in a chat's history. */
internal sealed interface HistoryChange {
    /**
     * This change for the window of [key]: a new message only for a history that holds it ([HistoryKey.holds]), or,
     * replacing a message being sent, as the removal of the one it replaces; null when it is none of the window's.
     */
    fun within(key: HistoryKey): HistoryChange? =
        when {
            this !is Put || key.holds(message) -> this
            replacedId != null -> Remove(setOf(replacedId))
            else -> null
        }

    /** [message] is new, or replaces [replacedId]. */
    class Put(
        val message: Message,
        val replacedId: Long?,
    ) : HistoryChange

    /** Message [messageId] becomes [edit] of itself. */
    class Edit(
        val messageId: Long,
        val edit: (Message) -> Message,
    ) : HistoryChange

    /** [messageIds] are gone for the user: deleted, or no longer accessible. */
    class Remove(
        val messageIds: Set<Long>,
    ) : HistoryChange

    /** [messageIds] were deleted and are kept, marked deleted (entinyGram FE002). */
    class MarkDeleted(
        val messageIds: Set<Long>,
    ) : HistoryChange

    /** TDLib unloaded [messageIds] from its memory; see [HistoryWindow]'s `unloading`. */
    class Unload(
        val messageIds: Set<Long>,
    ) : HistoryChange

    /**
     * The chat has a last message, or none ([exists], `updateChatLastMessage`). None says that newer messages can be
     * missing: TDLib does not know the one before those it deletes next, or missed more messages of a group or channel
     * than it catches up on (`updates.channelDifferenceTooLong`) and sends only the newest of them. That concerns the
     * history of each of its topics and threads too, whose messages can be among them.
     */
    class LastMessage(
        val exists: Boolean,
    ) : HistoryChange

    /** [poll] changed (`updatePoll`): the messages that show it take it, whatever chat they are in. */
    class ReplacePoll(
        val poll: Poll,
    ) : HistoryChange
}

/** The chat whose history [this] changes; null for other updates. */
private fun TdApi.Update.historyChatId(): Long? =
    when (this) {
        is TdApi.UpdateNewMessage -> message.chatId
        is TdApi.UpdateMessageSendSucceeded -> message.chatId
        is TdApi.UpdateMessageSendFailed -> message.chatId
        is TdApi.UpdateMessageContent -> chatId
        is TdApi.UpdateMessageEdited -> chatId
        is TdApi.UpdateMessageIsPinned -> chatId
        is TdApi.UpdateMessageSuggestedPostInfo -> chatId
        is TdApi.UpdateMessageInteractionInfo -> chatId
        is TdApi.UpdateMessageContentOpened -> chatId
        is TdApi.UpdateMessageMentionRead -> chatId
        is TdApi.UpdateDeleteMessages -> chatId
        is TdApi.UpdateChatLastMessage -> chatId
        else -> null
    }

/**
 * The change [this] makes to the history of its chat, or, for `updatePoll`, which names no chat, to every history
 * that shows the poll. The other `updateMessage*` updates concern what [Message] does not hold: unread reactions and
 * poll votes, fact-checks, suggested posts, ephemeral content, send acknowledgements, live location views, and
 * reactions for bots.
 */
private fun TdApi.Update.toHistoryChange(keepDeleted: Boolean = false): HistoryChange? =
    when (this) {
        is TdApi.UpdatePoll -> {
            HistoryChange.ReplacePoll(poll.toPoll())
        }

        is TdApi.UpdateNewMessage -> {
            message.toPut(replacedId = null)
        }

        // The message gets a new id in both cases (td_api.tl: old_message_id is the temporary one).
        is TdApi.UpdateMessageSendSucceeded -> {
            message.toPut(oldMessageId)
        }

        is TdApi.UpdateMessageSendFailed -> {
            message.toPut(oldMessageId)
        }

        is TdApi.UpdateMessageContent -> {
            // The sender and the channel flag only matter for service messages.
            HistoryChange.Edit(messageId) { message ->
                message.copy(content = newContent.toMessageContent(message.sender, message.isChannelPost))
            }
        }

        // The new content, if any, comes in its own updateMessageContent; the bot's buttons change with the edit.
        is TdApi.UpdateMessageEdited -> {
            val markup = replyMarkup?.toReplyMarkup()
            HistoryChange.Edit(messageId) { it.copy(editDate = editDate.toLong(), replyMarkup = markup) }
        }

        is TdApi.UpdateMessageIsPinned -> {
            HistoryChange.Edit(messageId) { it.copy(isPinned = isPinned) }
        }

        // A suggested post approved or declined, or one the user may no longer answer.
        is TdApi.UpdateMessageSuggestedPostInfo -> {
            val post = suggestedPostInfo?.toSuggestedPost()
            HistoryChange.Edit(messageId) { it.copy(suggestedPost = post) }
        }

        is TdApi.UpdateMessageInteractionInfo -> {
            val info = interactionInfo?.toInteractionInfo()
            HistoryChange.Edit(messageId) { it.copy(interactionInfo = info) }
        }

        // It also starts the self-destruct timer, which Message does not hold.
        is TdApi.UpdateMessageContentOpened -> {
            HistoryChange.Edit(messageId) { it.copy(content = it.content.opened()) }
        }

        is TdApi.UpdateMessageMentionRead -> {
            HistoryChange.Edit(messageId) { it.copy(containsUnreadMention = false) }
        }

        // Not permanent: inaccessible now (e.g. history hidden from new members, a chat left), which is just as gone.
        is TdApi.UpdateDeleteMessages -> {
            val ids = messageIds.toSet()
            when {
                fromCache -> HistoryChange.Unload(ids)

                // Keep deleted messages: the message stays in the chat, marked deleted.
                keepDeleted -> HistoryChange.MarkDeleted(ids)

                else -> HistoryChange.Remove(ids)
            }
        }

        is TdApi.UpdateChatLastMessage -> {
            HistoryChange.LastMessage(exists = lastMessage != null)
        }

        else -> {
            null
        }
    }

/** Puts this message, unless it is scheduled: scheduled messages are not part of the history (getChatHistory). */
private fun TdApi.Message.toPut(replacedId: Long?): HistoryChange =
    if (schedulingState == null) {
        HistoryChange.Put(toMessage(), replacedId)
    } else {
        HistoryChange.Remove(setOfNotNull(replacedId))
    }

/** The content once opened (TDLib's update_opened_message_content): voice notes listened, video notes viewed. */
private fun MessageContent.opened(): MessageContent =
    when (this) {
        is MessageContent.VoiceNote -> copy(isListened = true)
        is MessageContent.VideoNote -> copy(isViewed = true)
        else -> this
    }

/** [this] (newest first) with [message] in its place by id, replacing the message with the same id. */
private fun PersistentList<Message>.upserting(message: Message): PersistentList<Message> {
    val index = indexOfId(message.id)
    return if (index >= 0) replacingAt(index, message) else addingAt(-(index + 1), message)
}

/**
 * The message that loaded message [messageId] replies to, if that is in the same chat and loaded or kept in
 * [HistoryWindow.replied]; null otherwise.
 */
internal fun HistoryWindow.repliedTo(messageId: Long): Message? {
    val message = messages.getOrNull(messages.indexOfId(messageId))
    val replyTo = (message?.replyTo as? ReplyTo.Message)?.takeIf { it.chatId == message.chatId } ?: return null
    return messages.getOrNull(messages.indexOfId(replyTo.messageId)) ?: replied[replyTo.messageId]
}

/** Message [id] of the chat if it is loaded or kept in [HistoryWindow.replied]; null otherwise. */
internal fun HistoryWindow.message(id: Long): Message? = messages.getOrNull(messages.indexOfId(id)) ?: replied[id]

/** The index of message [id] in [this] (newest first), else `-(insertion point) - 1`, as `binarySearch` answers. */
internal fun List<Message>.indexOfId(id: Long) = binarySearch { id.compareTo(it.id) }

private fun PersistentMap<Long, Message>.removingAll(ids: Set<Long>): PersistentMap<Long, Message> =
    if (ids.none(::containsKey)) this else mutate { map -> ids.forEach(map::remove) }
