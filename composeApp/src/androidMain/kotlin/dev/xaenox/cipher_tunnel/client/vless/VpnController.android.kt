package dev.xaenox.cipher_tunnel.client.vless

actual fun provideVpnController(): VpnController = object : VpnController {
    override suspend fun start(config: VlessConfig) {
        // TODO: Integrate with Android VpnService
    }

    override suspend fun stop() {
        // TODO: Stop VPN
    }
}
