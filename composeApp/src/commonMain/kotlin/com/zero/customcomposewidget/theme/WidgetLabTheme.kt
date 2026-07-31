package com.zero.customcomposewidget.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = Color(0xFF078FB5),
    onPrimary = Color.White,
    surface = Color(0xFFF7F7F8),
    onSurface = Color(0xFF111113),
    surfaceVariant = Color(0xFFECECEF),
    onSurfaceVariant = Color(0xFF66666B),
)

@Immutable
data class WidgetSpacing(
    val tiny: androidx.compose.ui.unit.Dp = 4.dp,
    val small: androidx.compose.ui.unit.Dp = 8.dp,
    val medium: androidx.compose.ui.unit.Dp = 16.dp,
    val large: androidx.compose.ui.unit.Dp = 24.dp,
    val extraLarge: androidx.compose.ui.unit.Dp = 32.dp,
)

@Immutable
data class WidgetMotion(
    val containerTransformMillis: Int = 460,
    val contentFadeMillis: Int = 180,
)

val LocalWidgetSpacing = staticCompositionLocalOf { WidgetSpacing() }
val LocalWidgetMotion = staticCompositionLocalOf { WidgetMotion() }

@Composable
fun WidgetLabTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = MaterialTheme.typography,
        shapes = MaterialTheme.shapes,
        content = content,
    )
}
