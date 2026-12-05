package com.makakaiglitch.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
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

private val MakakaiShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

/**
 * Entry point for the Makakai Material design system.
 *
 * The branded palette is deterministic. System dynamic colors may be offered
 * later as an explicit opt-in rather than silently changing the brand.
 */
@Composable
fun MakakaiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) MakakaiDarkColors else MakakaiLightColors,
        typography = MaterialTheme.typography,
        shapes = MakakaiShapes,
        content = content
    )
}
