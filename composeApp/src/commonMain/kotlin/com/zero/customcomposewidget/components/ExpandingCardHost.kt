package com.zero.customcomposewidget.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.layout
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import com.zero.customcomposewidget.theme.LocalWidgetMotion
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * Reusable App-Store-like container transform.
 *
 * The collapsed content is measured in this host, then the expanded content is laid out from
 * those exact bounds to the full host bounds. Both open and close use the same progress value,
 * so the return transition always lands on the original card.
 */
@Composable
fun ExpandingCardHost(
    modifier: Modifier = Modifier,
    collapsedContent: @Composable (
        open: (key: String) -> Unit,
        boundsModifier: (key: String) -> Modifier,
        expandedKey: String?,
    ) -> Unit,
    expandedContent: @Composable BoxScope.(key: String, progress: Float, close: () -> Unit) -> Unit,
) {
    var hostSize by remember { mutableStateOf(IntSize.Zero) }
    val cardBoundsByKey = remember { mutableStateMapOf<String, Rect>() }
    var activeCardBounds by remember { mutableStateOf(Rect.Zero) }
    var selectedKey by remember { mutableStateOf<String?>(null) }
    var overlayVisible by remember { mutableStateOf(false) }
    val progress = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    val motion = LocalWidgetMotion.current
    val easing = remember { CubicBezierEasing(0.2f, 0f, 0f, 1f) }

    fun open(key: String) {
        val bounds = cardBoundsByKey[key] ?: return
        if (bounds == Rect.Zero || hostSize == IntSize.Zero || overlayVisible) return
        selectedKey = key
        activeCardBounds = bounds
        overlayVisible = true
        scope.launch {
            progress.snapTo(0f)
            progress.animateTo(
                targetValue = 1f,
                animationSpec = tween(motion.containerTransformMillis, easing = easing),
            )
        }
    }

    fun close() {
        if (!overlayVisible) return
        scope.launch {
            progress.animateTo(
                targetValue = 0f,
                animationSpec = tween(motion.containerTransformMillis, easing = easing),
            )
            overlayVisible = false
            selectedKey = null
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .onGloballyPositioned { hostSize = it.size },
    ) {
        val backgroundProgress = progress.value
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    val scale = 1f - 0.035f * backgroundProgress
                    scaleX = scale
                    scaleY = scale
                    alpha = 1f - 0.18f * backgroundProgress
                },
        ) {
            collapsedContent(
                ::open,
                { key ->
                    Modifier
                        .onGloballyPositioned { cardBoundsByKey[key] = it.boundsInRoot() }
                        .drawWithContent {
                            if (selectedKey != key || !overlayVisible || progress.value < 0.02f) {
                                drawContent()
                            }
                        }
                },
                selectedKey,
            )
        }

        val activeKey = selectedKey
        if (overlayVisible && hostSize != IntSize.Zero && activeKey != null) {
            val animatedProgress = progress.value
            val width = lerp(activeCardBounds.width, hostSize.width.toFloat(), animatedProgress)
                .roundToInt().coerceAtLeast(1)
            val height = lerp(activeCardBounds.height, hostSize.height.toFloat(), animatedProgress)
                .roundToInt().coerceAtLeast(1)
            val x = lerp(activeCardBounds.left, 0f, animatedProgress).roundToInt()
            val y = lerp(activeCardBounds.top, 0f, animatedProgress).roundToInt()

            Box(
                modifier = Modifier
                    .layout { measurable, _ ->
                        val placeable = measurable.measure(Constraints.fixed(width, height))
                        layout(width, height) { placeable.place(0, 0) }
                    }
                    .graphicsLayer {
                        translationX = x.toFloat()
                        translationY = y.toFloat()
                        shadowElevation = 22f * animatedProgress
                    },
            ) {
                expandedContent(activeKey, animatedProgress, ::close)
            }
        }
    }
}

private fun lerp(start: Float, end: Float, fraction: Float): Float =
    start + (end - start) * fraction
