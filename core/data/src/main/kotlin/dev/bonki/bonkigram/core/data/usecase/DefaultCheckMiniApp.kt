package dev.bonki.bonkigram.core.data.usecase

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.model.User
import dev.bonki.bonkigram.core.domain.repository.MiniAppSettingsRepository
import dev.bonki.bonkigram.core.domain.repository.UserRepository
import dev.bonki.bonkigram.core.domain.repository.WebViewSupportRepository
import dev.bonki.bonkigram.core.domain.usecase.CheckMiniApp
import dev.bonki.bonkigram.core.domain.usecase.MiniAppCheck
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Provider

/**
 * [CheckMiniApp] in its order: the setting, then WebView, then the bot, read from the active account (each call
 * asks for its repository, as an account switch replaces it). Nothing later is asked once one says no.
 */
class DefaultCheckMiniApp
    @Inject
    constructor(
        private val settings: MiniAppSettingsRepository,
        private val webView: WebViewSupportRepository,
        private val users: Provider<UserRepository>,
    ) : CheckMiniApp {
        override suspend fun check(botUserId: Long): MiniAppCheck =
            when {
                !settings.enabled.first() -> {
                    MiniAppCheck.MiniAppsOff
                }

                !webView.runsMiniApps() -> {
                    MiniAppCheck.NeedsWebView
                }

                else -> {
                    when (val read = users.get().getUser(botUserId)) {
                        is Outcome.Success -> read.value.miniAppCheck()
                        is Outcome.Failure -> MiniAppCheck.Failed(read.error)
                    }
                }
            }

        /** Telegram's reason where this bot is restricted for the user; otherwise its Mini App opens, with its name. */
        private fun User.miniAppCheck(): MiniAppCheck =
            if (restrictionReason.isNotEmpty()) {
                MiniAppCheck.Restricted(restrictionReason)
            } else {
                MiniAppCheck.Open(listOf(firstName, lastName).filter { it.isNotBlank() }.joinToString(" "))
            }
    }
