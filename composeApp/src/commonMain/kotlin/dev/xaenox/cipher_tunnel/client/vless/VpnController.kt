package dev.xaenox.cipher_tunnel.client.vless

interface VpnController {
    suspend fun start(config: VlessConfig)
    suspend fun stop()
}

expect fun provideVpnController(): VpnController
