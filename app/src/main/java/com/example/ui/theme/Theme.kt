package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

enum class ReaderThemeMode(val label: String) {
    SYSTEM("Sistema"),
    LIGHT("Claro"),
    SEPIA("Sépia"),
    DARK("Escuro")
}

private val BibliaLightColorScheme = lightColorScheme(
    primary = LapisInk,
    onPrimary = Color.White,
    primaryContainer = LapisContainerLight,
    onPrimaryContainer = LapisInk,
    secondary = HebrewBronze,
    onSecondary = Color.White,
    secondaryContainer = HebrewContainerLight,
    onSecondaryContainer = Color(0xFF4F2F12),
    tertiary = GreekSage,
    onTertiary = Color.White,
    tertiaryContainer = GreekContainerLight,
    onTertiaryContainer = Color(0xFF15362B),
    background = IvoryBackground,
    onBackground = InkCharcoal,
    surface = IvorySurface,
    onSurface = InkCharcoal,
    surfaceVariant = IvorySurfaceHigh,
    onSurfaceVariant = InkMuted,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = IvorySurfaceLow,
    surfaceContainer = IvorySurfaceHigh,
    surfaceContainerHigh = IvorySurfaceHighest,
    surfaceContainerHighest = Color(0xFFD9CCB7),
    outline = ParchmentOutline,
    outlineVariant = ParchmentOutlineVariant
)

private val BibliaSepiaColorScheme = lightColorScheme(
    primary = SepiaPrimary,
    onPrimary = Color(0xFFFFF8EF),
    primaryContainer = Color(0xFFE3CFB2),
    onPrimaryContainer = SepiaInk,
    secondary = HebrewBronze,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFEAD4B5),
    onSecondaryContainer = Color(0xFF4B2B10),
    tertiary = GreekSage,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFD2E0D6),
    onTertiaryContainer = Color(0xFF153429),
    background = SepiaBackground,
    onBackground = SepiaInk,
    surface = SepiaSurface,
    onSurface = SepiaInk,
    surfaceVariant = SepiaSurfaceHigh,
    onSurfaceVariant = SepiaInkMuted,
    surfaceContainerLowest = SepiaSurface,
    surfaceContainerLow = SepiaSurfaceLow,
    surfaceContainer = SepiaSurfaceHigh,
    surfaceContainerHigh = SepiaSurfaceHighest,
    surfaceContainerHighest = Color(0xFFCEB78F),
    outline = SepiaOutline,
    outlineVariant = Color(0xFFDCD0BA)
)

private val BibliaDarkColorScheme = darkColorScheme(
    primary = LapisInkLight,
    onPrimary = Color(0xFF0E2436),
    primaryContainer = LapisContainerDark,
    onPrimaryContainer = Color(0xFFD2E5F6),
    secondary = HebrewBronzeLight,
    onSecondary = Color(0xFF3A210B),
    secondaryContainer = HebrewContainerDark,
    onSecondaryContainer = Color(0xFFF6DEC2),
    tertiary = GreekSageLight,
    onTertiary = Color(0xFF0E2E23),
    tertiaryContainer = GreekContainerDark,
    onTertiaryContainer = Color(0xFFCDE9DE),
    background = ObsidianBackground,
    onBackground = ObsidianInk,
    surface = ObsidianSurface,
    onSurface = ObsidianInk,
    surfaceVariant = ObsidianSurfaceHigh,
    onSurfaceVariant = ObsidianInkMuted,
    surfaceContainerLowest = ObsidianBackground,
    surfaceContainerLow = ObsidianSurfaceLow,
    surfaceContainer = ObsidianSurface,
    surfaceContainerHigh = ObsidianSurfaceHigh,
    surfaceContainerHighest = ObsidianSurfaceHighest,
    outline = ObsidianOutline,
    outlineVariant = ObsidianOutlineVariant
)

val BibliaShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun BibliaOriginalTheme(
    themeMode: ReaderThemeMode = ReaderThemeMode.LIGHT,
    content: @Composable () -> Unit
) {
    val systemDark = isSystemInDarkTheme()
    val useDarkIcons: Boolean
    val colorScheme = when (themeMode) {
        ReaderThemeMode.SYSTEM -> if (systemDark) {
            useDarkIcons = false
            BibliaDarkColorScheme
        } else {
            useDarkIcons = true
            BibliaLightColorScheme
        }
        ReaderThemeMode.LIGHT -> {
            useDarkIcons = true
            BibliaLightColorScheme
        }
        ReaderThemeMode.SEPIA -> {
            useDarkIcons = true
            BibliaSepiaColorScheme
        }
        ReaderThemeMode.DARK -> {
            useDarkIcons = false
            BibliaDarkColorScheme
        }
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = useDarkIcons
                controller.isAppearanceLightNavigationBars = useDarkIcons
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = BibliaTypography,
        shapes = BibliaShapes,
        content = content
    )
}
