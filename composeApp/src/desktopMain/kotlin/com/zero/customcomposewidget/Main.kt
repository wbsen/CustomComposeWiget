package com.zero.customcomposewidget

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Widget Lab",
    ) {
        window.minimumSize = java.awt.Dimension(390, 720)
        App()
    }
}
