package com.sttapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.sttapp.ui.theme.WarmShape

/**
 * Floating "export" card that sits above the transcript. A raised paper
 * object (not a flat button) inviting the final action. Structured so a
 * future structured/uncertainty PDF mode can add controls in [trailing]
 * without touching callers.
 */
@Composable
fun PdfExportCard(
    onExport: () -> Unit,
    enabled: Boolean,
    modifier: Modifier = Modifier,
    title: String = "Export print-ready PDF",
    subtitle: String = "A4 · 11 pt · 1.5 spacing · title & date header",
    icon: ImageVector = Icons.Filled.PictureAsPdf,
    trailing: (@Composable () -> Unit)? = null,
) {
    AppCard(
        modifier = modifier.fillMaxWidth(),
        elevation = 6.dp,
        contentPadding = androidx.compose.foundation.layout.PaddingValues(18.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(30.dp),
            )
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            trailing?.invoke()
        }
        Spacer(Modifier.height(14.dp))
        Button(
            onClick = onExport,
            enabled = enabled,
            modifier = Modifier.fillMaxWidth(),
            shape = WarmShape.button,
            colors = ButtonDefaults.buttonColors(),
        ) {
            Icon(imageVector = Icons.Filled.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(text = "Export PDF", style = MaterialTheme.typography.labelLarge)
        }
    }
}

/** Small leading icon used by structured-preview slots. */
@Composable
fun StructuredPreviewBadge(modifier: Modifier = Modifier) {
    Icon(
        imageVector = Icons.AutoMirrored.Filled.Article,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.tertiary,
        modifier = modifier.size(20.dp),
    )
}
