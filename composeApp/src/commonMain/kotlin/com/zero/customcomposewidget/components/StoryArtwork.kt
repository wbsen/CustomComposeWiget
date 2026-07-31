package com.zero.customcomposewidget.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke

/** A dependency-free hero illustration so the component renders identically on every target. */
@Composable
fun StoryArtwork(
    modifier: Modifier = Modifier,
    motionProgress: Float = 0f,
) {
    Canvas(modifier) {
        drawRect(
            Brush.linearGradient(
                colors = listOf(Color(0xFF7B735F), Color(0xFF302A29), Color(0xFF0B1521)),
                start = Offset.Zero,
                end = Offset(size.width, size.height),
            ),
        )

        val moonRadius = size.minDimension * 0.34f
        drawCircle(
            brush = Brush.radialGradient(
                listOf(Color(0xFFF6E4B8), Color(0x66F4DFA8), Color.Transparent),
                center = Offset(size.width * 0.26f, size.height * 0.2f),
                radius = moonRadius,
            ),
            radius = moonRadius,
            center = Offset(size.width * 0.26f, size.height * 0.2f),
        )

        val branch = Path().apply {
            moveTo(-size.width * 0.08f, size.height * 0.13f)
            cubicTo(size.width * 0.2f, size.height * 0.08f, size.width * 0.33f, size.height * 0.27f, size.width * 0.55f, size.height * 0.22f)
            cubicTo(size.width * 0.7f, size.height * 0.18f, size.width * 0.74f, size.height * 0.06f, size.width * 1.05f, size.height * 0.03f)
        }
        drawPath(branch, Color(0xFF211A19), style = Stroke(size.width * 0.055f, cap = StrokeCap.Round))

        repeat(7) { index ->
            val baseX = size.width * (0.08f + index * 0.145f)
            drawLine(
                color = Color(0xFF171314),
                start = Offset(baseX, size.height * 0.17f),
                end = Offset(baseX + size.width * (if (index % 2 == 0) 0.06f else -0.05f), size.height * 0.04f),
                strokeWidth = size.width * 0.018f,
                cap = StrokeCap.Round,
            )
        }

        val bladeY = size.height * (0.55f - motionProgress * 0.05f)
        val blade = Path().apply {
            moveTo(size.width * 0.12f, bladeY + size.height * 0.08f)
            lineTo(size.width * 0.92f, bladeY - size.height * 0.08f)
            lineTo(size.width * 0.98f, bladeY)
            lineTo(size.width * 0.18f, bladeY + size.height * 0.14f)
            close()
        }
        drawPath(blade, Color(0xFFBDF7FF))
        drawPath(blade, Color(0xFF42D7FA), style = Stroke(size.width * 0.018f))
        drawLine(
            brush = Brush.linearGradient(listOf(Color.Transparent, Color.White, Color.Transparent)),
            start = Offset(size.width * 0.16f, bladeY + size.height * 0.08f),
            end = Offset(size.width * 0.94f, bladeY - size.height * 0.04f),
            strokeWidth = size.width * 0.03f,
            cap = StrokeCap.Round,
        )

        drawOval(
            brush = Brush.radialGradient(listOf(Color(0xFF55D7FA), Color(0x0023A6CF))),
            topLeft = Offset(size.width * 0.15f, size.height * 0.62f),
            size = Size(size.width * 0.55f, size.height * 0.22f),
        )

        // A small warrior silhouette anchors the scene and creates parallax during expansion.
        val warriorX = size.width * (0.61f + 0.025f * motionProgress)
        val warriorY = size.height * 0.52f
        drawCircle(Color(0xFF111821), size.width * 0.035f, Offset(warriorX, warriorY))
        drawLine(Color(0xFF111821), Offset(warriorX, warriorY), Offset(warriorX - size.width * 0.03f, warriorY + size.height * 0.16f), size.width * 0.05f, StrokeCap.Round)
        drawLine(Color(0xFF111821), Offset(warriorX - size.width * 0.02f, warriorY + size.height * 0.08f), Offset(warriorX - size.width * 0.13f, warriorY + size.height * 0.16f), size.width * 0.025f, StrokeCap.Round)

        drawRect(
            brush = Brush.verticalGradient(
                0f to Color.Transparent,
                0.5f to Color(0xA8008EB7),
                1f to Color(0xFF078CB3),
                startY = size.height * 0.55f,
                endY = size.height,
            ),
        )
    }
}
