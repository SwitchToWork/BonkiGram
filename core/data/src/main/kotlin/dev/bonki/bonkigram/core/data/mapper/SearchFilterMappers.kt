package dev.bonki.bonkigram.core.data.mapper

import dev.bonki.bonkigram.core.domain.model.ChatSearchFilter
import dev.bonki.bonkigram.core.domain.model.MessageSearchFilter
import org.drinkless.tdlib.TdApi

/** TDLib's filter for [this]; none for every message. */
internal fun MessageSearchFilter.toTdApi(): TdApi.SearchMessagesFilter? =
    when (this) {
        MessageSearchFilter.All -> null
        MessageSearchFilter.PhotoAndVideo -> TdApi.SearchMessagesFilterPhotoAndVideo()
        MessageSearchFilter.Url -> TdApi.SearchMessagesFilterUrl()
    }

/** TDLib's filter for [this]; none for chats of every kind. */
internal fun ChatSearchFilter.toTdApi(): TdApi.SearchChatTypeFilter? =
    when (this) {
        ChatSearchFilter.All -> null
        ChatSearchFilter.Channels -> TdApi.SearchChatTypeFilterChannel()
        ChatSearchFilter.Bots -> TdApi.SearchChatTypeFilterBot()
    }
