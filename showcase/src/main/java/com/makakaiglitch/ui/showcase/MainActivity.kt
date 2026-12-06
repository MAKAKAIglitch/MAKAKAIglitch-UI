package com.makakaiglitch.ui.showcase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalDensity
import com.makakaiglitch.ui.components.rememberMakakaiHapticFeedback
import com.makakaiglitch.ui.components.MakakaiButton
import com.makakaiglitch.ui.components.MakakaiCollapsibleTopBar
import com.makakaiglitch.ui.components.MakakaiExpandableCard
import com.makakaiglitch.ui.components.MakakaiCard
import com.makakaiglitch.ui.components.MakakaiSectionTitle
import com.makakaiglitch.ui.components.MakakaiSliderRow
import com.makakaiglitch.ui.components.MakakaiSwitchRow
import com.makakaiglitch.ui.components.MakakaiSettingsSearchBar
import com.makakaiglitch.ui.components.MakakaiSettingsCategoryTile
import com.makakaiglitch.ui.components.MakakaiSettingsRow
import com.makakaiglitch.ui.components.MakakaiExpressiveNavigationBar
import com.makakaiglitch.ui.components.MakakaiNavigationItem
import com.makakaiglitch.ui.components.MakakaiExpressiveCard
import com.makakaiglitch.ui.components.MakakaiCardVariant
import com.makakaiglitch.ui.components.MakakaiExpressiveButton
import com.makakaiglitch.ui.components.MakakaiExpressiveBottomSheet
import com.makakaiglitch.ui.components.MakakaiAnimatedVisibility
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
    ShowcaseDestination("Главная", MakakaiIcons.Home),
    ShowcaseDestination("Компоненты", MakakaiIcons.Widgets),
    ShowcaseDestination("Иконки", MakakaiIcons.IconCatalog),
    ShowcaseDestination("Темы", MakakaiIcons.Palette),
    ShowcaseDestination("Анимации", MakakaiIcons.AutoAwesome),
    ShowcaseDestination("Графики", MakakaiIcons.Motion)
)

private val navigationItems = destinations.map { MakakaiNavigationItem(it.title, it.icon) }

@Composable
@OptIn(ExperimentalMaterial3Api::class)
private fun ShowcaseApp() {
    val context = LocalContext.current
    val preferences = remember { context.getSharedPreferences("makakai-showcase", android.content.Context.MODE_PRIVATE) }
    var darkTheme by rememberSaveable { mutableStateOf(preferences.getBoolean("dark_theme", true)) }
    val pageHistory = remember { mutableStateListOf(0) }
    val selectedPage = pageHistory.last()
    val performHaptic = rememberMakakaiHapticFeedback()
    val navigateToPage: (Int) -> Unit = { destination ->
        if (destination != pageHistory.last()) pageHistory.add(destination)
    }
    BackHandler(enabled = pageHistory.size > 1) {
        performHaptic()
        pageHistory.removeAt(pageHistory.lastIndex)
    }
    var accentIndex by rememberSaveable { mutableIntStateOf(preferences.getInt("accent_index", 0).coerceIn(0, accentColors.lastIndex)) }
    var cornerRadius by rememberSaveable { mutableFloatStateOf(preferences.getFloat("corner_radius", 18f).coerceIn(4f, 32f)) }
    var motionEnabled by rememberSaveable { mutableStateOf(preferences.getBoolean("motion_enabled", true)) }
    var dynamicColor by rememberSaveable { mutableStateOf(preferences.getBoolean("dynamic_color", true)) }
    val animatedCornerRadius by animateFloatAsState(
        targetValue = cornerRadius,
        animationSpec = if (motionEnabled) {
            spring(stiffness = Spring.StiffnessMediumLow)
        } else {
            snap()
        },
        label = "showcaseCornerRadius"
    )
    val animatedAccentColor by animateColorAsState(
        targetValue = accentColors[accentIndex],
        animationSpec = if (motionEnabled) {
            spring(dampingRatio = 0.86f, stiffness = Spring.StiffnessMediumLow)
        } else {
            snap()
        },
        label = "showcaseAccentColor"
    )
    val collapseRangePx = with(LocalDensity.current) { 48.dp.toPx() }
    var collapseOffset by remember { mutableFloatStateOf(0f) }
    val collapseConnection = remember(collapseRangePx) {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                collapseOffset = (collapseOffset - available.y).coerceIn(0f, collapseRangePx)
                return Offset.Zero
            }
        }
    }

    MakakaiTheme(
        darkTheme = darkTheme,
        primaryColor = if (dynamicColor) null else animatedAccentColor,
        cornerRadius = animatedCornerRadius.dp,
        dynamicColor = dynamicColor
    ) {
        SharedTransitionLayout {
            val sharedTransitionScope = this
            Scaffold(
            modifier = Modifier.nestedScroll(collapseConnection),
            topBar = {
                MakakaiCollapsibleTopBar(
                    title = destinations[selectedPage].title,
                    subtitle = "MAKAKAIglitch UI",
                    collapseFraction = if (collapseRangePx == 0f) 0f else collapseOffset / collapseRangePx,
                    expandedHeight = 112.dp,
                    collapsedHeight = 64.dp
                )
            },
            bottomBar = {
                with(sharedTransitionScope) {
                    MakakaiExpressiveNavigationBar(
                        modifier = Modifier.renderInSharedTransitionScopeOverlay(zIndexInOverlay = 1f),
                        items = navigationItems,
                        selectedIndex = selectedPage,
                        onItemSelected = navigateToPage,
                        animationsEnabled = motionEnabled
                    )
                }
            }
        ) { innerPadding ->
            AnimatedContent(
                targetState = selectedPage,
                transitionSpec = {
                    if (!motionEnabled) {
                        EnterTransition.None togetherWith ExitTransition.None
                    } else {
                        val direction = if (targetState > initialState) 1 else -1
                        (
                            fadeIn(animationSpec = spring(dampingRatio = 0.86f, stiffness = Spring.StiffnessMediumLow)) +
                                slideInHorizontally(
                                    initialOffsetX = { direction * it / 14 },
                                    animationSpec = spring(dampingRatio = 0.86f, stiffness = Spring.StiffnessMediumLow)
                                )
                            ) togetherWith (
                            fadeOut(animationSpec = tween(110)) +
                                slideOutHorizontally(
                                    targetOffsetX = { -direction * it / 20 },
                                    animationSpec = tween(170)
                                )
                            )
                    }
                },
                label = "showcase-page",
                modifier = Modifier.fillMaxSize().padding(innerPadding)
            ) { page ->
                when (page) {
                    0 -> HomePage(onOpenPage = navigateToPage, animationsEnabled = motionEnabled, sharedTransitionScope = sharedTransitionScope, animatedVisibilityScope = this)
                    1 -> ComponentsPage(motionEnabled, sharedTransitionScope, this)
                    2 -> IconsPage(motionEnabled, sharedTransitionScope, this)
                    3 -> ThemesPage(
                        darkTheme = darkTheme,
                        onDarkThemeChange = {
                            darkTheme = it
                            preferences.edit().putBoolean("dark_theme", it).apply()
                        },
                        accentIndex = accentIndex,
                        onAccentChange = {
                            accentIndex = it
                            preferences.edit().putInt("accent_index", it).apply()
                        },
                        cornerRadius = cornerRadius,
                        onCornerRadiusChange = {
                            cornerRadius = it
                            preferences.edit().putFloat("corner_radius", it).apply()
                        },
                        motionEnabled = motionEnabled,
                        onMotionChange = {
                            motionEnabled = it
                            preferences.edit().putBoolean("motion_enabled", it).apply()
                        },
                        dynamicColor = dynamicColor,
                        sharedTransitionScope = sharedTransitionScope,
                        animatedVisibilityScope = this,
                        onDynamicColorChange = {
                            dynamicColor = it
                            preferences.edit().putBoolean("dynamic_color", it).apply()
                        }
                    )
                    4 -> MotionPage(enabled = motionEnabled, sharedTransitionScope = sharedTransitionScope, animatedVisibilityScope = this)
                    else -> ChartsPage(animationsEnabled = motionEnabled)
                }
            }
        }
        }
    }
}

private val accentColors = listOf(
    Color(0xFF315DCE),
    Color(0xFF6750A4),
    Color(0xFF006B5F),
    Color(0xFFB3261E),
    Color(0xFF9A4778),
    Color(0xFF526600)
)

@Composable
private fun HomePage(
    onOpenPage: (Int) -> Unit,
    animationsEnabled: Boolean,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope
) {
    var query by rememberSaveable { mutableStateOf("") }
    var tapCount by rememberSaveable { mutableIntStateOf(0) }

    val categories = listOf(
        Triple("Компоненты", "Кнопки, карточки и поля", MakakaiIcons.Widgets),
        Triple("Темы", "Цвета и оформление", MakakaiIcons.Palette),
        Triple("Иконки", "Каталог значков", MakakaiIcons.AutoAwesome),
        Triple("Анимации", "Движение и переходы", MakakaiIcons.Star),
        Triple("Графики", "Плавные линии и диаграммы", MakakaiIcons.Motion)
    )
    val filteredCategories = categories.filter {
        it.first.contains(query, ignoreCase = true) ||
            it.second.contains(query, ignoreCase = true)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(
            start = 20.dp, top = 24.dp, end = 20.dp, bottom = 28.dp
        ),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(
                    "MAKAKAIglitch",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text("Твой интерфейс.", style = MaterialTheme.typography.headlineLarge)
                Text(
                    "Material 3 Expressive · Android UI Kit",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        item {
            MakakaiSettingsSearchBar(
                query = query,
                onQueryChange = { query = it },
                placeholder = "Найти раздел или компонент",
                animationsEnabled = animationsEnabled
            )
        }
        if (query.isBlank()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.extraLarge,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            "PIXEL-INSPIRED DESIGN",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            "Интерфейс, который чувствуется.",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            "Выразительные формы, живые поверхности и плавные переходы — в единой системе компонентов.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        MakakaiButton(
                            text = "Открыть компоненты",
                            onClick = { onOpenPage(1) }
                        )
                    }
                }
            }
            item {
                MakakaiSectionTitle(
                    title = "Исследуй интерфейс",
                    subtitle = "Основные разделы библиотеки"
                )
            }
        }
        item {
            AnimatedContent(
                targetState = filteredCategories,
                transitionSpec = {
                    if (!animationsEnabled) {
                        EnterTransition.None togetherWith ExitTransition.None
                    } else {
                        fadeIn(animationSpec = spring(dampingRatio = 0.82f)) togetherWith
                            fadeOut(animationSpec = tween(110))
                    }
                },
                label = "home-search-results"
            ) { results ->
                if (results.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        results.chunked(2).forEach { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                pair.forEach { (title, subtitle, icon) ->
                                    val destination = when (title) {
                                        "Компоненты" -> 1
                                        "Темы" -> 3
                                        "Иконки" -> 2
                                        "Графики" -> 5
                                        else -> 4
                                    }
                                    with(sharedTransitionScope) {
                                        MakakaiSettingsCategoryTile(
                                            title = title,
                                            subtitle = subtitle,
                                            icon = icon,
                                            modifier = Modifier.weight(1f).sharedBounds(
                                                rememberSharedContentState(key = "destination-$destination"),
                                                animatedVisibilityScope = animatedVisibilityScope,
                                                enter = fadeIn(spring(dampingRatio = 0.82f)),
                                                exit = fadeOut(tween(120)),
                                                resizeMode = SharedTransitionScope.ResizeMode.scaleToBounds()
                                            ),
                                            animationsEnabled = animationsEnabled,
                                            onClick = { onOpenPage(destination) }
                                        )
                                    }
                                }
                                if (pair.size == 1) Spacer(Modifier.weight(1f))
                            }
                        }
                    }
                } else {
                    Text(
                        "Ничего не найдено",
                        modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        if (query.isBlank()) {
            item {
                MakakaiSectionTitle(
                    title = "Недавно открыто",
                    subtitle = "Быстрый доступ к демонстрациям"
                )
            }
            item {
                Card(
                    shape = MaterialTheme.shapes.extraLarge,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    )
                ) {
                    MakakaiSettingsRow(
                        title = "Motion playground",
                        description = "Пружины, масштабирование и появление контента",
                        icon = MakakaiIcons.AutoAwesome,
                        onClick = { onOpenPage(4) },
                        animationsEnabled = animationsEnabled
                    )
                    androidx.compose.material3.HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
                    )
                    MakakaiSettingsRow(
                        title = "Theme editor",
                        description = "Палитра, форма и поведение интерфейса",
                        icon = MakakaiIcons.Palette,
                        onClick = { onOpenPage(3) },
                        animationsEnabled = animationsEnabled
                    )
                }
            }
            item {
                MakakaiCard(animationsEnabled = animationsEnabled) {
                    Text("Интерактивная демонстрация", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Нажатий: $tapCount",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    MakakaiButton(
                        text = "Проверить отклик",
                        onClick = { tapCount++ },
                        animationsEnabled = animationsEnabled
                    )
                }
            }
        }
    }
}

@Composable
private fun DestinationHeader(
    destination: Int,
    title: String,
    subtitle: String,
    icon: ImageVector,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope
) {
    with(sharedTransitionScope) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .sharedBounds(
                    rememberSharedContentState(key = "destination-$destination"),
                    animatedVisibilityScope = animatedVisibilityScope,
                    enter = fadeIn(spring(dampingRatio = 0.82f)),
                    exit = fadeOut(tween(120)),
                    resizeMode = SharedTransitionScope.ResizeMode.scaleToBounds()
                ),
            shape = MaterialTheme.shapes.extraLarge,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.10f)
                ) {
                    androidx.compose.material3.Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(12.dp).size(28.dp)
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(title, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.78f))
                }
            }
        }
    }
}

@Composable
private fun ComponentsPage(animationsEnabled: Boolean, sharedTransitionScope: SharedTransitionScope, animatedVisibilityScope: AnimatedVisibilityScope) {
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
        item { DestinationHeader(1, "Компоненты", "Кнопки, карточки и поля", MakakaiIcons.Widgets, sharedTransitionScope, animatedVisibilityScope) }
        item { MakakaiSectionTitle("Компоненты", subtitle = "Интерактивные элементы библиотеки") }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Expressive surfaces", style = MaterialTheme.typography.titleMedium)
                MakakaiExpressiveCard(variant = MakakaiCardVariant.Filled, animationsEnabled = animationsEnabled) {
                    Text("Filled", style = MaterialTheme.typography.titleMedium)
                    Text("Спокойная базовая поверхность")
                }
                MakakaiExpressiveCard(variant = MakakaiCardVariant.Tonal, animationsEnabled = animationsEnabled) {
                    Text("Tonal", style = MaterialTheme.typography.titleMedium)
                    Text("Мягкий цветовой акцент")
                }
                MakakaiExpressiveCard(variant = MakakaiCardVariant.Elevated, animationsEnabled = animationsEnabled) {
                    Text("Elevated", style = MaterialTheme.typography.titleMedium)
                    Text("Лёгкое визуальное отделение")
                }
                MakakaiExpressiveCard(variant = MakakaiCardVariant.Outlined, animationsEnabled = animationsEnabled) {
                    Text("Outlined", style = MaterialTheme.typography.titleMedium)
                    Text("Тонкая контурная поверхность")
                }
                MakakaiExpressiveButton(
                    text = "Проверить spring-нажатие · $clicks",
                    onClick = { clicks++ },
                    modifier = Modifier.fillMaxWidth(),
                    animationsEnabled = animationsEnabled
                )
            }
        }
        item {
            MakakaiCard(animationsEnabled = animationsEnabled) {
                Text("Кнопки", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(10.dp))
                MakakaiButton(text = "Основная кнопка · $clicks", onClick = { clicks++ }, animationsEnabled = animationsEnabled)
                Spacer(Modifier.height(8.dp))
                MakakaiButton(
                    text = "Сбросить счётчик",
                    onClick = { clicks = 0 },
                    animationsEnabled = animationsEnabled
                )
            }
        }
        item {
            MakakaiCard(animationsEnabled = animationsEnabled) {
                Text("Переключатели", style = MaterialTheme.typography.titleMedium)
                MakakaiSwitchRow(
                    title = "Демонстрационный режим",
                    description = "Переключатель с реальным состоянием",
                    checked = enabled,
                    onCheckedChange = { enabled = it },
                    animationsEnabled = animationsEnabled
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = checked, onCheckedChange = { checked = it })
                    Text("Согласен с настройкой")
                }
            }
        }
        item {
            MakakaiCard(animationsEnabled = animationsEnabled) {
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
            MakakaiCard(animationsEnabled = animationsEnabled) {
                MakakaiSliderRow(
                    title = "Значение",
                    value = sliderValue,
                    onValueChange = { sliderValue = it },
                    valueRange = 0f..100f,
                    animationsEnabled = animationsEnabled
                )
            }
        }
    }
}

@Composable
private fun IconsPage(animationsEnabled: Boolean, sharedTransitionScope: SharedTransitionScope, animatedVisibilityScope: AnimatedVisibilityScope) {
    var query by rememberSaveable { mutableStateOf("") }
    val icons = listOf(
        "Add" to MakakaiIcons.Add,
        "ArrowBack" to MakakaiIcons.ArrowBack,
        "ArrowForward" to MakakaiIcons.ArrowForward,
        "Build" to MakakaiIcons.Build,
        "Check" to MakakaiIcons.Check,
        "Close" to MakakaiIcons.Close,
        "Delete" to MakakaiIcons.Delete,
        "Download" to MakakaiIcons.Download,
        "Edit" to MakakaiIcons.Edit,
        "Favorite" to MakakaiIcons.Favorite,
        "Home" to MakakaiIcons.Home,
        "Info" to MakakaiIcons.Info,
        "LocationOn" to MakakaiIcons.LocationOn,
        "Menu" to MakakaiIcons.Menu,
        "MoreVert" to MakakaiIcons.MoreVert,
        "Notifications" to MakakaiIcons.Notifications,
        "Palette" to MakakaiIcons.Themes,
        "Search" to MakakaiIcons.Search,
        "Settings" to MakakaiIcons.Settings,
        "Share" to MakakaiIcons.Share,
        "Star" to MakakaiIcons.Star,
        "Visibility" to MakakaiIcons.Visibility,
        "Widgets" to MakakaiIcons.Components,
        "Wifi" to MakakaiIcons.Wifi,
        "Warning" to MakakaiIcons.Warning,
        "Motion" to MakakaiIcons.Motion,
        "DarkMode" to MakakaiIcons.DarkMode
    )
    val filteredIcons = icons.filter { it.first.contains(query, ignoreCase = true) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item { DestinationHeader(2, "Иконки", "Каталог значков", MakakaiIcons.IconCatalog, sharedTransitionScope, animatedVisibilityScope) }
        item { MakakaiSectionTitle("Иконки", subtitle = "${icons.size} значков · поиск по названию") }
        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Найти иконку") },
                leadingIcon = { androidx.compose.material3.Icon(MakakaiIcons.Search, contentDescription = null) },
                singleLine = true
            )
        }
        items(items = filteredIcons, key = { it.first }) { (name, icon) ->
            AnimatedVisibility(
                visible = true,
                enter = if (animationsEnabled) fadeIn(spring()) + slideInVertically(
                    initialOffsetY = { it / 8 },
                    animationSpec = spring(dampingRatio = 0.82f, stiffness = Spring.StiffnessMediumLow)
                ) else EnterTransition.None,
                exit = if (animationsEnabled) fadeOut(tween(100)) else ExitTransition.None
            ) {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                    Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        androidx.compose.material3.Icon(
                            icon,
                            contentDescription = name,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                    Text(name, style = MaterialTheme.typography.titleSmall)
                    Spacer(Modifier.weight(1f))
                    TextButton(onClick = { query = name }, content = { Text("Выбрать") })
                    }
                }
            }
        }
        if (filteredIcons.isEmpty()) {
            item { Text("Ничего не найдено", color = MaterialTheme.colorScheme.onSurfaceVariant) }
        }
        item {
            Text(
                "Каталог собран на базе Material Icons Extended. Названия иконок доступны через MakakaiIcons или напрямую через Compose Material Icons.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun ThemesPage(
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    accentIndex: Int,
    onAccentChange: (Int) -> Unit,
    cornerRadius: Float,
    onCornerRadiusChange: (Float) -> Unit,
    motionEnabled: Boolean,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onMotionChange: (Boolean) -> Unit,
    dynamicColor: Boolean,
    onDynamicColorChange: (Boolean) -> Unit
) {
    val accentNames = listOf("Blue", "Violet", "Teal", "Red", "Rose", "Lime")
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { DestinationHeader(3, "Темы", "Цвета и оформление", MakakaiIcons.Palette, sharedTransitionScope, animatedVisibilityScope) }
        item { MakakaiSectionTitle("Редактор темы", subtitle = "Изменения применяются сразу и сохраняются на устройстве") }
        item {
            MakakaiCard(animationsEnabled = motionEnabled) {
                Text("Цвет акцента", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Выбери фирменный цвет для кнопок и активных элементов. При включённых динамических цветах используется палитра Android.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(Modifier.height(10.dp))
                accentNames.forEachIndexed { index, name ->
                    val selected = accentIndex == index
                    val selectionScale by animateFloatAsState(
                        targetValue = if (motionEnabled && selected) 1.015f else 1f,
                        animationSpec = if (motionEnabled) spring(dampingRatio = 0.82f) else snap(),
                        label = "accent-option-$index"
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .graphicsLayer {
                                scaleX = selectionScale
                                scaleY = selectionScale
                            }
                            .clickable { onAccentChange(index) }
                            .padding(vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Card(
                                modifier = Modifier.height(30.dp).weight(0.1f),
                                colors = CardDefaults.cardColors(containerColor = accentColors[index])
                            ) { }
                            Text(name)
                        }
                        AnimatedVisibility(
                            visible = accentIndex == index,
                            enter = if (motionEnabled) androidx.compose.animation.fadeIn(spring()) + scaleIn(spring()) else EnterTransition.None,
                            exit = if (motionEnabled) androidx.compose.animation.fadeOut(spring()) + scaleOut(spring()) else ExitTransition.None
                        ) {
                            Text("Выбрано", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
        }
        item {
            MakakaiCard(animationsEnabled = motionEnabled) {
                Text("Форма компонентов", style = MaterialTheme.typography.titleMedium)
                MakakaiSliderRow(
                    title = "Общий радиус скругления",
                    value = cornerRadius,
                    onValueChange = onCornerRadiusChange,
                    valueRange = 4f..32f,
                    animationsEnabled = motionEnabled
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MakakaiButton("Сдержанный", onClick = { onCornerRadiusChange(10f) }, animationsEnabled = motionEnabled)
                    MakakaiButton("Мягкий", onClick = { onCornerRadiusChange(24f) }, animationsEnabled = motionEnabled)
                }
            }
        }
        item {
            MakakaiCard(animationsEnabled = motionEnabled) {
                Text("Поведение", style = MaterialTheme.typography.titleMedium)
                MakakaiSwitchRow(
                    title = "Тёмная тема",
                    description = "Переключает всю демонстрацию",
                    checked = darkTheme,
                    onCheckedChange = onDarkThemeChange,
                    animationsEnabled = motionEnabled
                )
                MakakaiSwitchRow(
                    title = "Анимации",
                    description = "Включает демонстрационные переходы",
                    checked = motionEnabled,
                    onCheckedChange = onMotionChange,
                    animationsEnabled = motionEnabled
                )
                MakakaiSwitchRow(
                    title = "Динамические цвета",
                    description = "Использует палитру Android 12+",
                    checked = dynamicColor,
                    onCheckedChange = onDynamicColorChange,
                    animationsEnabled = motionEnabled
                )
            }
        }
        item {
            MakakaiCard(animationsEnabled = motionEnabled) {
                Text("Предпросмотр", style = MaterialTheme.typography.titleMedium)
                Text("Так будут выглядеть компоненты с текущими настройками.")
                Spacer(Modifier.height(10.dp))
                MakakaiButton("Основное действие", onClick = {}, animationsEnabled = motionEnabled)
                Spacer(Modifier.height(8.dp))
                androidx.compose.material3.OutlinedButton(onClick = {}) { Text("Вторичное действие") }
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MotionPage(enabled: Boolean, sharedTransitionScope: SharedTransitionScope, animatedVisibilityScope: AnimatedVisibilityScope) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    var sheetVisible by rememberSaveable { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scale by animateFloatAsState(
        targetValue = if (!enabled || expanded) 1f else 0.82f,
        animationSpec = if (enabled) spring(stiffness = 420f) else androidx.compose.animation.core.snap(),
        label = "demo-scale"
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { DestinationHeader(4, "Анимации", "Движение и переходы", MakakaiIcons.AutoAwesome, sharedTransitionScope, animatedVisibilityScope) }
        item { MakakaiSectionTitle("Анимации", subtitle = "Небольшие переходы, которые объясняют изменение состояния") }
        item {
            MakakaiCard(animationsEnabled = enabled) {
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
                    onClick = { expanded = !expanded },
                    animationsEnabled = enabled
                )
                MakakaiAnimatedVisibility(visible = expanded, animationsEnabled = enabled) {
                    Text(
                        "Состояние изменилось — контент появился с анимацией.",
                        modifier = Modifier.padding(top = 12.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        item {
            MakakaiExpandableCard(
                title = "Expandable card",
                subtitle = "Плавное раскрытие содержимого",
                expanded = expanded,
                onExpandedChange = { expanded = it },
                animationsEnabled = enabled
            ) {
                Text(
                    "Контент раскрывается через spring-анимацию и остаётся управляемым состоянием экрана.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        item {
            MakakaiExpressiveCard(
                variant = MakakaiCardVariant.Tonal,
                animationsEnabled = enabled
            ) {
                Text("Bottom sheet", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Модальная панель с общей формой и цветами темы.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(12.dp))
                MakakaiExpressiveButton(
                    text = "Открыть панель",
                    onClick = { sheetVisible = true },
                    animationsEnabled = enabled,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
    if (sheetVisible) {
        MakakaiExpressiveBottomSheet(
            onDismissRequest = { sheetVisible = false },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Панель MAKAKAIglitch", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Контент панели использует типографику, форму и цвета текущей темы.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                MakakaiButton(
                    text = "Закрыть",
                    onClick = { sheetVisible = false },
                    animationsEnabled = enabled
                )
            }
        }
    }
}
