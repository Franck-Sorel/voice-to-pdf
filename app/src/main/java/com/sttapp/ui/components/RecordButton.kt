package com.sttapp.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.sttapp.ui.theme.WarmMotion
import com.sttapp.ui.theme.warmColors

/**
 * The hero "record" control. A large, raised circular button that shares the
 * neural pathway of a physical button: shadow + depth, compresses on press,
 * and pulses with a soft expanding ring while recording. Two states share one
 * component so MVP1 flows and a future reusable voice module can reuse it.
 */
@Composable
fun RecordButton(
    recording: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 96.dp,
    enabled: Boolean = true,
) {
    val colors = warmColors
    val interactionSource = remember { MutableInteractionSource() }
    val scale = pressScale(interactionSource, pressedScale = 0.92f)

    val pulse = rememberInfiniteTransition(label = "recordPulse")
    val ringScale by pulse.animateFloat(
        initialValue = 1f,
        targetValue = 1.35f,
        animationSpec = infiniteRepeatable(tween(1200), RepeatMode.Restart),
        label = "ringScale",
    )
    val ringAlpha by pulse.animateFloat(
        initialValue = 0.35f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(tween(1200), RepeatMode.Restart),
        label = "ringAlpha",
    )

    val containerColor by animateColorAsState(
        targetValue = if (recording) colors.recording else colors.accent,
        animationSpec = WarmMotion.short(),
        label = "recordColor",
    )
    val iconColor = if (recording) Color.White else colors.onAccent

    Box(
        modifier = modifier.size(size * 1.5f),
        contentAlignment = Alignment.Center,
    ) {
        if (recording) {
            Box(
                modifier = Modifier
                    .size(size)
                    .tactileScale(ringScale)
                    .background(containerColor.copy(alpha = ringAlpha), CircleShape),
            )
        }
        Box(
            modifier = Modifier
                .size(size)
                .tactileScale(scale)
                .shadow(
                    elevation = if (recording) 10.dp else 8.dp,
                    shape = CircleShape,
                    ambientColor = colors.shadow,
                    spotColor = colors.shadow,
                )
                .background(containerColor, CircleShape)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    enabled = enabled,
                    role = Role.Button,
                    onClick = onClick,
                )
                .semantics {
                    contentDescription = if (recording) "Stop and transcribe" else "Start recording"
                },
            contentAlignment = Alignment.Center,
        ) {
            val iconScale by animateFloatAsState(
                targetValue = if (recording) 0.9f else 1f,
                animationSpec = WarmMotion.pressSpring,
                label = "iconScale",
            )
            Icon(
                imageVector = if (recording) Icons.Filled.Stop else Icons.Filled.Mic,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier
                    .size(size * 0.42f)
                    .tactileScale(iconScale),
            )
        }
    }
}
