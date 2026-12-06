package com.makakaiglitch.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.LocalContentColor

/**
 * Layered acrylic surface: a translucent theme color with a second, subtle
 * tint layer. The underlying content remains visible through both layers.
 *
 * This is a lightweight acrylic treatment, not a backdrop-blur implementation.
 */
@Composable
fun MakakaiAcrylicSurface(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.surface,
    tint: Color = MaterialTheme.colorScheme.surfaceContainerHigh,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    colorAlpha: Float = 0.75f,
    tintAlpha: Float = 0.20f,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier.drawBehind {
            drawRect(color = color.copy(alpha = colorAlpha.coerceIn(0f, 1f)))
            drawRect(color = tint.copy(alpha = tintAlpha.coerceIn(0f, 1f)))
        }
    ) {
        CompositionLocalProvider(LocalContentColor provides contentColor) {
            content()
        }
    }
}
