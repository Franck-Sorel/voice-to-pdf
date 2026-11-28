package com.sttapp.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.sttapp.ui.theme.WarmMotion
import com.sttapp.ui.theme.WarmShape
import com.sttapp.ui.theme.warmColors

/**
 * Reusable elevated card. A rounded paper surface floating above its parent
 * (elevation + soft shadow + faint grain) that, when clickable, compresses
 * slightly on press and lifts otherwise — reads as a touchable physical
 * object, not a flat rectangle.
 */
@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    shape: Shape = WarmShape.card,
    elevation: Dp = 4.dp,
    color: Color = Color.Unspecified,
    contentPadding: PaddingValues = PaddingValues(18.dp),
    grained: Boolean = true,
    content: @Composable BoxScope.() -> Unit,
) {
    val colors = warmColors
    val resolved = if (color == Color.Unspecified) colors.paper else color
    val grain = rememberPaperGrain()
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale = pressScale(interactionSource)
    val animatedElevation by animateDpAsState(
        targetValue = when {
            onClick == null -> elevation
            pressed -> (elevation - 2.dp).coerceAtLeast(0.dp)
            else -> elevation
        },
        animationSpec = androidx.compose.animation.core.spring(
            dampingRatio = androidx.compose.animation.core.Spring.DampingRatioNoBouncy,
            stiffness = androidx.compose.animation.core.Spring.StiffnessMediumLow,
        ),
        label = "cardElevation",
    )

    var boxModifier = modifier.tactileScale(scale)
    if (onClick != null) {
        boxModifier = boxModifier.clickable(
            interactionSource = interactionSource,
            indication = null,
            role = Role.Button,
            onClick = onClick,
        )
    }
    boxModifier = boxModifier
        .shadow(
            elevation = animatedElevation,
            shape = shape,
            clip = false,
            ambientColor = colors.shadow,
            spotColor = colors.shadow,
        )
        .clip(shape)
        .background(resolved, shape)
        .then(if (grained) Modifier.paperGrain(grain, alpha = 0.045f) else Modifier)
        .padding(contentPadding)

    Box(modifier = boxModifier, content = content)
}
