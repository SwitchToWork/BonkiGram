package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.common.result.map
import dev.bonki.bonkigram.core.data.di.AccountScoped
import dev.bonki.bonkigram.core.data.mapper.toChatStatistics
import dev.bonki.bonkigram.core.data.mapper.toStatisticGraph
import dev.bonki.bonkigram.core.domain.model.ChatStatistics
import dev.bonki.bonkigram.core.domain.model.StatisticGraph
import dev.bonki.bonkigram.core.domain.repository.ChatStatisticsRepository
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import org.drinkless.tdlib.TdApi
import javax.inject.Inject

/**
 * [ChatStatisticsRepository] on TDLib's `getChatStatistics`, `getPollVoteStatistics` (a poll's votes over time) and
 * `getStatisticalGraph` (the graphs it gives only as a token). Telegram's colors for light and dark (`is_dark`) are not
 * used: the theme colors the charts.
 */
@AccountScoped
class TdlibChatStatisticsRepository
    @Inject
    constructor(
        private val client: TdlibClient,
    ) : ChatStatisticsRepository {
        override suspend fun statistics(chatId: Long): Outcome<ChatStatistics> =
            client.request(TdApi.GetChatStatistics(chatId, false)).map { it.toChatStatistics() }

        override suspend fun graph(
            chatId: Long,
            token: String,
        ): Outcome<StatisticGraph> =
            client.request(TdApi.GetStatisticalGraph(chatId, token, 0)).map {
                it.toStatisticGraph()
                    ?: StatisticGraph.Failed("")
            }

        override suspend fun pollVotes(
            chatId: Long,
            messageId: Long,
        ): Outcome<StatisticGraph> =
            client.request(TdApi.GetPollVoteStatistics(chatId, messageId, false)).map {
                it.voteGraph.toStatisticGraph() ?: StatisticGraph.Failed("")
            }
    }
