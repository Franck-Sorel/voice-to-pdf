package com.sttapp.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Warm, paper-like palette.
 *
 * Design intent (see docs/DESIGN.md): nothing is pure white or pure black;
 * a warm off-white "paper" base and warm near-black "ink" feel like a real
 * notebook, and a single terracotta accent (warm tones advance, cool recede)
 * breaks the monotony. Light + dark schemes keep contrast >= 4.5:1 for text.
 */
internal object WarmColor {
    val PaperWhite = Color(0xFFFFFDF8)
    val Paper = Color(0xFFFBF7EF)
    val PaperDim = Color(0xFFF0E9DC)
    val PaperShadow = Color(0xFFE4DCCB)
    val Ink = Color(0xFF211B15)
    val InkSoft = Color(0xFF52443A)
    val InkFaint = Color(0xFF8A7B6B)

    val Terracotta = Color(0xFFB1532B)
    val TerracottaDark = Color(0xFF7C3516)
    val TerracottaLight = Color(0xFFFFB693)
    val TerracottaContainer = Color(0xFFFFDBCB)
    val OnTerracottaContainer = Color(0xFF3B0F00)
    val Amber = Color(0xFFD9A441)
    val Sage = Color(0xFF5C6B4F)
    val SageLight = Color(0xFFBCCBAF)
    val SageContainer = Color(0xFFDCE6D0)
    val Clay = Color(0xFF8A5A3C)
    val ClayLight = Color(0xFFFFB787)
    val ClayContainer = Color(0xFFFFDCC6)
    val Recording = Color(0xFFC4382E)
    val Success = Color(0xFF4C7A3E)

    val Night = Color(0xFF1A1612)
    val NightSurface = Color(0xFF231E18)
    val NightSurfaceHigh = Color(0xFF2E2820)
    val NightSurfaceHighest = Color(0xFF3A332A)
    val NightSurfaceLow = Color(0xFF1E1A15)
    val NightOutline = Color(0xFF9C8D7D)
    val NightOutlineVariant = Color(0xFF4B4238)
    val Bone = Color(0xFFEDE4D6)
    val BoneSoft = Color(0xFFD2C6B5)
}

internal val WarmLightColorScheme: ColorScheme = lightColorScheme(
    primary = WarmColor.Terracotta,
    onPrimary = Color.White,
    primaryContainer = WarmColor.TerracottaContainer,
    onPrimaryContainer = WarmColor.OnTerracottaContainer,
    inversePrimary = WarmColor.TerracottaLight,

    secondary = WarmColor.Sage,
    onSecondary = Color.White,
    secondaryContainer = WarmColor.SageContainer,
    onSecondaryContainer = Color(0xFF1A2413),

    tertiary = WarmColor.Clay,
    onTertiary = Color.White,
    tertiaryContainer = WarmColor.ClayContainer,
    onTertiaryContainer = Color(0xFF31190A),

    background = WarmColor.Paper,
    onBackground = WarmColor.Ink,

    surface = WarmColor.PaperWhite,
    onSurface = WarmColor.Ink,
    surfaceVariant = WarmColor.PaperDim,
    onSurfaceVariant = WarmColor.InkSoft,
    surfaceTint = WarmColor.Terracotta,

    inverseSurface = Color(0xFF38312A),
    inverseOnSurface = WarmColor.Paper,

    error = Color(0xFFB3261E),
    onError = Color.White,
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B),

    outline = WarmColor.InkFaint,
    outlineVariant = Color(0xFFD9CFBE),
    scrim = Color.Black,

    surfaceBright = WarmColor.PaperWhite,
    surfaceDim = WarmColor.PaperShadow,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFF7F1E6),
    surfaceContainer = Color(0xFFF2EBDD),
    surfaceContainerHigh = Color(0xFFECE4D4),
    surfaceContainerHighest = Color(0xFFE6DDCB),
)

internal val WarmDarkColorScheme: ColorScheme = darkColorScheme(
    primary = WarmColor.TerracottaLight,
    onPrimary = Color(0xFF5A2400),
    primaryContainer = WarmColor.TerracottaDark,
    onPrimaryContainer = WarmColor.TerracottaContainer,
    inversePrimary = WarmColor.Terracotta,

    secondary = WarmColor.SageLight,
    onSecondary = Color(0xFF28321F),
    secondaryContainer = Color(0xFF3F4A37),
    onSecondaryContainer = WarmColor.SageContainer,

    tertiary = WarmColor.ClayLight,
    onTertiary = Color(0xFF4C2408),
    tertiaryContainer = Color(0xFF6A3B1C),
    onTertiaryContainer = WarmColor.ClayContainer,

    background = WarmColor.Night,
    onBackground = WarmColor.Bone,

    surface = WarmColor.NightSurface,
    onSurface = WarmColor.Bone,
    surfaceVariant = WarmColor.NightOutlineVariant,
    onSurfaceVariant = WarmColor.BoneSoft,
    surfaceTint = WarmColor.TerracottaLight,

    inverseSurface = WarmColor.Bone,
    inverseOnSurface = WarmColor.Night,

    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410),
    errorContainer = Color(0xFF8C1D18),
    onErrorContainer = Color(0xFFF9DEDC),

    outline = WarmColor.NightOutline,
    outlineVariant = WarmColor.NightOutlineVariant,
    scrim = Color.Black,

    surfaceBright = WarmColor.NightSurfaceHighest,
    surfaceDim = WarmColor.NightSurfaceLow,
    surfaceContainerLowest = Color(0xFF140F0B),
    surfaceContainerLow = WarmColor.NightSurfaceLow,
    surfaceContainer = WarmColor.NightSurface,
    surfaceContainerHigh = WarmColor.NightSurfaceHigh,
    surfaceContainerHighest = WarmColor.NightSurfaceHighest,
)

/**
 * Design tokens that Material3 doesn't model, for the warm / paper aesthetic.
 * Provided via [LocalVoiceToPdfColors]; kept separate from `core` (pure UI).
 */
@Immutable
data class VoiceToPdfColors(
    val paper: Color,
    val paperDim: Color,
    val paperEdge: Color,
    val ink: Color,
    val inkSoft: Color,
    val accent: Color,
    val accentSoft: Color,
    val onAccent: Color,
    val gold: Color,
    val recording: Color,
    val success: Color,
    val grain: Color,
    val shadow: Color,
    val desk: Color,
    val isDark: Boolean,
)

internal val WarmLightExtras = VoiceToPdfColors(
    paper = WarmColor.PaperWhite,
    paperDim = WarmColor.PaperDim,
    paperEdge = WarmColor.PaperShadow,
    ink = WarmColor.Ink,
    inkSoft = WarmColor.InkSoft,
    accent = WarmColor.Terracotta,
    accentSoft = WarmColor.TerracottaContainer,
    onAccent = Color.White,
    gold = WarmColor.Amber,
    recording = WarmColor.Recording,
    success = WarmColor.Success,
    grain = Color(0x33000000),
    shadow = Color(0x33211B15),
    desk = WarmColor.Paper,
    isDark = false,
)

internal val WarmDarkExtras = VoiceToPdfColors(
    paper = WarmColor.NightSurface,
    paperDim = WarmColor.NightSurfaceHigh,
    paperEdge = WarmColor.NightSurfaceHighest,
    ink = WarmColor.Bone,
    inkSoft = WarmColor.BoneSoft,
    accent = WarmColor.TerracottaLight,
    accentSoft = WarmColor.TerracottaDark,
    onAccent = Color(0xFF5A2400),
    gold = WarmColor.Amber,
    recording = Color(0xFFFF8A7E),
    success = Color(0xFF9CCC8E),
    grain = Color(0x33FFFFFF),
    shadow = Color(0x66000000),
    desk = WarmColor.Night,
    isDark = true,
)
