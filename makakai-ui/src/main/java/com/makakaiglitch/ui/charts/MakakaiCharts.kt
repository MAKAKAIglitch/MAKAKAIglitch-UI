package com.makakaiglitch.ui.charts

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.material3.MaterialTheme
import kotlin.math.max
import kotlin.math.min

/** A point in a line chart. The label is intended for a tooltip or axis. */
data class MakakaiChartPoint(
    val label: String,
    val value: Float
)

/** A labeled value used by bar and donut charts. */
data class MakakaiChartEntry(
    val label: String,
    val value: Float,
    val color: Color? = null
)

@Composable
private fun rememberChartReveal(key: Any, animationsEnabled: Boolean): Float {
    val reveal = remember { Animatable(if (animationsEnabled) 0f else 1f) }
    LaunchedEffect(key, animationsEnabled) {
        if (animationsEnabled) {
            reveal.snapTo(0f)
            reveal.animateTo(
                1f,
                spring(dampingRatio = 0.82f, stiffness = Spring.StiffnessLow)
            )
        } else {
            reveal.snapTo(1f)
        }
    }
    return reveal.value
}

/**
 * Smooth, filled line chart. Tapping the plot selects the nearest data point.
 * Data is supplied by the caller; this component does not own or transform it.
 */
@Composable
fun MakakaiLineChart(
    points: List<MakakaiChartPoint>,
    modifier: Modifier = Modifier,
    lineColor: Color = MaterialTheme.colorScheme.primary,
    fillColor: Color = MaterialTheme.colorScheme.primary,
    gridColor: Color = MaterialTheme.colorScheme.outlineVariant,
    selectedIndex: Int? = null,
    onPointSelected: ((Int, MakakaiChartPoint) -> Unit)? = null,
    animationsEnabled: Boolean = true,
    showGrid: Boolean = true
) {
    val reveal = rememberChartReveal(points, animationsEnabled)
    var internalSelection by remember(points) { mutableIntStateOf(-1) }
    val activeIndex = selectedIndex ?: internalSelection
    val density = LocalDensity.current
    val surfaceColor = MaterialTheme.colorScheme.surface
    val lineWidth = with(density) { 3.dp.toPx() }
    val dotRadius = with(density) { 4.dp.toPx() }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (onPointSelected != null || selectedIndex == null) {
                    Modifier.pointerInput(points) {
                        detectTapGestures { tap ->
                            if (points.isNotEmpty()) {
                                val index = ((tap.x / size.width) * points.size)
                                    .toInt().coerceIn(0, points.lastIndex)
                                internalSelection = index
                                onPointSelected?.invoke(index, points[index])
                            }
                        }
                    }
                } else Modifier
            )
    ) {
        if (points.size < 2) return@Canvas
        val left = 8.dp.toPx()
        val right = size.width - 8.dp.toPx()
        val top = 12.dp.toPx()
        val bottom = size.height - 12.dp.toPx()
        val minValue = min(0f, points.minOf { it.value })
        val maxValue = max(1f, points.maxOf { it.value })
        val range = (maxValue - minValue).coerceAtLeast(1f)
        val xStep = (right - left) / (points.size - 1)
        val coords = points.mapIndexed { index, point ->
            Offset(
                x = left + xStep * index,
                y = bottom - ((point.value - minValue) / range) * (bottom - top)
            )
        }

        if (showGrid) {
            repeat(4) { row ->
                val y = top + (bottom - top) * row / 3f
                drawLine(gridColor.copy(alpha = 0.55f), Offset(left, y), Offset(right, y), 1.dp.toPx())
            }
        }

        val visibleCount = 1f + (coords.size - 1) * reveal.coerceIn(0f, 1f)
        val lastWhole = visibleCount.toInt().coerceIn(1, coords.lastIndex)
        val fraction = (visibleCount - lastWhole).coerceIn(0f, 1f)
        val visible = coords.take(lastWhole + 1).toMutableList()
        if (lastWhole < coords.lastIndex) {
            val a = coords[lastWhole]
            val b = coords[lastWhole + 1]
            visible[visible.lastIndex] = Offset(a.x + (b.x - a.x) * fraction, a.y + (b.y - a.y) * fraction)
        }
        val linePath = smoothPath(visible)
        val fillPath = Path().apply {
            addPath(linePath)
            lineTo(visible.last().x, bottom)
            lineTo(visible.first().x, bottom)
            close()
        }
        drawPath(
            fillPath,
            Brush.verticalGradient(
                colors = listOf(fillColor.copy(alpha = 0.28f), fillColor.copy(alpha = 0.015f)),
                startY = top,
                endY = bottom
            )
        )
        drawPath(
            linePath,
            lineColor,
            style = Stroke(width = lineWidth, cap = StrokeCap.Round)
        )

        if (activeIndex in coords.indices && activeIndex < visibleCount) {
            val point = coords[activeIndex]
            drawCircle(lineColor.copy(alpha = 0.18f), radius = dotRadius * 2.8f, center = point)
            drawCircle(lineColor, radius = dotRadius, center = point)
            drawCircle(surfaceColor, radius = dotRadius * 0.42f, center = point)
        }
    }
}

/** Rounded animated columns with a restrained staggered entrance. */
@Composable
fun MakakaiBarChart(
    entries: List<MakakaiChartEntry>,
    modifier: Modifier = Modifier,
    barColor: Color = MaterialTheme.colorScheme.primary,
    gridColor: Color = MaterialTheme.colorScheme.outlineVariant,
    animationsEnabled: Boolean = true,
    showGrid: Boolean = true
) {
    val reveal = rememberChartReveal(entries, animationsEnabled)
    Canvas(modifier = modifier.fillMaxWidth()) {
        if (entries.isEmpty()) return@Canvas
        val left = 8.dp.toPx()
        val right = size.width - 8.dp.toPx()
        val top = 10.dp.toPx()
        val bottom = size.height - 10.dp.toPx()
        val maxValue = entries.maxOf { it.value }.coerceAtLeast(1f)
        if (showGrid) {
            repeat(4) { row ->
                val y = top + (bottom - top) * row / 3f
                drawLine(gridColor.copy(alpha = 0.55f), Offset(left, y), Offset(right, y), 1.dp.toPx())
            }
        }
        val slot = (right - left) / entries.size
        val barWidth = min(32.dp.toPx(), slot * 0.58f)
        entries.forEachIndexed { index, entry ->
            val stagger = (reveal * entries.size - index * 0.16f).coerceIn(0f, 1f)
            val height = ((bottom - top) * (entry.value.coerceAtLeast(0f) / maxValue)) * stagger
            val x = left + slot * index + (slot - barWidth) / 2f
            drawRoundRect(
                color = entry.color ?: barColor,
                topLeft = Offset(x, bottom - height),
                size = androidx.compose.ui.geometry.Size(barWidth, height),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(barWidth / 2f)
            )
        }
    }
}

/** Animated ring chart. Segment colors can be supplied per entry or use the palette. */
@Composable
fun MakakaiDonutChart(
    entries: List<MakakaiChartEntry>,
    modifier: Modifier = Modifier,
    colors: List<Color> = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.tertiary,
        MaterialTheme.colorScheme.error
    ),
    trackColor: Color = MaterialTheme.colorScheme.surfaceContainerHighest,
    holeColor: Color = MaterialTheme.colorScheme.surface,
    animationsEnabled: Boolean = true,
    strokeWidth: androidx.compose.ui.unit.Dp = 22.dp
) {
    val reveal = rememberChartReveal(entries, animationsEnabled)
    val density = LocalDensity.current
    val fallbackColor = MaterialTheme.colorScheme.primary
    val stroke = with(density) { strokeWidth.toPx() }
    Canvas(modifier = modifier) {
        if (entries.isEmpty()) return@Canvas
        val total = entries.sumOf { it.value.coerceAtLeast(0f).toDouble() }.toFloat()
        if (total <= 0f) return@Canvas
        val diameter = min(size.width, size.height) - stroke
        val arcSize = androidx.compose.ui.geometry.Size(diameter, diameter)
        val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
        val center = Offset(size.width / 2f, size.height / 2f)
        drawArc(
            color = trackColor,
            startAngle = -90f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = stroke, cap = StrokeCap.Round)
        )
        var startAngle = -90f
        entries.forEachIndexed { index, entry ->
            val sweep = 360f * entry.value.coerceAtLeast(0f) / total * reveal
            if (sweep > 0f) {
                drawArc(
                    color = entry.color ?: colors.getOrNull(index) ?: fallbackColor,
                    startAngle = startAngle,
                    sweepAngle = sweep,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = stroke, cap = StrokeCap.Butt)
                )
            }
            startAngle += 360f * entry.value.coerceAtLeast(0f) / total
        }
        drawCircle(holeColor, radius = diameter * 0.30f, center = center)
    }
}

private fun smoothPath(points: List<Offset>): Path = Path().apply {
    if (points.isEmpty()) return@apply
    moveTo(points.first().x, points.first().y)
    for (index in 0 until points.lastIndex) {
        val current = points[index]
        val next = points[index + 1]
        val middleX = (current.x + next.x) / 2f
        cubicTo(middleX, current.y, middleX, next.y, next.x, next.y)
    }
}
