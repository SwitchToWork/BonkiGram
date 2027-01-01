package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.domain.repository.WebViewSupportRepository

/** [WebViewSupportRepository] answering [runsMiniApps], a WebView that runs them at first; counts the checks. */
class FakeWebViewSupportRepository(
    var runsMiniApps: Boolean = true,
) : WebViewSupportRepository {
    var checks = 0
        private set

    override suspend fun runsMiniApps(): Boolean {
        checks++
        return runsMiniApps
    }
}
