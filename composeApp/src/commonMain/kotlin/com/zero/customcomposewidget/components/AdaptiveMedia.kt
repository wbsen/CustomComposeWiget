package com.zero.customcomposewidget.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import customcomposewidget.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Immutable
sealed interface StoryMedia {
    val aspectRatio: Float

    @Immutable
    data class Picture(
        val resource: DrawableResource,
        override val aspectRatio: Float,
    ) : StoryMedia

    @Immutable
    data class Video(
        val resourcePath: String,
        val poster: DrawableResource,
        override val aspectRatio: Float,
    ) : StoryMedia
}

/**
 * Renders heterogeneous image/video sources into the same card media slot.
 * Both paths use center-crop, so portrait, square, and landscape media fill the bounds without
 * distortion. Videos keep a poster underneath while their native player is preparing.
 */
@Composable
fun AdaptiveStoryMedia(
    media: StoryMedia,
    isActive: Boolean,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
) {
    Box(
        modifier = modifier.background(
            Brush.linearGradient(listOf(Color(0xFF28343D), Color(0xFF0F151A))),
        ),
    ) {
        when (media) {
            is StoryMedia.Picture -> Image(
                painter = painterResource(media.resource),
                contentDescription = contentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )

            is StoryMedia.Video -> {
                Image(
                    painter = painterResource(media.poster),
                    contentDescription = contentDescription,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
                PlatformVideoPlayer(
                    uri = Res.getUri(media.resourcePath),
                    isActive = isActive,
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }
    }
}

@Composable
internal expect fun PlatformVideoPlayer(
    uri: String,
    isActive: Boolean,
    modifier: Modifier = Modifier,
)
