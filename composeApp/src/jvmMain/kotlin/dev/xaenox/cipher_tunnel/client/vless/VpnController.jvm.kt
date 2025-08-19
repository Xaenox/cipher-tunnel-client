package dev.xaenox.cipher_tunnel.client.vless

actual fun provideVpnController(): VpnController = object : VpnController {
    private var client: VlessClient? = null

    override suspend fun start(config: VlessConfig) {
        client = VlessClient(config).also { it.connect() }
    }

    override suspend fun stop() {
        client?.close()
        client = null
    }
}
