package com.sttapp.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sttapp.ui.theme.warmColors

/**
 * Section heading with a slightly hand-drawn underline. The wave is
 * deliberately imperfect (uneven amplitude, short stop, warm gold) — a human
 * touch that signals intentionality rather than machine uniformity.
 */
@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    accent: Color = warmColors.gold,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(Modifier.height(4.dp))
        HandDrawnUnderline(color = accent)
        if (subtitle != null) {
            Spacer(Modifier.height(6.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
fun HandDrawnUnderline(
    modifier: Modifier = Modifier,
    color: Color = warmColors.gold,
    widthFraction: Float = 0.42f,
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth(widthFraction.coerceIn(0.1f, 1f))
            .height(12.dp)
            .padding(top = 1.dp),
    ) {
        val w = size.width
        val h = size.height
        val midY = h * 0.5f
        val path = Path().apply {
            moveTo(0f, midY + 1.5f)
            cubicTo(
                w * 0.12f, midY - 3.5f,
                w * 0.20f, midY + 4.0f,
                w * 0.30f, midY - 0.5f,
            )
            cubicTo(
                w * 0.42f, midY - 4.5f,
                w * 0.52f, midY + 3.0f,
                w * 0.62f, midY - 0.2f,
            )
            cubicTo(
                w * 0.74f, midY - 3.0f,
                w * 0.82f, midY + 2.5f,
                w * 0.90f, midY + 0.6f,
            )
        }
        drawPath(
            path = path,
            color = color,
            style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round),
        )
    }
}
