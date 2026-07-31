package com.zero.customcomposewidget.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.interop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import platform.AVFoundation.AVLayerVideoGravityResizeAspectFill
import platform.AVFoundation.AVPlayer
import platform.AVFoundation.AVPlayerLayer
import platform.AVFoundation.pause
import platform.AVFoundation.play
import platform.AVFoundation.setMuted
import platform.Foundation.NSURL
import platform.UIKit.UIView

@OptIn(ExperimentalForeignApi::class)
@Composable
internal actual fun PlatformVideoPlayer(
    uri: String,
    isActive: Boolean,
    modifier: Modifier,
) {
    val player = remember(uri) {
        AVPlayer(uRL = requireNotNull(NSURL.URLWithString(uri))).apply {
            setMuted(true)
        }
    }
    val playerLayer = remember(player) {
        AVPlayerLayer().apply {
            this.player = player
            videoGravity = AVLayerVideoGravityResizeAspectFill
        }
    }

    LaunchedEffect(player, isActive) {
        if (isActive) player.play() else player.pause()
    }

    DisposableEffect(player) {
        onDispose {
            player.pause()
            playerLayer.removeFromSuperlayer()
        }
    }

    UIKitView(
        factory = {
            UIView().apply { layer.addSublayer(playerLayer) }
        },
        update = { view -> playerLayer.frame = view.bounds },
        modifier = modifier,
    )
}
