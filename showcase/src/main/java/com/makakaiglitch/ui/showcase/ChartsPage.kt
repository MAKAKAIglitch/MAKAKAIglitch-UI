package com.makakaiglitch.ui.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.makakaiglitch.ui.charts.MakakaiBarChart
import com.makakaiglitch.ui.charts.MakakaiChartEntry
import com.makakaiglitch.ui.charts.MakakaiChartPoint
import com.makakaiglitch.ui.charts.MakakaiDonutChart
import com.makakaiglitch.ui.charts.MakakaiLineChart

@Composable
internal fun ChartsPage(animationsEnabled: Boolean) {
    var sampleVersion by rememberSaveable { mutableIntStateOf(0) }
    var selectedPoint by rememberSaveable { mutableIntStateOf(5) }
    val linePoints = remember(sampleVersion) {
        val base = listOf(18f, 27f, 23f, 39f, 34f, 52f, 47f, 65f, 58f, 76f, 69f, 88f)
        base.mapIndexed { index, value ->
            MakakaiChartPoint(
                label = listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс", "Пн", "Вт", "Ср", "Чт", "Пт")[index],
                value = (value + if (sampleVersion % 2 == 0) 0f else listOf(4f, -3f, 5f, -2f, 7f, -4f, 3f, -5f, 6f, -2f, 4f, -3f)[index]).coerceAtLeast(1f)
            )
        }
    }
    val bars = remember(sampleVersion) {
        val values = listOf(42f, 68f, 54f, 82f, 61f, 94f, 73f)
        values.mapIndexed { index, value ->
            MakakaiChartEntry(
                listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")[index],
                (value + if (sampleVersion % 2 == 0) 0f else (index - 3) * 4f).coerceAtLeast(1f)
            )
        }
    }
    val donut = listOf(
        MakakaiChartEntry("Активность", 46f),
        MakakaiChartEntry("Отдых", 28f),
        MakakaiChartEntry("Работа", 18f),
        MakakaiChartEntry("Другое", 8f)
    )

    androidx.compose.foundation.lazy.LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text("Makakai Charts", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Плавные графики для приложений на Jetpack Compose.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        item {
            ChartCard(
                title = "Линейный график",
                subtitle = "Касание выбирает точку · плавная линия и градиент"
            ) {
                MakakaiLineChart(
                    points = linePoints,
                    modifier = Modifier.fillMaxWidth().height(190.dp),
                    animationsEnabled = animationsEnabled,
                    onPointSelected = { index, _ -> selectedPoint = index }
                )
                Text(
                    "${linePoints[selectedPoint.coerceIn(linePoints.indices)].label} · ${linePoints[selectedPoint.coerceIn(linePoints.indices)].value.toInt()}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
        item {
            ChartCard(
                title = "Столбчатый график",
                subtitle = "Закруглённые столбцы с последовательным появлением"
            ) {
                MakakaiBarChart(
                    entries = bars,
                    modifier = Modifier.fillMaxWidth().height(180.dp),
                    animationsEnabled = animationsEnabled
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    bars.forEach { entry ->
                        Text(
                            entry.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        item {
            ChartCard(
                title = "Кольцевая диаграмма",
                subtitle = "Анимированные сегменты и цвета темы"
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    MakakaiDonutChart(
                        entries = donut,
                        modifier = Modifier.size(190.dp),
                        animationsEnabled = animationsEnabled
                    )
                }
                donut.forEach { entry ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(entry.label, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("${entry.value.toInt()}%", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
        item {
            TextButton(onClick = { sampleVersion++ }) {
                Text("Изменить данные и посмотреть анимацию")
            }
        }
        item {
            Text(
                "Управление анимацией связано с общим переключателем Motion в настройках Showcase.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ChartCard(
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(title, style = MaterialTheme.typography.titleLarge)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            content()
        }
    }
}
