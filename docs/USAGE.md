# Using MAKAKAIglitch UI

## Add the module

During development, include the library module in your Android project:

```kotlin
dependencies {
    implementation(project(":makakai-ui"))
}
```

For another repository, include the module as a Gradle composite/project dependency or publish a versioned artifact once the release process is established. Maven publication is intentionally not configured in 0.1.0.

## Apply the theme

```kotlin
import com.makakaiglitch.ui.theme.MakakaiTheme

@Composable
fun App() {
    MakakaiTheme(darkTheme = true, dynamicColor = true) {
        // Your application content
    }
}
```

## Use components

```kotlin
import com.makakaiglitch.ui.components.MakakaiButton
import com.makakaiglitch.ui.components.MakakaiCard

@Composable
fun ExampleScreen() {
    MakakaiCard {
        MakakaiButton(
            text = "Continue",
            onClick = { /* Handle the action */ }
        )
    }
}
```

The current public API is an early 0.x foundation and may change. The library currently includes a theme entry point, a small set of branded components, and a central icon facade. Check the source before depending on an API in a production app.

## Expressive surfaces and navigation

Use the expressive card variants when a screen needs consistent, reusable surface treatments:

```kotlin
MakakaiExpressiveCard(variant = MakakaiCardVariant.Tonal) {
    Text("Your content")
}
```

The available variants are `Filled`, `Tonal`, `Elevated`, and `Outlined`. For bottom navigation, keep the selected destination in your app state and pass it to the component:

```kotlin
MakakaiExpressiveNavigationBar(
    items = listOf(
        MakakaiNavigationItem("Home", Icons.Filled.Home),
        MakakaiNavigationItem("Settings", Icons.Filled.Settings)
    ),
    selectedIndex = selectedIndex,
    onItemSelected = { selectedIndex = it },
    animationsEnabled = true
)
```

The Showcase also uses directional spring transitions between pages. Its motion setting switches those transitions off and returns navigation-icon scaling to its resting state.

## Search and tactile feedback

The settings search component uses a filled Material surface, a spring size response, a search keyboard action and a clear affordance. Query state stays in the host app:

```kotlin
MakakaiSettingsSearchBar(
    query = query,
    onQueryChange = { query = it },
    placeholder = "Search"
)
```

For a button with tactile press feedback:

```kotlin
MakakaiExpressiveButton(
    text = "Continue",
    onClick = onContinue,
    animationsEnabled = motionEnabled
)
```

The same `animationsEnabled` option is available on the expressive navigation bar, expressive button, press-scale primitive and animated-visibility helper. Keep motion preference in app state and pass it down to components that animate.

## Expressive modal bottom sheet

The library provides a rounded Material 3 modal sheet. The host app controls when it is shown and owns the sheet state:

```kotlin
val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

if (sheetVisible) {
    MakakaiExpressiveBottomSheet(
        onDismissRequest = { sheetVisible = false },
        sheetState = sheetState
    ) {
        Text("Sheet content")
    }
}
```

The component uses the active theme's extra-large shape and surface colors. Keep the visibility flag in the screen that opens the sheet so dismissal and navigation remain predictable.

## Dynamic system colors

`MakakaiTheme` supports Android 12+ wallpaper-derived dynamic palettes. Dynamic colors are enabled by default and fall back to the library's light/dark palette on older Android versions:

```kotlin
MakakaiTheme(
    darkTheme = isSystemInDarkTheme(),
    dynamicColor = true
) {
    AppContent()
}
```

Set `dynamicColor = false` when an app needs a fixed brand palette. A supplied `primaryColor` overrides only the primary accent; when using Android dynamic colors, omit that override to preserve the complete system-derived accent palette.


## Layered acrylic surfaces

`MakakaiAcrylicSurface` uses Material 3 surface roles rather than the primary accent: a translucent `surface` base, a subtle `surfaceContainerHigh` tint, and `onSurface` content. The collapsible top bar and expressive bottom navigation use this treatment automatically, so their backgrounds follow the active light, dark, or Android dynamic palette instead of becoming accent-colored bars.

For a custom surface:

```kotlin
MakakaiAcrylicSurface(
    color = MaterialTheme.colorScheme.surface,
    tint = MaterialTheme.colorScheme.surfaceContainerHigh,
    contentColor = MaterialTheme.colorScheme.onSurface,
    colorAlpha = 0.75f,
    tintAlpha = 0.20f
) {
    Text("Acrylic content")
}
```

This is a lightweight layered-transparency treatment. It does not capture or blur the pixels behind the surface; a true backdrop blur is a separate rendering feature.


## Animated charts

The library includes native Jetpack Compose chart primitives. They do not add a third-party chart dependency:

- `MakakaiLineChart` — smooth cubic line, gradient area, grid and point selection.
- `MakakaiBarChart` — rounded bars with a staggered entrance.
- `MakakaiDonutChart` — animated ring segments with per-entry colors.

Example:

```kotlin
val points = listOf(
    MakakaiChartPoint("Mon", 18f),
    MakakaiChartPoint("Tue", 27f),
    MakakaiChartPoint("Wed", 23f)
)

MakakaiLineChart(
    points = points,
    modifier = Modifier.fillMaxWidth().height(180.dp),
    animationsEnabled = motionEnabled,
    onPointSelected = { index, point ->
        // Update the screen's selected-point state.
    }
)
```

Bar and donut charts use `MakakaiChartEntry(label, value, color)`. Data and selection state stay owned by the application. The Showcase includes a Charts page with interactive line selection and a sample-data refresh action.
