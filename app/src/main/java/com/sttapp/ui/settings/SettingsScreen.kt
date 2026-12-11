package com.sttapp.ui.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sttapp.core.model.SupportedLanguage
import com.sttapp.core.model.WhisperModel
import com.sttapp.ui.components.AppCard
import com.sttapp.ui.components.SectionHeader
import com.sttapp.ui.theme.WarmDisplay
import com.sttapp.ui.theme.warmColors

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val model by viewModel.model.collectAsStateWithLifecycle()
    val language by viewModel.language.collectAsStateWithLifecycle()
    val colors = warmColors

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
                    text = "Settings",
                    style = MaterialTheme.typography.headlineSmall.copy(fontFamily = WarmDisplay, fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
        ) {
            SectionHeader(title = "Whisper model", subtitle = "Bigger models are more accurate but slower.")
            Spacer(Modifier.height(12.dp))
            AppCard(contentPadding = PaddingValues(vertical = 6.dp, horizontal = 6.dp), elevation = 3.dp) {
                Column(Modifier.fillMaxWidth()) {
                    WhisperModel.entries.forEach { candidate ->
                        RadioRow(
                            label = candidateLabel(candidate),
                            selected = candidate == model,
                            onClick = { viewModel.setModel(candidate) },
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))
            SectionHeader(title = "Transcript language", subtitle = "Pick the language spoken in your lectures.")
            Spacer(Modifier.height(12.dp))
            AppCard(contentPadding = PaddingValues(vertical = 6.dp, horizontal = 6.dp), elevation = 3.dp) {
                Column(Modifier.fillMaxWidth()) {
                    SupportedLanguage.entries.forEach { candidate ->
                        RadioRow(
                            label = candidate.displayName,
                            selected = candidate == language,
                            onClick = { viewModel.setLanguage(candidate) },
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))
            AppCard(elevation = 2.dp) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Lock,
                        contentDescription = null,
                        tint = colors.success,
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = "All processing happens on this device. No internet required.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun RadioRow(label: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp, horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(selected = selected, onClick = onClick)
        Spacer(Modifier.width(4.dp))
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
    }
}

private fun candidateLabel(model: WhisperModel): String = when (model) {
    WhisperModel.TINY -> "Tiny — fastest, ~39 MB, less accurate"
    WhisperModel.BASE -> "Base — balanced (default), ~74 MB"
    WhisperModel.SMALL -> "Small — best accuracy, ~244 MB, slow"
}
