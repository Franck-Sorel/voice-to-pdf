package com.sttapp.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import com.sttapp.ui.theme.WarmMotion

/**
 * Returns a stable [MutableInteractionSource] for wiring press feedback into
 * `clickable` / `Button`, plus a spring-animated scale. Callers apply the
 * scale via [tactileScale] and share the source with their clickable.
 */
@Composable
fun rememberPressSource(): MutableInteractionSource = remember { MutableInteractionSource() }

@Composable
fun pressScale(
    interactionSource: MutableInteractionSource,
    pressedScale: Float = WarmMotion.PRESS_SCALE,
): Float {
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) pressedScale else 1f,
        animationSpec = WarmMotion.pressSpring,
        label = "pressScale",
    )
    return scale
}

fun Modifier.tactileScale(scale: Float): Modifier = graphicsLayer {
    scaleX = scale
    scaleY = scale
}
