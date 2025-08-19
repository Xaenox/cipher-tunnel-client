package dev.xaenox.cipher_tunnel.client.vless

actual fun provideVpnController(): VpnController = object : VpnController {
    override suspend fun start(config: VlessConfig) {
        // TODO: Integrate with iOS Network Extension APIs
    }

    override suspend fun stop() {
        // TODO: Stop VPN
    }
}
