# MAKAKAIglitch Motion System

The motion system provides reusable motion behavior for Android Compose applications. It is an independent implementation informed by common Material 3 interaction patterns.

## Shared motion tokens

Use `com.makakaiglitch.ui.motion.MakakaiMotion` for consistent spring behavior:

- `FastDurationMillis`, `StandardDurationMillis`, `EmphasizedDurationMillis` describe the intended timing tiers.
- `spatial<T>()` is the default spring for surfaces that resize or move.
- `responsive<T>()` is a firmer spring for quick control feedback.
- `expressive<T>()` is a softer spring for prominent expressive transitions.
- `spec(animationsEnabled, animated)` switches to an immediate snap when the host app disables motion.

Prefer these shared presets over component-specific spring constants.

## Collapsible top bar

`MakakaiCollapsibleTopBar` accepts a normalized collapse fraction:

- `0f`: expanded title and optional subtitle.
- `1f`: compact title with the subtitle faded out.
- Values between them continuously interpolate the title scale, vertical position, subtitle alpha, and bar height.

Example:

```kotlin
val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

Scaffold(
    modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
    topBar = {
        MakakaiCollapsibleTopBar(
            title = "Library",
            subtitle = "Your collection",
            collapseFraction = scrollBehavior.state.collapsedFraction
        )
    }
) { innerPadding ->
    LazyColumn(contentPadding = innerPadding) {
        // Screen content
    }
}
```

The collapse fraction is applied directly rather than animated a second time. This keeps the header synchronized with the user's scroll gesture.

## Sliders

`MakakaiSliderRow` animates externally supplied value changes. While the user is dragging, it uses the live slider value directly so the thumb stays under the finger. The displayed value remains synchronized with the animated presentation.

## Expandable surfaces

`MakakaiExpandableCard` provides a controlled expanded state with spring-based size and visibility transitions. Cards, settings rows, and section content use `animateContentSize` with the shared spatial spring. Components that expose `animationsEnabled` can use `MakakaiMotion.spec(...)` to switch to immediate state changes when the app's motion preference is disabled. Keep transitions interruptible and avoid animating layout properties on every frame when a graphics-layer transform is sufficient.

## Design constraints

- Gestures must track the finger without visible lag.
- Preserve Material semantics and accessibility behavior.
- Keep motion interruptible when a new state arrives.
- Respect app-level reduced-motion preferences when adding new animated components.
- Avoid blur-heavy effects and unnecessary per-frame work.
- The implementation is original and does not include Pixel Player source code or assets.
