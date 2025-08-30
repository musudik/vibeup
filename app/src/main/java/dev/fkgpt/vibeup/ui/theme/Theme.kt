package dev.fkgpt.vibeup.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// VibeUp Dark Color Scheme (Primary theme) - Enhanced
private val VibeUpDarkColorScheme = darkColorScheme(
    primary = NeonBlue,
    onPrimary = DarkBackground,
    primaryContainer = ElectricBlue.copy(alpha = 0.2f),
    onPrimaryContainer = NeonBlue,
    
    secondary = NeonPurple,
    onSecondary = DarkBackground,
    secondaryContainer = VibrantPurple.copy(alpha = 0.2f),
    onSecondaryContainer = NeonPurple,
    
    tertiary = NeonGreen,
    onTertiary = DarkBackground,
    tertiaryContainer = NeonGreen.copy(alpha = 0.2f),
    onTertiaryContainer = NeonGreen,
    
    background = DarkBackground,
    onBackground = TextPrimary,
    
    surface = DarkSurface,
    onSurface = TextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = TextSecondary,
    surfaceTint = NeonBlue,
    
    inverseSurface = TextPrimary,
    inverseOnSurface = DarkBackground,
    inversePrimary = ElectricBlue,
    
    error = ErrorRed,
    onError = TextPrimary,
    errorContainer = ErrorRed.copy(alpha = 0.2f),
    onErrorContainer = ErrorRed,
    
    outline = TextTertiary,
    outlineVariant = TextTertiary.copy(alpha = 0.3f),
    scrim = Color.Black.copy(alpha = 0.8f)
)

// Light color scheme (fallback) - Enhanced
private val VibeUpLightColorScheme = lightColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.White,
    primaryContainer = NeonBlue.copy(alpha = 0.1f),
    onPrimaryContainer = ElectricBlue,
    
    secondary = VibrantPurple,
    onSecondary = Color.White,
    secondaryContainer = NeonPurple.copy(alpha = 0.1f),
    onSecondaryContainer = VibrantPurple,
    
    tertiary = SuccessGreen,
    onTertiary = Color.White,
    tertiaryContainer = SuccessGreen.copy(alpha = 0.1f),
    onTertiaryContainer = SuccessGreen,
    
    background = Color(0xFFFFFBFE),
    onBackground = Color(0xFF1C1B1F),
    
    surface = Color(0xFFFFFBFE),
    onSurface = Color(0xFF1C1B1F),
    surfaceVariant = Color(0xFFF3F0F4),
    onSurfaceVariant = Color(0xFF49454F),
    surfaceTint = ElectricBlue,
    
    inverseSurface = Color(0xFF313033),
    inverseOnSurface = Color(0xFFF4EFF4),
    inversePrimary = NeonBlue,
    
    error = ErrorRed,
    onError = Color.White,
    errorContainer = ErrorRed.copy(alpha = 0.1f),
    onErrorContainer = ErrorRed,
    
    outline = Color(0xFF79747E),
    outlineVariant = Color(0xFFCAC4D0),
    scrim = Color.Black.copy(alpha = 0.6f)
)

@Composable
fun VibeUpTheme(
    darkTheme: Boolean = true, // Default to dark theme for music app feel
    dynamicColor: Boolean = false, // Disable dynamic colors to maintain brand identity
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> VibeUpDarkColorScheme
        else -> VibeUpLightColorScheme
    }
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}