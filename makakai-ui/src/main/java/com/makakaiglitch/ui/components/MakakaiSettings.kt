package com.makakaiglitch.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.snap
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.makakaiglitch.ui.motion.MakakaiMotion
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.ImeAction

/**
 * Material-style search field for settings screens.
 * The caller owns query state and can animate the surrounding result list.
 */
@Composable
fun MakakaiSettingsSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Поиск настроек",
    expanded: Boolean = false,
    animationsEnabled: Boolean = true
) {
    val searchModifier = if (animationsEnabled) {
        modifier.fillMaxWidth().animateContentSize(MakakaiMotion.spatial())
    } else {
        modifier.fillMaxWidth()
    }
    TextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = searchModifier,
        singleLine = true,
        shape = if (expanded) MaterialTheme.shapes.large else MaterialTheme.shapes.extraLarge,
        placeholder = { Text(placeholder) },
        leadingIcon = {
            Icon(Icons.Filled.Search, contentDescription = "Поиск")
        },
        trailingIcon = {
            AnimatedVisibility(
                visible = query.isNotEmpty(),
                enter = if (animationsEnabled) fadeIn(spring()) + scaleIn(spring()) else EnterTransition.None,
                exit = if (animationsEnabled) fadeOut(spring()) + scaleOut(spring()) else ExitTransition.None
            ) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(Icons.Filled.Clear, contentDescription = "Очистить поиск")
                }
            }
        },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceContainer,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent
        )
    )
}

/** A tactile category card intended for two-column settings grids. */
@Composable
fun MakakaiSettingsCategoryTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerHigh,
    iconTint: Color = MaterialTheme.colorScheme.primary,
    animationsEnabled: Boolean = true
) {
    val haptic = rememberMakakaiHapticFeedback()
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (animationsEnabled && pressed) 0.975f else 1f,
        animationSpec = if (animationsEnabled) {
            spring(dampingRatio = 0.7f, stiffness = Spring.StiffnessMedium)
        } else {
            snap()
        },
        label = "settings-category-press"
    )
    Card(
        onClick = { haptic(); onClick() },
        interactionSource = interactionSource,
        modifier = modifier
            .scale(pressScale)
            .animateContentSize(MakakaiMotion.spec(animationsEnabled, MakakaiMotion.spatial()))
            .defaultMinSize(minHeight = 132.dp),
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier.size(42.dp).background(iconTint.copy(alpha = 0.12f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

/** A full-width settings row with optional supporting text and switch. */
@Composable
fun MakakaiSettingsRow(
    title: String,
    description: String? = null,
    icon: ImageVector? = null,
    checked: Boolean? = null,
    onCheckedChange: ((Boolean) -> Unit)? = null,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    animationsEnabled: Boolean = true
) {
    val haptic = rememberMakakaiHapticFeedback()
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (animationsEnabled && pressed && enabled) 0.985f else 1f,
        animationSpec = if (animationsEnabled) {
            spring(dampingRatio = 0.72f, stiffness = Spring.StiffnessMedium)
        } else {
            snap()
        },
        label = "settings-row-press"
    )
    val clickableModifier = if (onClick != null && checked == null) {
        Modifier.clickable(
            interactionSource = interactionSource,
            indication = LocalIndication.current,
            enabled = enabled,
            role = Role.Button,
            onClick = { haptic(); onClick() }
        )
    } else {
        Modifier
    }

    Row(
        modifier = modifier
            .scale(if (onClick != null && checked == null) pressScale else 1f)
            .animateContentSize(MakakaiMotion.spec(animationsEnabled, MakakaiMotion.spatial()))
            .fillMaxWidth()
            .then(clickableModifier)
            .padding(horizontal = 16.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(16.dp))
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            if (description != null) {
                Text(
                    description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        if (checked != null && onCheckedChange != null) {
            Switch(checked = checked, onCheckedChange = { haptic(); onCheckedChange(it) }, enabled = enabled)
        }
    }
}

/** Animated content helper with consistent enter/exit behavior. */
@Composable
fun MakakaiAnimatedVisibility(
    visible: Boolean,
    modifier: Modifier = Modifier,
    animationsEnabled: Boolean = true,
    content: @Composable () -> Unit
) {
    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        enter = if (animationsEnabled) fadeIn(spring()) + scaleIn(initialScale = 0.96f, animationSpec = spring()) else EnterTransition.None,
        exit = if (animationsEnabled) fadeOut(spring()) + scaleOut(targetScale = 0.98f, animationSpec = spring()) else ExitTransition.None
    ) {
        content()
    }
}

/** Small press-scale primitive for custom clickable surfaces. */
@Composable
fun MakakaiPressScale(
    pressed: Boolean,
    modifier: Modifier = Modifier,
    animationsEnabled: Boolean = true,
    content: @Composable () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (animationsEnabled && pressed) 0.975f else 1f,
        animationSpec = if (animationsEnabled) spring(dampingRatio = 0.68f, stiffness = 520f) else snap(),
        label = "makakai-press-scale"
    )
    Box(modifier = modifier.scale(scale)) {
        content()
    }
}
