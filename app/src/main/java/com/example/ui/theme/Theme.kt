package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CyberDarkColorScheme = darkColorScheme(
    primary = CyberMint,
    onPrimary = CyberObsidian,
    primaryContainer = CyberMintDark,
    onPrimaryContainer = CyberMint,
    secondary = CyberCyan,
    onSecondary = CyberObsidian,
    secondaryContainer = CyberCyanDark,
    onSecondaryContainer = CyberCyan,
    tertiary = CyberAmber,
    onTertiary = CyberObsidian,
    tertiaryContainer = CyberAmberDark,
    onTertiaryContainer = CyberAmber,
    background = CyberObsidian,
    onBackground = TextPrimary,
    surface = CyberSurface,
    onSurface = TextPrimary,
    surfaceVariant = CyberSurfaceElevated,
    onSurfaceVariant = TextSecondary,
    outline = CyberSurfaceBorder,
    error = CyberCoral,
    onError = Color.White,
    errorContainer = CyberCoralDark,
    onErrorContainer = CyberCoral
)

@Composable
fun HackingMasterTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CyberDarkColorScheme,
        typography = CyberTypography,
        content = content
    )
}
