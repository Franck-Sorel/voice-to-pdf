package com.sttapp.ui.home

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sttapp.ui.components.PulsingDot
import com.sttapp.ui.components.RecordButton
import com.sttapp.ui.components.SmoothProgress
import com.sttapp.ui.components.TactileTonalButton
import com.sttapp.ui.theme.WarmDisplay
import com.sttapp.ui.theme.WarmMotion
import com.sttapp.ui.theme.warmColors

@Composable
fun HomeScreen(
    onOpenSessions: () -> Unit,
    onOpenSettings: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val colors = warmColors
    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument(),
    ) { uri ->
        if (uri != null) viewModel.importAudio(uri)
    }
    val recordPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        if (granted) viewModel.toggleRecording()
    }
    val hasMicPermission = checkSelfPermission(Manifest.permission.RECORD_AUDIO)
    val startRecording: () -> Unit = {
        if (hasMicPermission) {
            viewModel.toggleRecording()
        } else {
            recordPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = onOpenSessions) {
                    Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Sessions")
                }
                Text(
                    text = "Voice to PDF",
                    style = MaterialTheme.typography.titleLarge.copy(fontFamily = WarmDisplay, fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                IconButton(onClick = onOpenSettings) {
                    Icon(Icons.Filled.Settings, contentDescription = "Settings")
                }
            }
        },
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp, vertical = 16.dp),
        ) {
            AnimatedContent(
                targetState = when {
                    state.isTranscribing -> HomePhase.TRANSCRIBING
                    state.isRecording -> HomePhase.RECORDING
                    else -> HomePhase.IDLE
                },
                transitionSpec = {
                    fadeIn(tween(WarmMotion.MEDIUM_MS, easing = WarmMotion.gentleEasing)) togetherWith
                        fadeOut(tween(WarmMotion.SHORT_MS))
                },
                label = "homePhase",
                modifier = Modifier.fillMaxSize(),
            ) { phase ->
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    when (phase) {
                        HomePhase.TRANSCRIBING -> {
                            Text(
                                text = "Transcribing…",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Spacer(Modifier.height(20.dp))
                            SmoothProgress(progress = state.progress, modifier = Modifier.fillMaxWidth())
                            Spacer(Modifier.height(16.dp))
                            Text(
                                text = "This can take as long as the recording itself.\nKeep the app open.",
                                style = MaterialTheme.typography.bodySmall,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }

                        HomePhase.RECORDING -> {
                            PulsingDot(color = colors.recording, size = 14.dp)
                            Spacer(Modifier.height(18.dp))
                            Text(
                                text = "Recording…",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Spacer(Modifier.height(28.dp))
                            RecordButton(recording = true, onClick = viewModel::toggleRecording)
                            Spacer(Modifier.height(18.dp))
                            Text(
                                text = "Stop & transcribe",
                                style = MaterialTheme.typography.labelLarge,
                                color = colors.accent,
                            )
                        }

                        HomePhase.IDLE -> {
                            RecordButton(recording = false, onClick = startRecording)
                            Spacer(Modifier.height(20.dp))
                            Text(
                                text = "Tap to record",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "Capture a lecture, then export a print-ready PDF",
                                style = MaterialTheme.typography.bodySmall,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Spacer(Modifier.height(28.dp))
                            TactileTonalButton(
                                onClick = {
                                    importLauncher.launch(
                                        arrayOf("audio/mpeg", "audio/wav", "audio/ogg", "audio/mp4"),
                                    )
                                },
                            ) {
                                Icon(Icons.Filled.MusicNote, contentDescription = null, modifier = Modifier.padding(end = 8.dp))
                                Text("Import audio file")
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .width(6.dp)
                        .height(6.dp)
                        .padding(0.dp)
                        .background(colors.success.copy(alpha = 0.8f), androidx.compose.foundation.shape.CircleShape),
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "100% offline · runs on your device",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

private enum class HomePhase { IDLE, RECORDING, TRANSCRIBING }

@Composable
private fun checkSelfPermission(permission: String): Boolean {
    val context = LocalContext.current
    return ContextCompat.checkSelfPermission(context, permission) ==
        PackageManager.PERMISSION_GRANTED
}
