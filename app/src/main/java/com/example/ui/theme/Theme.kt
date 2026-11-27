package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme =
  darkColorScheme(
    primary = VisionTechBlue,
    onPrimary = VisionWhite,
    primaryContainer = Color(0xFF0F3868),
    onPrimaryContainer = VisionWhite,
    secondary = VisionTechBlueLight,
    onSecondary = VisionBlack,
    tertiary = VisionCyanAccent,
    background = VisionBlack,
    onBackground = VisionWhite,
    surface = VisionDarkSurface,
    onSurface = VisionWhite,
    surfaceVariant = VisionDarkCard,
    onSurfaceVariant = VisionTextSecondary,
    outline = VisionCardBorder
  )

private val LightColorScheme =
  lightColorScheme(
    primary = VisionTechBlue,
    onPrimary = VisionWhite,
    primaryContainer = Color(0xFFE1F0FF),
    onPrimaryContainer = VisionTechBlue,
    secondary = Color(0xFF0066CC),
    onSecondary = VisionWhite,
    tertiary = VisionCyanAccent,
    background = Color(0xFFF8FAFC),
    onBackground = VisionBlack,
    surface = VisionWhite,
    onSurface = VisionBlack,
    surfaceVariant = Color(0xFFEEF2F6),
    onSurfaceVariant = Color(0xFF475569),
    outline = Color(0xFFDDE3EA)
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = false, // Clean Light Theme by default
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = LightColorScheme
  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}
