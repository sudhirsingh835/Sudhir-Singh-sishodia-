package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color

private val DarkColorScheme =
  darkColorScheme(
    primary = Color(0xFFA6D396),
    secondary = Color(0xFFB7CCAB),
    tertiary = Color(0xFFDFC497),
    background = Color(0xFF11140E),
    surface = Color(0xFF1A1D16),
    onPrimary = Color(0xFF143804),
    onSecondary = Color(0xFF24341E),
    onBackground = Color(0xFFE2E3DC),
    onSurface = Color(0xFFE2E3DC),
    surfaceVariant = Color(0xFF2E3328),
    onSurfaceVariant = Color(0xFFC5C8BA),
    outline = Color(0xFF8F9285),
    primaryContainer = Color(0xFF214E11),
    onPrimaryContainer = Color(0xFFD7E8CD)
  )

private val LightColorScheme =
  lightColorScheme(
    primary = NaturalPrimary,
    secondary = SecondaryGreen,
    tertiary = NaturalBronze,
    background = NaturalBg,
    surface = Color.White,
    surfaceVariant = NaturalSoftBg,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = NaturalText,
    onSurface = NaturalText,
    onSurfaceVariant = NaturalMuted,
    outline = NaturalBorder,
    primaryContainer = NaturalContainer,
    onPrimaryContainer = NaturalOnContainer
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Curator recommendation: disable dynamicColor to enforce our gorgeous brand Identity
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
