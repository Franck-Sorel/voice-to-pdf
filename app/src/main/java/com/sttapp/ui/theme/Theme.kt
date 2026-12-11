package com.sttapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * CompositionLocal for warm/paper design tokens that Material3 doesn't model.
 */
val LocalVoiceToPdfColors = staticCompositionLocalOf { WarmLightExtras }

/** Convenience accessor mirroring `MaterialTheme.colorScheme`. */
val warmColors: VoiceToPdfColors
    @Composable
    @ReadOnlyComposable
    get() = LocalVoiceToPdfColors.current

/**
 * App-wide theme. Keeps the existing `VoiceToPdfTheme` entry point and the
 * Material3 contract, layering a warm, paper-like, tactile design system on
 * top. Fully offline; no dynamic color, no network.
 */
@Composable
fun VoiceToPdfTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) WarmDarkColorScheme else WarmLightColorScheme
    val extras = if (darkTheme) WarmDarkExtras else WarmLightExtras

    CompositionLocalProvider(LocalVoiceToPdfColors provides extras) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = warmTypography(),
            shapes = WarmShapes,
            content = content,
        )
    }
}
