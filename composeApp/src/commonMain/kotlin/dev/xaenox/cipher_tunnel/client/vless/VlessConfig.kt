package dev.xaenox.cipher_tunnel.client.vless

import io.ktor.http.parseQueryString

/**
 * Basic representation of a VLESS configuration.
 */
data class VlessConfig(
    val uuid: String,
    val host: String,
    val port: Int,
    val params: Map<String, String> = emptyMap()
)

object VlessConfigParser {
    /**
     * Parse VLESS URI format: vless://uuid@host:port?param=value
     */
    fun parse(uri: String): VlessConfig {
        val withoutScheme = uri.removePrefix("vless://")
        val parts = withoutScheme.split("@", limit = 2)
        require(parts.size == 2) { "Invalid VLESS URI" }
        val uuid = parts[0]
        val hostAndRest = parts[1]
        val hostPortParts = hostAndRest.split("?", limit = 2)
        val hostPort = hostPortParts[0]
        val query = hostPortParts.getOrNull(1)
        val host = hostPort.substringBefore(":")
        val port = hostPort.substringAfter(":", "443").toInt()
        val params = query?.let { parseQueryString(it) }?.toMap() ?: emptyMap()
        return VlessConfig(uuid, host, port, params)
    }
}
