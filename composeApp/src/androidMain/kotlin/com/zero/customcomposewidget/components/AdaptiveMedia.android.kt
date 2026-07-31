package com.zero.customcomposewidget.components

import android.content.Context
import android.graphics.Matrix
import android.view.TextureView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.exoplayer.ExoPlayer

@Composable
internal actual fun PlatformVideoPlayer(
    uri: String,
    isActive: Boolean,
    modifier: Modifier,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val activeState by rememberUpdatedState(isActive)
    var videoAspectRatio by remember(uri) { mutableFloatStateOf(0f) }
    val exoPlayer = remember(uri) {
        ExoPlayer.Builder(context).build().apply {
            repeatMode = Player.REPEAT_MODE_ONE
            volume = 0f
            setMediaItem(MediaItem.fromUri(uri))
            prepare()
        }
    }

    LaunchedEffect(exoPlayer, isActive) {
        if (isActive) exoPlayer.play() else exoPlayer.pause()
    }

    DisposableEffect(lifecycleOwner, exoPlayer) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> if (activeState) exoPlayer.play()
                Lifecycle.Event.ON_STOP -> exoPlayer.pause()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    DisposableEffect(exoPlayer) {
        val listener = object : Player.Listener {
            override fun onVideoSizeChanged(videoSize: VideoSize) {
                if (videoSize.width > 0 && videoSize.height > 0) {
                    videoAspectRatio =
                        videoSize.width * videoSize.pixelWidthHeightRatio / videoSize.height
                }
            }
        }
        exoPlayer.addListener(listener)
        onDispose { exoPlayer.removeListener(listener) }
    }

    DisposableEffect(exoPlayer) {
        onDispose { exoPlayer.release() }
    }

    AndroidView(
        factory = { viewContext ->
            CenterCropTextureView(viewContext).apply {
                isOpaque = false
                exoPlayer.setVideoTextureView(this)
            }
        },
        update = { it.videoAspectRatio = videoAspectRatio },
        modifier = modifier,
    )
}

/** TextureView stays inside Compose's clip and transform bounds, unlike SurfaceView. */
private class CenterCropTextureView(context: Context) : TextureView(context) {
    var videoAspectRatio: Float = 0f
        set(value) {
            field = value
            updateCenterCropTransform()
        }

    override fun onSizeChanged(width: Int, height: Int, oldWidth: Int, oldHeight: Int) {
        super.onSizeChanged(width, height, oldWidth, oldHeight)
        updateCenterCropTransform()
    }

    private fun updateCenterCropTransform() {
        if (width == 0 || height == 0 || videoAspectRatio <= 0f) return

        val viewAspectRatio = width.toFloat() / height
        val scaleX: Float
        val scaleY: Float
        if (videoAspectRatio > viewAspectRatio) {
            scaleX = videoAspectRatio / viewAspectRatio
            scaleY = 1f
        } else {
            scaleX = 1f
            scaleY = viewAspectRatio / videoAspectRatio
        }
        setTransform(
            Matrix().apply {
                setScale(scaleX, scaleY, width / 2f, height / 2f)
            },
        )
    }
}
