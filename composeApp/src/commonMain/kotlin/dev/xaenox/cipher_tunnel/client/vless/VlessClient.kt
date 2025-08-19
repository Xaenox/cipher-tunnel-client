package dev.xaenox.cipher_tunnel.client.vless

import io.ktor.network.selector.SelectorManager
import io.ktor.network.sockets.aSocket
import io.ktor.util.network.InetSocketAddress
import io.ktor.utils.io.core.buildPacket
import io.ktor.utils.io.core.writeByte
import io.ktor.utils.io.core.writeFully
import io.ktor.utils.io.core.writeShort
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Minimal VLESS client. Performs a simple handshake with the server.
 */
class VlessClient(private val config: VlessConfig) {
    private val selector = SelectorManager(Dispatchers.Default)

    suspend fun connect() = withContext(Dispatchers.Default) {
        val address = InetSocketAddress(config.host, config.port)
        val socket = aSocket(selector).tcp().connect(address)
        val uuidBytes = config.uuid.replace("-", "").hexToBytes()
        val packet = buildPacket {
            writeByte(0x00) // version
            writeFully(uuidBytes)
            writeByte(0x01) // command TCP
            writeByte(0x00) // option
            writeShort(0)   // payload length
        }
        socket.openWriteChannel(autoFlush = true).writePacket(packet)
        socket.close()
    }

    fun close() {
        selector.close()
    }
}

private fun String.hexToBytes(): ByteArray =
    chunked(2).map { it.toInt(16).toByte() }.toByteArray()
