package com.sttapp.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.sttapp.ui.theme.warmColors

/**
 * Gentle pulsing status dot — "this is alive / recording". A soft expanding
 * ring + breathing core, not a hard blink.
 */
@Composable
fun PulsingDot(
    modifier: Modifier = Modifier,
    color: Color = warmColors.recording,
    size: Dp = 12.dp,
    pulsing: Boolean = true,
) {
    val transition = rememberInfiniteTransition(label = "pulse")
    val ringScale by transition.animateFloat(
        initialValue = 1f,
        targetValue = if (pulsing) 2.4f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100),
            repeatMode = RepeatMode.Restart,
        ),
        label = "ringScale",
    )
    val ringAlpha by transition.animateFloat(
        initialValue = 0.45f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100),
            repeatMode = RepeatMode.Restart,
        ),
        label = "ringAlpha",
    )
    val coreScale by transition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(550),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "coreScale",
    )

    Box(modifier = modifier.size(size * 2.4f), contentAlignment = androidx.compose.ui.Alignment.Center) {
        if (pulsing) {
            Box(
                modifier = Modifier
                    .size(size)
                    .scale(ringScale)
                    .background(color.copy(alpha = ringAlpha), CircleShape),
            )
        }
        Box(
            modifier = Modifier
                .size(size)
                .scale(if (pulsing) coreScale else 1f)
                .background(color, CircleShape),
        )
    }
}
