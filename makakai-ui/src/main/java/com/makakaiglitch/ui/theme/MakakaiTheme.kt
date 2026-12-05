package com.makakaiglitch.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

private val MakakaiLightColors = lightColorScheme(
    primary = Color(0xFF315DCE),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCE3FF),
    onPrimaryContainer = Color(0xFF001849),
    secondary = Color(0xFF565E71),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDAE2F9),
    onSecondaryContainer = Color(0xFF131B2C),
    background = Color(0xFFF8F9FF),
    onBackground = Color(0xFF191B20),
    surface = Color(0xFFF8F9FF),
    onSurface = Color(0xFF191B20),
    surfaceVariant = Color(0xFFE1E2EC),
    onSurfaceVariant = Color(0xFF444650),
    outline = Color(0xFF747783)
)

private val MakakaiDarkColors = darkColorScheme(
    primary = Color(0xFFB7C5FF),
    onPrimary = Color(0xFF002B75),
    primaryContainer = Color(0xFF17449B),
    onPrimaryContainer = Color(0xFFDCE3FF),
    secondary = Color(0xFFBEC6DC),
    onSecondary = Color(0xFF283041),
    secondaryContainer = Color(0xFF3E4759),
    onSecondaryContainer = Color(0xFFDAE2F9),
    background = Color(0xFF111318),
    onBackground = Color(0xFFE2E2E9),
    surface = Color(0xFF111318),
    onSurface = Color(0xFFE2E2E9),
    surfaceVariant = Color(0xFF444650),
    onSurfaceVariant = Color(0xFFC4C6D0),
    outline = Color(0xFF8E909A)
)

/**
 * Entry point for the Makakai Material design system.
 *
 * The optional primary override and shape radius are intended for live
 * previews and app-level branding. Pass stable values from your app settings.
 */
@Composable
fun MakakaiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    primaryColor: Color? = null,
    cornerRadius: Dp = 18.dp,
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val baseColors = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> MakakaiDarkColors
        else -> MakakaiLightColors
    }
    val colors = if (primaryColor != null) {
        val contentColor = if (primaryColor.luminance() > 0.5f) Color(0xFF151515) else Color.White
        baseColors.copy(primary = primaryColor, onPrimary = contentColor)
    } else {
        baseColors
    }
    val shapes = Shapes(
        extraSmall = RoundedCornerShape((cornerRadius * 0.45f).coerceAtLeast(2.dp)),
        small = RoundedCornerShape((cornerRadius * 0.65f).coerceAtLeast(4.dp)),
        medium = RoundedCornerShape(cornerRadius),
        large = RoundedCornerShape((cornerRadius * 1.3f).coerceAtLeast(8.dp)),
        extraLarge = RoundedCornerShape((cornerRadius * 1.65f).coerceAtLeast(12.dp))
    )

    MaterialTheme(
        colorScheme = colors,
        typography = MaterialTheme.typography,
        shapes = shapes,
        content = content
    )
}
