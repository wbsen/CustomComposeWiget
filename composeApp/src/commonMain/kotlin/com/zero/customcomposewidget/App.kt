package com.zero.customcomposewidget

import androidx.compose.runtime.Composable
import com.zero.customcomposewidget.demo.AppStoreTransitionDemo
import com.zero.customcomposewidget.theme.WidgetLabTheme

@Composable
fun App() {
    WidgetLabTheme {
        AppStoreTransitionDemo()
    }
}
