package dev.bonki.bonkigram.core.domain.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Private DNS: the DNS-over-TLS hostname the device resolves names through while it is set (e.g. "dns.google"), on
 * this device only. Empty while it is off.
 */
interface PrivateDnsRepository {
    /** The DNS-over-TLS hostname in use, empty while off, then every change. Never fails: unreadable reads as off. */
    val host: Flow<String>

    /** Saves the hostname (empty turns it off); fails with `DomainError.Unknown` if it cannot be written. */
    suspend fun setHost(host: String): Outcome<Unit>
}

/** A [PrivateDnsRepository] that is always off: the default of code built without the setting. */
object PrivateDnsOff : PrivateDnsRepository {
    override val host: Flow<String> = flowOf("")

    override suspend fun setHost(host: String): Outcome<Unit> = Outcome.Success(Unit)
}
