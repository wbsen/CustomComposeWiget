package com.zero.customcomposewidget.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Desktop keeps the generated poster visible; Android and iOS provide native video playback. */
@Composable
internal actual fun PlatformVideoPlayer(
    uri: String,
    isActive: Boolean,
    modifier: Modifier,
) = Unit
