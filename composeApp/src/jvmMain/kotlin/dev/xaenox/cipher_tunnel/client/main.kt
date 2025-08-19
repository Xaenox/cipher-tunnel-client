package dev.xaenox.cipher_tunnel.client

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Cipher Tunnel Client",
    ) {
        App()
    }
}