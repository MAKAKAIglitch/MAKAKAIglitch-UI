package com.makakaiglitch.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.makakaiglitch.ui.motion.MakakaiMotion

@Composable
fun MakakaiButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val haptic = rememberMakakaiHapticFeedback()
    Button(
        onClick = { haptic(); onClick() },
        modifier = modifier,
        enabled = enabled,
        shape = MaterialTheme.shapes.large,
        contentPadding = ButtonDefaults.ContentPadding
    ) {
        Text(text = text)
    }
}

@Composable
fun MakakaiCard(
    modifier: Modifier = Modifier,
    animationsEnabled: Boolean = true,
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier.animateContentSize(
            MakakaiMotion.spec(animationsEnabled, MakakaiMotion.spatial())
        ),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.48f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}

@Composable
fun MakakaiSectionTitle(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    animationsEnabled: Boolean = true
) {
    Column(
        modifier = modifier
            .animateContentSize(MakakaiMotion.spec(animationsEnabled, MakakaiMotion.spatial()))
            .padding(bottom = 8.dp)
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        if (subtitle != null) {
            Text(
                subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun MakakaiSwitchRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    description: String? = null
) {
    val haptic = rememberMakakaiHapticFeedback()
    Row(
        modifier = modifier.fillMaxWidth().padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            if (description != null) {
                Text(
                    description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Switch(checked = checked, onCheckedChange = { haptic(); onCheckedChange(it) })
    }
}

@Composable
fun MakakaiSliderRow(
    title: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    modifier: Modifier = Modifier,
    animationsEnabled: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isDragging by interactionSource.collectIsDraggedAsState()
    val animatedValue = remember { Animatable(value) }

    LaunchedEffect(value, isDragging, animationsEnabled) {
        if (isDragging || !animationsEnabled) {
            // Keep the animation state synchronized with the finger while dragging.
            animatedValue.snapTo(value)
        } else {
            // Animate external/programmatic changes from the last committed position.
            animatedValue.animateTo(
                targetValue = value,
                animationSpec = MakakaiMotion.spec(
                    true,
                    spring(dampingRatio = 1f, stiffness = 900f)
                )
            )
        }
    }

    val displayedValue = if (isDragging) value else animatedValue.value
    Column(
        modifier = modifier.fillMaxWidth().animateContentSize(
            MakakaiMotion.spec(animationsEnabled, MakakaiMotion.spatial())
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(
                displayedValue.toInt().toString(),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Slider(
            value = if (isDragging) value else animatedValue.value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            interactionSource = interactionSource
        )
    }
}
