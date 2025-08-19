package dev.xaenox.cipher_tunnel.client

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform