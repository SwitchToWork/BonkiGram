package dev.bonki.bonkigram.core.ui.dns

import android.app.Service
import android.content.Context
import android.content.Intent
import android.net.VpnService
import android.os.ParcelFileDescriptor
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException
import java.net.InetSocketAddress
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory

/**
 * Private DNS (entinyGram's Private DNS setting): a VPN that carries only DNS, resolving every query over DNS-over-TLS
 * (port 853) to the host the setting names, e.g. "dns.google". The tunnel advertises one made-up DNS server and routes
 * only its address, so no other traffic passes through it: the rest of the device's connections go as they always did.
 * The queries are read from the tunnel, sent to the host over TLS and the answers written back.
 */
@Suppress("TooManyFunctions") // One packet reader and writer, each step its own small function.
class PrivateDnsVpnService : VpnService() {
    /** The tunnel, while it runs. */
    private var tunnel: ParcelFileDescriptor? = null

    /** The thread reading queries off the tunnel. */
    private var worker: Thread? = null

    /** The host the tunnel's queries go to, over TLS. */
    private var host: String = ""

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int,
    ): Int {
        val wanted = intent?.getStringExtra(EXTRA_HOST).orEmpty().trim()
        if (wanted.isEmpty()) {
            closeTunnel()
            stopSelf()
            return Service.START_NOT_STICKY
        }
        if (wanted != host || tunnel == null) {
            closeTunnel()
            host = wanted
            openTunnel(wanted)
        }
        return Service.START_STICKY
    }

    override fun onRevoke() {
        closeTunnel()
        stopSelf()
    }

    override fun onDestroy() {
        closeTunnel()
        super.onDestroy()
    }

    /** Opens the DNS-only tunnel to [host] and starts answering the queries that come through it. */
    private fun openTunnel(host: String) {
        val descriptor =
            try {
                Builder()
                    .setSession("BonkiGram Private DNS")
                    .addAddress(LOCAL_ADDRESS, LOCAL_PREFIX)
                    .addDnsServer(DNS_ADDRESS)
                    .addRoute(DNS_ADDRESS, DNS_PREFIX)
                    .setMtu(MTU)
                    .setBlocking(true)
                    .establish()
            } catch (_: IllegalArgumentException) {
                null
            } ?: return
        tunnel = descriptor
        val input = FileInputStream(descriptor.fileDescriptor)
        val output = FileOutputStream(descriptor.fileDescriptor)
        worker =
            Thread {
                serve(input, output, host)
            }.apply {
                name = "private-dns"
                isDaemon = true
                start()
            }
    }

    private fun closeTunnel() {
        worker?.interrupt()
        worker = null
        try {
            tunnel?.close()
        } catch (_: IOException) {
            // Already gone.
        }
        tunnel = null
    }

    /** Reads packets off the tunnel until it closes, answering the DNS queries among them. */
    private fun serve(
        input: FileInputStream,
        output: FileOutputStream,
        host: String,
    ) {
        val buffer = ByteArray(MAX_PACKET)
        var running = true
        while (running && !Thread.currentThread().isInterrupted) {
            val read = readPacket(input, buffer)
            running = read > 0 && forward(buffer, read, host, output)
        }
    }

    /** One packet read off the tunnel into [buffer], or -1 where it closed or failed. */
    private fun readPacket(
        input: FileInputStream,
        buffer: ByteArray,
    ): Int =
        try {
            input.read(buffer)
        } catch (_: IOException) {
            -1
        }

    /** Answers the query [length] bytes of [buffer] into [output]; false where the tunnel can take no more. */
    private fun forward(
        buffer: ByteArray,
        length: Int,
        host: String,
        output: FileOutputStream,
    ): Boolean {
        val reply = answer(buffer, length, host) ?: return true
        return try {
            output.write(reply)
            true
        } catch (_: IOException) {
            false
        }
    }

    /** The reply packet to the query packet [length] bytes of [packet], or null where it is no DNS query or failed. */
    private fun answer(
        packet: ByteArray,
        length: Int,
        host: String,
    ): ByteArray? {
        val headerLength = (packet[0].toInt() and HEADER_LENGTH_MASK) * WORDS_PER_HEADER
        val udp = headerLength
        val queryStart = udp + UDP_HEADER
        val queryLength = unsignedShort(packet, udp + UDP_LENGTH_OFFSET) - UDP_HEADER
        val header =
            length >= IPV4_HEADER_MIN + UDP_HEADER + DNS_HEADER_MIN &&
                (packet[0].toInt() and VERSION_MASK) == IPV4_VERSION &&
                headerLength >= IPV4_HEADER_MIN &&
                packet[PROTOCOL_OFFSET].toInt() == PROTOCOL_UDP
        val query =
            unsignedShort(packet, udp + DESTINATION_PORT_OFFSET) == DNS_PORT &&
                queryLength > 0 &&
                queryStart + queryLength <= length
        val message =
            if (header && query) {
                resolveOverTls(host, packet.copyOfRange(queryStart, queryStart + queryLength))
            } else {
                null
            }
        return message?.let { reply(packet, headerLength, it) }
    }

    /** The IP and UDP headers of [packet] with the source and destination swapped, carrying [answer]. */
    private fun reply(
        packet: ByteArray,
        headerLength: Int,
        answer: ByteArray,
    ): ByteArray {
        val total = headerLength + UDP_HEADER + answer.size
        val out = ByteArray(total)
        System.arraycopy(packet, 0, out, 0, headerLength)
        // The source address becomes the destination and back.
        for (index in 0 until ADDRESS_BYTES) {
            val from = headerLength - 2 * ADDRESS_BYTES + index
            val source = out[from]
            out[from] = out[from + ADDRESS_BYTES]
            out[from + ADDRESS_BYTES] = source
        }
        out[TOTAL_LENGTH_OFFSET] = (total shr BYTE_BITS).toByte()
        out[TOTAL_LENGTH_OFFSET + 1] = total.toByte()
        out[CHECKSUM_OFFSET] = 0
        out[CHECKSUM_OFFSET + 1] = 0
        val checksum = headerChecksum(out, headerLength)
        out[CHECKSUM_OFFSET] = (checksum shr BYTE_BITS).toByte()
        out[CHECKSUM_OFFSET + 1] = checksum.toByte()
        // The UDP header: the query's ports swapped, the answer's length, no checksum (none is required over IPv4).
        val udp = headerLength
        out[udp + SOURCE_PORT_OFFSET] = packet[udp + DESTINATION_PORT_OFFSET]
        out[udp + SOURCE_PORT_OFFSET + 1] = packet[udp + DESTINATION_PORT_OFFSET + 1]
        out[udp + DESTINATION_PORT_OFFSET] = packet[udp + SOURCE_PORT_OFFSET]
        out[udp + DESTINATION_PORT_OFFSET + 1] = packet[udp + SOURCE_PORT_OFFSET + 1]
        val udpLength = UDP_HEADER + answer.size
        out[udp + UDP_LENGTH_OFFSET] = (udpLength shr BYTE_BITS).toByte()
        out[udp + UDP_LENGTH_OFFSET + 1] = udpLength.toByte()
        out[udp + UDP_CHECKSUM_OFFSET] = 0
        out[udp + UDP_CHECKSUM_OFFSET + 1] = 0
        System.arraycopy(answer, 0, out, udp + UDP_HEADER, answer.size)
        return out
    }

    /** The one's complement sum of the header [length] bytes of [packet], for its checksum field. */
    private fun headerChecksum(
        packet: ByteArray,
        length: Int,
    ): Int {
        var sum = 0
        var index = 0
        while (index + 1 < length) {
            sum += unsignedShort(packet, index)
            index += 2
        }
        while (sum shr WORD_BITS != 0) sum = (sum and WORD_MASK) + (sum shr WORD_BITS)
        return sum.inv() and WORD_MASK
    }

    /** [query] answered by [host] over DNS-over-TLS, or null where the connection or the answer failed. */
    private fun resolveOverTls(
        host: String,
        query: ByteArray,
    ): ByteArray? =
        try {
            val socket = SSLSocketFactory.getDefault().createSocket() as SSLSocket
            socket.use { ssl ->
                ssl.soTimeout = TIMEOUT_MILLIS
                ssl.connect(InetSocketAddress(host, DNS_OVER_TLS_PORT), TIMEOUT_MILLIS)
                ssl.startHandshake()
                val out = ssl.outputStream
                out.write(query.size shr BYTE_BITS)
                out.write(query.size and BYTE_MASK)
                out.write(query)
                out.flush()
                val lengthBytes = readFully(ssl, 2) ?: return null
                val length = unsignedShort(lengthBytes, 0)
                if (length <= 0) null else readFully(ssl, length)
            }
        } catch (_: IOException) {
            null
        }

    /** [count] bytes read from [ssl], or null where the stream ended first. */
    private fun readFully(
        ssl: SSLSocket,
        count: Int,
    ): ByteArray? {
        val bytes = ByteArray(count)
        var read = 0
        val input = ssl.inputStream
        while (read < count) {
            val step = input.read(bytes, read, count - read)
            if (step < 0) return null
            read += step
        }
        return bytes
    }

    private fun unsignedShort(
        bytes: ByteArray,
        offset: Int,
    ): Int = ((bytes[offset].toInt() and BYTE_MASK) shl BYTE_BITS) or (bytes[offset + 1].toInt() and BYTE_MASK)

    companion object {
        /** Asks the service to carry DNS to [host] over TLS; an empty host stops it. */
        fun start(
            context: Context,
            host: String,
        ) {
            val intent = Intent(context, PrivateDnsVpnService::class.java).putExtra(EXTRA_HOST, host)
            context.startService(intent)
        }

        /** Stops the tunnel, back to the device's own DNS. */
        fun stop(context: Context) {
            context.stopService(Intent(context, PrivateDnsVpnService::class.java))
        }

        const val EXTRA_HOST = "dev.bonki.bonkigram.core.ui.dns.EXTRA_HOST"

        /** The tunnel's own address and the made-up DNS server it advertises, in one /30. */
        private const val LOCAL_ADDRESS = "10.111.222.1"
        private const val LOCAL_PREFIX = 30
        private const val DNS_ADDRESS = "10.111.222.2"
        private const val DNS_PREFIX = 32
        private const val MTU = 1500
        private const val MAX_PACKET = 32767
        private const val IPV4_VERSION = 0x40
        private const val VERSION_MASK = 0xF0
        private const val HEADER_LENGTH_MASK = 0x0F
        private const val BYTE_MASK = 0xFF
        private const val WORD_MASK = 0xFFFF
        private const val BYTE_BITS = 8
        private const val WORD_BITS = 16
        private const val IPV4_HEADER_MIN = 20
        private const val WORDS_PER_HEADER = 4
        private const val PROTOCOL_UDP = 17
        private const val UDP_HEADER = 8
        private const val DNS_HEADER_MIN = 12
        private const val DNS_PORT = 53
        private const val DNS_OVER_TLS_PORT = 853
        private const val ADDRESS_BYTES = 4
        private const val PROTOCOL_OFFSET = 9
        private const val TOTAL_LENGTH_OFFSET = 2
        private const val CHECKSUM_OFFSET = 10
        private const val SOURCE_PORT_OFFSET = 0
        private const val DESTINATION_PORT_OFFSET = 2
        private const val UDP_CHECKSUM_OFFSET = 6
        private const val UDP_LENGTH_OFFSET = 4
        private const val TIMEOUT_MILLIS = 8_000
    }
}
