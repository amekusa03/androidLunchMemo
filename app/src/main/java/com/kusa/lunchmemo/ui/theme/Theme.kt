package com.kusa.lunchmemo.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val DefaultLightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)

private val CuteLightColorScheme = lightColorScheme(
    primary = CutePinkPrimary,
    secondary = CutePinkSecondary,
    tertiary = CutePinkTertiary,
    primaryContainer = CutePinkContainer,
    onPrimaryContainer = CuteOnPinkContainer,
    surface = CuteSurface,
    surfaceVariant = CuteSurfaceVariant
)

private val CafeLightColorScheme = lightColorScheme(
    primary = CafeCoffeePrimary,
    secondary = CafeLatteSecondary,
    tertiary = CafeCaramelTertiary,
    primaryContainer = CafeContainer,
    onPrimaryContainer = CafeOnContainer,
    surface = CafeSurface,
    surfaceVariant = CafeSurfaceVariant
)

private val PopLightColorScheme = lightColorScheme(
    primary = PopCoralPrimary,
    secondary = PopMintSecondary,
    tertiary = PopGoldTertiary,
    primaryContainer = PopContainer,
    onPrimaryContainer = PopOnContainer,
    surface = PopSurface,
    surfaceVariant = PopSurfaceVariant
)

fun getThemeGradient(themeStyle: String): List<Color> {
    return when (themeStyle) {
        "CUTE" -> listOf(Color(0xFFFFF0F5), Color(0xFFFFD1DC).copy(alpha = 0.5f))
        "CAFE" -> listOf(Color(0xFFFDF8F5), Color(0xFFE6CCB2).copy(alpha = 0.5f))
        "POP" -> listOf(Color(0xFFFFFBF0), Color(0xFFFFD166).copy(alpha = 0.4f))
        else -> listOf(Color(0xFFFBF8FF), Color(0xFFE8DEF8).copy(alpha = 0.3f))
    }
}

fun getThemeCardShape(themeStyle: String): Shape {
    return when (themeStyle) {
        "CUTE" -> RoundedCornerShape(36.dp)
        "CAFE" -> RoundedCornerShape(24.dp)
        "POP" -> RoundedCornerShape(28.dp)
        else -> RoundedCornerShape(32.dp)
    }
}

fun getThemeHeaderEmoji(themeStyle: String): String {
    return when (themeStyle) {
        "CUTE" -> "🌸"
        "CAFE" -> "☕"
        "POP" -> "✨"
        else -> "🍱"
    }
}

@Composable
fun LunchMemoTheme(
    themeStyle: String = "DEFAULT",
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        themeStyle == "CUTE" -> CuteLightColorScheme
        themeStyle == "CAFE" -> CafeLightColorScheme
        themeStyle == "POP" -> PopLightColorScheme
        darkTheme -> DarkColorScheme
        else -> DefaultLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
