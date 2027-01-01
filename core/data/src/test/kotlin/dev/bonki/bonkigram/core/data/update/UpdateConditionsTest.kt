package dev.bonki.bonkigram.core.data.update

import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.domain.model.AppInfo
import dev.bonki.bonkigram.core.domain.model.NetworkStatus
import dev.bonki.bonkigram.core.domain.model.Proxy
import dev.bonki.bonkigram.core.domain.model.ProxyType
import dev.bonki.bonkigram.core.domain.model.SavedProxy
import dev.bonki.bonkigram.core.domain.repository.ProxyRepository
import dev.bonki.bonkigram.core.testing.FakeDemoRepository
import dev.bonki.bonkigram.core.testing.FakeNetworkRepository
import dev.bonki.bonkigram.core.testing.FakeProxyRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

/** Where the updater works at all, and when it may ask GitHub without being told to. */
class UpdateConditionsTest {
    private val demo = FakeDemoRepository()
    private val network = FakeNetworkRepository()
    private var proxies: ProxyRepository = FakeProxyRepository()

    private fun conditions(app: AppInfo = AppInfo("2.9.1")) = UpdateConditions(app, demo, { network }) { proxies }

    @Test
    fun `it works where nothing else updates BonkiGram, and not in the demo`() =
        runTest {
            assertTrue(conditions().isActive.first())
            assertFalse(conditions(AppInfo("2.9.1", installer = "com.android.vending")).isActive.first())
            assertFalse(conditions(AppInfo("2.9.1", installer = "dev.imranr.obtainium")).isActive.first())
            assertFalse(conditions(AppInfo("2.9.1", updateOwner = "org.example.store")).isActive.first())

            demo.enter()
            assertFalse(conditions().isActive.first())
        }

    @Test
    fun `it asks by itself only online`() =
        runTest {
            assertTrue(conditions().allowOwnCheck())

            network.networkStatus.value = NetworkStatus.Offline
            assertFalse(conditions().allowOwnCheck())
        }

    @Test
    fun `it never asks by itself behind a proxy, or without knowing of one`() =
        runTest {
            val conditions = conditions()

            proxies = FakeProxyRepository(listOf(savedProxy(isEnabled = false)))
            assertTrue(conditions.allowOwnCheck())

            proxies = FakeProxyRepository(listOf(savedProxy(isEnabled = false), savedProxy(isEnabled = true)))
            assertFalse(conditions.allowOwnCheck())

            proxies =
                object : ProxyRepository by FakeProxyRepository() {
                    override val proxies = flowOf(Outcome.Failure(DomainError.Network))
                }
            assertFalse(conditions.allowOwnCheck())
        }

    private fun savedProxy(isEnabled: Boolean) =
        SavedProxy(1, Proxy("example.org", 443, ProxyType.Mtproto("00")), isEnabled, lastUsedDate = 0, name = "")
}
