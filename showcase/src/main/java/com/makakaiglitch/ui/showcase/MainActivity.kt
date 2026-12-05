package com.makakaiglitch.ui.showcase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.makakaiglitch.ui.components.MakakaiButton
import com.makakaiglitch.ui.components.MakakaiCard
import com.makakaiglitch.ui.components.MakakaiSectionTitle
import com.makakaiglitch.ui.components.MakakaiSliderRow
import com.makakaiglitch.ui.components.MakakaiSwitchRow
import com.makakaiglitch.ui.icons.MakakaiIcons
import com.makakaiglitch.ui.theme.MakakaiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShowcaseApp()
        }
    }
}

private data class ShowcaseDestination(
    val title: String,
    val icon: ImageVector
)

private val destinations = listOf(
    ShowcaseDestination("Главная", Icons.Filled.Home),
    ShowcaseDestination("Компоненты", Icons.Filled.Widgets),
    ShowcaseDestination("Иконки", MakakaiIcons.IconCatalog),
    ShowcaseDestination("Темы", Icons.Filled.Palette),
    ShowcaseDestination("Анимации", Icons.Filled.AutoAwesome)
)

@Composable
private fun ShowcaseApp() {
    var darkTheme by rememberSaveable { mutableStateOf(true) }
    var selectedPage by rememberSaveable { mutableIntStateOf(0) }

    MakakaiTheme(darkTheme = darkTheme) {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    destinations.forEachIndexed { index, destination ->
                        NavigationBarItem(
                            selected = selectedPage == index,
                            onClick = { selectedPage = index },
                            icon = { androidx.compose.material3.Icon(destination.icon, contentDescription = destination.title) },
                            label = { Text(destination.title) }
                        )
                    }
                }
            }
        ) { innerPadding ->
            AnimatedContent(
                targetState = selectedPage,
                label = "showcase-page",
                modifier = Modifier.fillMaxSize().padding(innerPadding)
            ) { page ->
                when (page) {
                    0 -> HomePage(onOpenComponents = { selectedPage = 1 })
                    1 -> ComponentsPage()
                    2 -> IconsPage()
                    3 -> ThemesPage(darkTheme = darkTheme, onDarkThemeChange = { darkTheme = it })
                    else -> MotionPage()
                }
            }
        }
    }
}

@Composable
private fun HomePage(onOpenComponents: () -> Unit) {
    var tapCount by rememberSaveable { mutableIntStateOf(0) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("MAKAKAIglitch UI", style = MaterialTheme.typography.headlineMedium)
            Text(
                "Твоя библиотека интерфейсов для Android",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        item {
            MakakaiCard {
                Text("Makakai Material", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Первый стиль библиотеки: Material 3 с собственной палитрой, формами и компонентами.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(14.dp))
                MakakaiButton(text = "Открыть компоненты", onClick = onOpenComponents)
            }
        }
        item {
            MakakaiCard {
                Text("Проверка нажатий", style = MaterialTheme.typography.titleMedium)
                Text("Нажатий: $tapCount", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(8.dp))
                MakakaiButton(text = "Нажми меня", onClick = { tapCount++ })
            }
        }
        item {
            MakakaiSectionTitle(
                title = "Версия 0.1.0",
                subtitle = "Фундамент проекта находится в разработке"
            )
        }
    }
}

@Composable
private fun ComponentsPage() {
    var enabled by rememberSaveable { mutableStateOf(true) }
    var checked by rememberSaveable { mutableStateOf(true) }
    var sliderValue by rememberSaveable { mutableFloatStateOf(42f) }
    var input by rememberSaveable { mutableStateOf("") }
    var clicks by rememberSaveable { mutableIntStateOf(0) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { MakakaiSectionTitle("Компоненты", "Интерактивные элементы библиотеки") }
        item {
            MakakaiCard {
                Text("Кнопки", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(10.dp))
                MakakaiButton(text = "Основная кнопка · $clicks", onClick = { clicks++ })
                Spacer(Modifier.height(8.dp))
                Button(onClick = { clicks = 0 }) { Text("Сбросить счётчик") }
            }
        }
        item {
            MakakaiCard {
                Text("Переключатели", style = MaterialTheme.typography.titleMedium)
                MakakaiSwitchRow(
                    title = "Демонстрационный режим",
                    description = "Переключатель с реальным состоянием",
                    checked = enabled,
                    onCheckedChange = { enabled = it }
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = checked, onCheckedChange = { checked = it })
                    Text("Согласен с настройкой")
                }
            }
        }
        item {
            MakakaiCard {
                Text("Поле ввода", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Текст") },
                    singleLine = true
                )
                if (input.isNotBlank()) {
                    Text("Введено: $input", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        item {
            MakakaiCard {
                MakakaiSliderRow(
                    title = "Значение",
                    value = sliderValue,
                    onValueChange = { sliderValue = it },
                    valueRange = 0f..100f
                )
            }
        }
    }
}

@Composable
private fun IconsPage() {
    val icons = listOf(
        "Home" to MakakaiIcons.Home,
        "Components" to MakakaiIcons.Components,
        "Themes" to MakakaiIcons.Themes,
        "Motion" to MakakaiIcons.Motion,
        "Dark mode" to MakakaiIcons.DarkMode
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item { MakakaiSectionTitle("Иконки", "Единая точка доступа к используемым значкам") }
        items(icons) { (name, icon) ->
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    androidx.compose.material3.Icon(icon, contentDescription = name)
                    Text(name, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
        item {
            Text(
                "Сейчас используется Compose Material Icons Extended. Собственные векторные иконки MAKAKAIglitch добавим отдельным набором.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun ThemesPage(darkTheme: Boolean, onDarkThemeChange: (Boolean) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { MakakaiSectionTitle("Темы", "Настройки внешнего вида Showcase") }
        item {
            MakakaiCard {
                MakakaiSwitchRow(
                    title = "Тёмная тема",
                    description = "Переключает всю демонстрацию между светлой и тёмной палитрой",
                    checked = darkTheme,
                    onCheckedChange = onDarkThemeChange
                )
            }
        }
        item {
            MakakaiCard {
                Text("Цветовая схема", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(12.dp))
                ColorSample("Primary", MaterialTheme.colorScheme.primary)
                ColorSample("Secondary", MaterialTheme.colorScheme.secondary)
                ColorSample("Surface", MaterialTheme.colorScheme.surfaceVariant)
                ColorSample("Accent container", MaterialTheme.colorScheme.primaryContainer)
            }
        }
    }
}

@Composable
private fun ColorSample(label: String, color: androidx.compose.ui.graphics.Color) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            modifier = Modifier.height(28.dp).weight(0.35f),
            colors = CardDefaults.cardColors(containerColor = color)
        ) { }
        Text(label, modifier = Modifier.weight(0.65f))
    }
}

@Composable
private fun MotionPage() {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (expanded) 1f else 0.82f,
        animationSpec = spring(stiffness = 420f),
        label = "demo-scale"
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { MakakaiSectionTitle("Анимации", "Небольшие переходы, которые объясняют изменение состояния") }
        item {
            MakakaiCard {
                Text("Масштабирование", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(20.dp))
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Card(
                        modifier = Modifier.fillMaxWidth(0.82f).graphicsLayer {
                            scaleX = scale
                            scaleY = scale
                        },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxWidth().padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "Makakai Motion",
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                style = MaterialTheme.typography.titleLarge
                            )
                        }
                    }
                }
                Spacer(Modifier.height(18.dp))
                MakakaiButton(
                    text = if (expanded) "Уменьшить" else "Увеличить",
                    onClick = { expanded = !expanded }
                )
                AnimatedVisibility(visible = expanded) {
                    Text(
                        "Состояние изменилось — контент появился с анимацией.",
                        modifier = Modifier.padding(top = 12.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
