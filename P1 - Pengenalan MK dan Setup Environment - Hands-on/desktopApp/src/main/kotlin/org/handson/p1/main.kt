package org.handson.p1

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "P1 - Pengenalan MK dan Setup Environment - Hands-on",
    ) {
        App()
    }
}