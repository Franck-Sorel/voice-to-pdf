package com.sttapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sttapp.ui.theme.VoiceToPdfTheme

@Preview(name = "Light", showBackground = true, backgroundColor = 0xFFFBF7EF)
@Composable
private fun WarmLightPreview() {
    VoiceToPdfTheme(darkTheme = false) { DesignSystemPreviewContent() }
}

@Preview(name = "Dark", showBackground = true, backgroundColor = 0xFF1A1612)
@Composable
private fun WarmDarkPreview() {
    VoiceToPdfTheme(darkTheme = true) { DesignSystemPreviewContent() }
}

@Composable
private fun DesignSystemPreviewContent() {
    PaperBackground {
        Column(Modifier.padding(16.dp)) {
            SectionHeader(title = "Your lecture notes", subtitle = "Warm, tactile, paper-like.")
            Spacer(Modifier.height(16.dp))
            AppCard(Modifier.fillMaxWidth()) {
                Text("A floating paper card with subtle grain.", style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.height(16.dp))
            RecordButton(recording = false, onClick = {})
            Spacer(Modifier.height(16.dp))
            TranscriptPreview(text = "The first great truth is that all learning is connected.")
            Spacer(Modifier.height(16.dp))
            PdfExportCard(onExport = {}, enabled = true)
        }
    }
}
