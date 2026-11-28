package com.sttapp.ui.components

import android.graphics.BitmapFactory
import android.graphics.BitmapShader
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.sttapp.R
import com.sttapp.ui.theme.WarmShape
import com.sttapp.ui.theme.warmColors

/** Decodes the bundled tileable paper-grain texture once. */
@Composable
fun rememberPaperGrain(): ImageBitmap {
    val context = LocalContext.current
    return remember {
        BitmapFactory.decodeResource(context.resources, R.drawable.paper_grain).asImageBitmap()
    }
}

/**
 * Overlays a faint paper grain so surfaces read as real material, not sterile
 * uniform white. Drawn *over* content with a low-alpha overlay blend.
 */
fun Modifier.paperGrain(
    grain: ImageBitmap,
    alpha: Float = 0.05f,
    blendMode: BlendMode = BlendMode.Overlay,
): Modifier = drawWithContent {
    drawContent()
    val shader = BitmapShader(
        grain.asAndroidBitmap(),
        android.graphics.Shader.TileMode.REPEAT,
        android.graphics.Shader.TileMode.REPEAT,
    )
    drawRect(
        brush = ShaderBrush(shader),
        size = size,
        alpha = alpha,
        blendMode = blendMode,
    )
}

/** Full-screen warm "desk + paper" background with subtle grain. */
@Composable
fun PaperBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    val colors = warmColors
    val grain = rememberPaperGrain()
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.desk)
            .paperGrain(grain, alpha = 0.035f, blendMode = BlendMode.Overlay),
        content = content,
    )
}

/**
 * A reusable rounded "paper sheet" surface. Floats above its parent with a
 * soft shadow + slight warm edge; keeps texture out of callers.
 */
@Composable
fun PaperSurface(
    modifier: Modifier = Modifier,
    shape: Shape = WarmShape.card,
    elevation: Dp = 3.dp,
    color: Color = Color.Unspecified,
    grained: Boolean = true,
    content: @Composable BoxScope.() -> Unit,
) {
    val colors = warmColors
    val resolved = if (color == Color.Unspecified) colors.paper else color
    val grain = rememberPaperGrain()
    Box(
        modifier = modifier
            .shadow(elevation = elevation, shape = shape, clip = false, ambientColor = colors.shadow, spotColor = colors.shadow)
            .clip(shape)
            .background(resolved, shape)
            .then(if (grained) Modifier.paperGrain(grain, alpha = 0.045f) else Modifier),
        content = content,
    )
}
