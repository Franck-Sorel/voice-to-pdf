package com.sttapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.sttapp.ui.theme.TranscriptPreviewStyle
import com.sttapp.ui.theme.TranscriptTextStyle
import com.sttapp.ui.theme.WarmShape
import com.sttapp.ui.theme.warmColors

/**
 * Paper-like transcript surface. Off-white sheet, subtle grain, warm serif,
 * a thin warm margin rule, rounded corners, soft shadow. Editing and reading
 * share the same material so the transcript feels like real written notes.
 */
@Composable
fun TranscriptPaper(
    modifier: Modifier = Modifier,
    elevation: Dp = 3.dp,
    marginRule: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colors = warmColors
    val grain = rememberPaperGrain()
    val shape = WarmShape.paperSheet
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation, shape, clip = false, ambientColor = colors.shadow, spotColor = colors.shadow)
            .clip(shape)
            .background(colors.paper, shape)
            .then(Modifier.paperGrain(grain, alpha = 0.05f, blendMode = BlendMode.Overlay))
            .then(
                if (marginRule) {
                    Modifier.drawBehind {
                        val x = 30.dp.toPx()
                        drawLine(
                            color = colors.accent.copy(alpha = 0.22f),
                            start = Offset(x, 0f),
                            end = Offset(x, size.height),
                            strokeWidth = 1.dp.toPx(),
                        )
                    }
                } else {
                    Modifier
                },
            ),
    ) {
        Box(modifier = Modifier.fillMaxWidth().padding(start = 42.dp, end = 18.dp, top = 18.dp, bottom = 18.dp)) {
            content()
        }
    }
}

/** Editable transcript on paper. */
@Composable
fun TranscriptEditor(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    minHeight: Dp = 220.dp,
    placeholder: String = "Transcript…",
) {
    val colors = warmColors
    TranscriptPaper(modifier = modifier.heightIn(min = minHeight)) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            textStyle = TranscriptTextStyle.copy(color = colors.ink),
            cursorBrush = SolidColor(colors.accent),
            decorationBox = { inner ->
                if (value.isEmpty()) {
                    Text(
                        text = placeholder,
                        style = TranscriptTextStyle.copy(color = colors.inkSoft.copy(alpha = 0.5f)),
                    )
                }
                inner()
            },
        )
    }
}

/** Read-only transcript preview on paper. */
@Composable
fun TranscriptPreview(
    text: String,
    modifier: Modifier = Modifier,
    emptyLabel: String = "(empty)",
) {
    val colors = warmColors
    TranscriptPaper(modifier = modifier) {
        SelectionContainer {
            Text(
                text = text.ifBlank { emptyLabel },
                style = TranscriptPreviewStyle.copy(
                    color = if (text.isBlank()) colors.inkSoft.copy(alpha = 0.6f) else colors.ink,
                ),
            )
        }
    }
}
