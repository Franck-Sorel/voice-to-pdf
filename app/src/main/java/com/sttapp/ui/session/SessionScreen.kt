package com.sttapp.ui.session

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sttapp.ui.components.PdfExportCard
import com.sttapp.ui.components.SectionHeader
import com.sttapp.ui.components.TactileButton
import com.sttapp.ui.components.TranscriptEditor
import com.sttapp.ui.components.TranscriptPreview
import com.sttapp.ui.theme.WarmDisplay
import com.sttapp.ui.theme.WarmMotion

@Composable
fun SessionScreen(
    sessionId: Long,
    onBack: () -> Unit,
    viewModel: SessionViewModel = hiltViewModel(),
) {
    val session by viewModel.session.collectAsStateWithLifecycle()
    var draft by remember(session?.id) { mutableStateOf(session?.transcript.orEmpty()) }

    LaunchedEffect(sessionId) {
        viewModel.setSessionId(sessionId)
    }

    val exportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/pdf"),
    ) { uri ->
        if (uri != null) viewModel.exportPdf(uri)
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Spacer(Modifier.width(4.dp))
                Text(
                    text = session?.title ?: "Session",
                    style = MaterialTheme.typography.headlineSmall.copy(fontFamily = WarmDisplay, fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    modifier = Modifier.weight(1f),
                )
            }
        },
    ) { padding ->
        val current = session
        if (current == null) {
            Text(
                text = "Loading…",
                modifier = Modifier
                    .padding(padding)
                    .padding(24.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            SectionHeader(
                title = "Transcript",
                subtitle = "Edit anything that sounds off.",
                accent = MaterialTheme.colorScheme.primary,
            )

            TranscriptEditor(
                value = draft,
                onValueChange = { draft = it },
                minHeight = 240.dp,
                placeholder = "Your transcript will appear here…",
            )

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                TactileButton(
                    onClick = { viewModel.saveTranscript(draft) },
                    modifier = Modifier.weight(1f),
                ) {
                    Icon(Icons.Filled.Save, contentDescription = null, modifier = Modifier.padding(end = 8.dp))
                    Text("Save edits")
                }
            }

            AnimatedVisibility(
                visible = current.transcript != null,
                enter = fadeIn(tween(WarmMotion.MEDIUM_MS)) +
                    slideInVertically(tween(WarmMotion.MEDIUM_MS, easing = WarmMotion.emphasizedEasing)) { it / 4 } +
                    expandVertically(tween(WarmMotion.MEDIUM_MS)),
                exit = fadeOut(tween(WarmMotion.SHORT_MS)) + shrinkVertically(tween(WarmMotion.SHORT_MS)),
            ) {
                PdfExportCard(
                    onExport = { exportLauncher.launch("${current.title}.pdf") },
                    enabled = current.transcript != null,
                )
            }

            AnimatedVisibility(
                visible = current.transcript != null,
                enter = fadeIn(tween(WarmMotion.MEDIUM_MS)) + expandVertically(tween(WarmMotion.MEDIUM_MS)),
                exit = fadeOut(tween(WarmMotion.SHORT_MS)) + shrinkVertically(tween(WarmMotion.SHORT_MS)),
            ) {
                Column {
                    SectionHeader(
                        title = "Preview",
                        subtitle = "What your PDF will contain.",
                        accent = MaterialTheme.colorScheme.tertiary,
                    )
                    Spacer(Modifier.height(12.dp))
                    TranscriptPreview(text = current.transcript.orEmpty())
                }
            }

            Spacer(Modifier.height(4.dp))
            TextButton(onClick = { viewModel.deleteSession(onBack) }) {
                Icon(Icons.Filled.DeleteOutline, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                Spacer(Modifier.width(6.dp))
                Text(text = "Delete session", color = MaterialTheme.colorScheme.error)
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}
