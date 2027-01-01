package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.common.result.map
import dev.bonki.bonkigram.core.data.di.AccountScoped
import dev.bonki.bonkigram.core.data.mapper.toActiveSession
import dev.bonki.bonkigram.core.data.mapper.toActiveSessions
import dev.bonki.bonkigram.core.domain.model.ActiveSession
import dev.bonki.bonkigram.core.domain.model.ActiveSessions
import dev.bonki.bonkigram.core.domain.repository.SessionRepository
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import org.drinkless.tdlib.TdApi
import javax.inject.Inject

/**
 * [SessionRepository] on TDLib's `getActiveSessions`, `terminateSession`, `terminateAllOtherSessions`,
 * `setInactiveSessionTtl`, `confirmSession`
 * and `confirmQrCodeAuthentication`, each a request to Telegram. TDLib sorts the sessions
 * (td/telegram/AccountManager.cpp), and keeps terminations it has not sent yet in its database, sending them once it
 * can.
 */
@AccountScoped
class TdlibSessionRepository
    @Inject
    constructor(
        private val client: TdlibClient,
    ) : SessionRepository {
        override suspend fun activeSessions(): Outcome<ActiveSessions> =
            client.request(TdApi.GetActiveSessions()).map { it.toActiveSessions() }

        override suspend fun terminate(sessionId: Long): Outcome<Unit> =
            client.request(TdApi.TerminateSession(sessionId)).map {}

        override suspend fun terminateAllOthers(): Outcome<Unit> =
            client.request(TdApi.TerminateAllOtherSessions()).map {}

        override suspend fun setInactiveSessionTtl(days: Int): Outcome<Unit> =
            client.request(TdApi.SetInactiveSessionTtl(days)).map {}

        override suspend fun confirm(sessionId: Long): Outcome<Unit> =
            client.request(TdApi.ConfirmSession(sessionId)).map {}

        override suspend fun confirmQrCodeLogin(link: String): Outcome<ActiveSession> =
            client.request(TdApi.ConfirmQrCodeAuthentication(link)).map { it.toActiveSession() }
    }
