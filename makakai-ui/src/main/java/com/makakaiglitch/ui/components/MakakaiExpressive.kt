package com.makakaiglitch.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.snap
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.makakaiglitch.ui.motion.MakakaiMotion

/** Visual treatment for an expressive surface. */
enum class MakakaiCardVariant {
    Filled,
    Tonal,
    Elevated,
    Outlined
}

/**
 * Reusable expressive surface with a consistent shape, spacing and optional click behavior.
 * The content slot is a ColumnScope so callers can compose rich card layouts without wrappers.
 */
@Composable
fun MakakaiExpressiveCard(
    modifier: Modifier = Modifier,
    variant: MakakaiCardVariant = MakakaiCardVariant.Tonal,
    onClick: (() -> Unit)? = null,
    contentPadding: Dp = 20.dp,
    animationsEnabled: Boolean = true,
    content: @Composable ColumnScope.() -> Unit
) {
    val haptic = rememberMakakaiHapticFeedback()
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val pressScale = animateFloatAsState(
        targetValue = if (animationsEnabled && pressed) 0.985f else 1f,
        animationSpec = if (animationsEnabled) {
            spring(dampingRatio = 0.7f, stiffness = Spring.StiffnessMedium)
        } else {
            snap()
        },
        label = "makakai-card-press"
    )
    val shape = MaterialTheme.shapes.extraLarge
    val containerColor = when (variant) {
        MakakaiCardVariant.Filled -> MaterialTheme.colorScheme.surfaceContainerHigh
        MakakaiCardVariant.Tonal -> MaterialTheme.colorScheme.secondaryContainer
        MakakaiCardVariant.Elevated -> MaterialTheme.colorScheme.surfaceContainerLow
        MakakaiCardVariant.Outlined -> Color.Transparent
    }
    val border = if (variant == MakakaiCardVariant.Outlined) {
        BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    } else {
        null
    }
    val elevation = if (variant == MakakaiCardVariant.Elevated) {
        CardDefaults.cardElevation(defaultElevation = 2.dp, pressedElevation = 1.dp)
    } else {
        CardDefaults.cardElevation(defaultElevation = 0.dp)
    }
    val colors = CardDefaults.cardColors(containerColor = containerColor)

    if (onClick != null) {
        Card(
            onClick = { haptic(); onClick() },
            interactionSource = interactionSource,
            modifier = modifier
                .graphicsLayer {
                    scaleX = pressScale.value
                    scaleY = pressScale.value
                }
                .animateContentSize(MakakaiMotion.spec(animationsEnabled, MakakaiMotion.spatial())),
            shape = shape,
            colors = colors,
            border = border,
            elevation = elevation
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(contentPadding),
                content = content
            )
        }
    } else {
        Card(
            modifier = modifier.animateContentSize(MakakaiMotion.spec(animationsEnabled, MakakaiMotion.spatial())),
            shape = shape,
            colors = colors,
            border = border,
            elevation = elevation
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(contentPadding),
                content = content
            )
        }
    }
}

/**
 * Button with a subtle spring press response. Interaction and enabled state
 * are handled by Material 3, while the scale remains purely presentational.
 */
@Composable
fun MakakaiExpressiveButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    animationsEnabled: Boolean = true
) {
    val haptic = rememberMakakaiHapticFeedback()
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale = animateFloatAsState(
        targetValue = if (animationsEnabled && pressed && enabled) 0.96f else 1f,
        animationSpec = if (animationsEnabled) {
            spring(dampingRatio = 0.62f, stiffness = Spring.StiffnessMedium)
        } else {
            snap()
        },
        label = "makakai-button-press"
    )
    Button(
        onClick = { haptic(); onClick() },
        modifier = modifier.graphicsLayer {
            scaleX = scale.value
            scaleY = scale.value
        },
        enabled = enabled,
        interactionSource = interactionSource,
        shape = MaterialTheme.shapes.large,
        colors = ButtonDefaults.buttonColors()
    ) {
        Text(text)
    }
}

/**
 * Rounded expressive modal sheet using the current theme's surface and shape.
 * The caller owns visibility and the SheetState.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MakakaiExpressiveBottomSheet(
    onDismissRequest: () -> Unit,
    sheetState: SheetState,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = sheetState,
        shape = MaterialTheme.shapes.extraLarge,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        contentColor = MaterialTheme.colorScheme.onSurface,
        dragHandle = { BottomSheetDefaults.DragHandle() },
        content = content
    )
}

/** A destination used by [MakakaiExpressiveNavigationBar]. */
data class MakakaiNavigationItem(
    val label: String,
    val icon: ImageVector
)

/**
 * Material 3 navigation bar with a spring response on the active icon.
 * Its layered acrylic background uses theme surface roles, while selection
 * uses the secondary container and foreground roles from the active scheme.
 * Selection and navigation state remain owned by the host application.
 */
@Composable
fun MakakaiExpressiveNavigationBar(
    items: List<MakakaiNavigationItem>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    animationsEnabled: Boolean = true
) {
    val haptic = rememberMakakaiHapticFeedback()
    val foregroundColor = MaterialTheme.colorScheme.onSurface
    val selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer
    val selectedIndicatorColor = MaterialTheme.colorScheme.secondaryContainer

    MakakaiAcrylicSurface(
        modifier = modifier,
        contentColor = foregroundColor
    ) {
        NavigationBar(
            containerColor = Color.Transparent,
            contentColor = foregroundColor,
            tonalElevation = 0.dp
        ) {
            items.forEachIndexed { index, item ->
                val selected = selectedIndex == index
                val iconScale = animateFloatAsState(
                    targetValue = if (animationsEnabled && selected) 1.12f else 1f,
                    animationSpec = if (animationsEnabled) {
                        spring(dampingRatio = 0.72f, stiffness = Spring.StiffnessMediumLow)
                    } else {
                        snap()
                    },
                    label = "makakai-navigation-icon-$index"
                )
                NavigationBarItem(
                    selected = selected,
                    onClick = { haptic(); onItemSelected(index) },
                    icon = {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.label,
                            modifier = Modifier.scale(iconScale.value)
                        )
                    },
                    label = { Text(item.label) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = selectedIconColor,
                        selectedTextColor = foregroundColor,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        indicatorColor = selectedIndicatorColor
                    )
                )
            }
        }
    }
}
