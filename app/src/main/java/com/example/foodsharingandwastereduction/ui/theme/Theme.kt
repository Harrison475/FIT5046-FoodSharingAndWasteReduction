package com.example.foodsharingandwastereduction.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = ForestGreenDark,
    onPrimary = CharcoalBackground,
    primaryContainer = SoftGreenDark,
    onPrimaryContainer = LightText,
    secondary = WarmGoldDark,
    tertiary = SoftGreen,
    background = CharcoalBackground,
    onBackground = LightText,
    surface = CharcoalSurface,
    onSurface = LightText,
    onSurfaceVariant = WarmGoldDark
)

private val LightColorScheme = lightColorScheme(
    primary = ForestGreen,
    onPrimary = IvorySurface,
    primaryContainer = SoftGreen,
    onPrimaryContainer = DeepText,
    secondary = MossGreen,
    onSecondary = IvorySurface,
    secondaryContainer = Color(0xFFE1EFDB),
    onSecondaryContainer = DeepText,
    tertiary = WarmGold,
    background = CreamBackground,
    onBackground = DeepText,
    surface = IvorySurface,
    onSurface = DeepText,
    surfaceVariant = Color(0xFFF1E9D8),
    onSurfaceVariant = MutedText
)

@Composable
fun FoodSharingAndWasteReductionTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
