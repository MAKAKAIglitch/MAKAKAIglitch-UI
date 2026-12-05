# MAKAKAIglitch UI — design system

## Visual direction

The Android visual direction is **Material 3 Expressive**, with Pixel Player as a reference for the overall level of polish: rounded surfaces, strong hierarchy, dynamic color, responsive navigation, cohesive transitions, and small interactive details.

This is an independent design system. Pixel Player's source code, assets, branding, and proprietary portions are not copied.

The goal is not to imitate a music player. Its visual language is adapted into reusable patterns for settings, dashboards, media surfaces, utility apps, and ordinary application screens.

## Design principles

- **Expressive, not noisy:** large shapes and clear hierarchy, with color reserved for meaningful emphasis.
- **Motion is part of layout:** transitions explain where content came from and where it went.
- **Immediate feedback:** controls react on touch-down and remain interruptible.
- **One coherent system:** cards, lists, search, navigation, and sheets share shape and motion rules.
- **Performance first:** avoid expensive blur and per-frame work on scrolling surfaces.
- **Accessible by default:** touch targets, semantics, font scaling, contrast, and reduced motion are part of component design.

## Tokens

Keep visual decisions centralized. Components must use tokens rather than hard-coded values scattered across the codebase.

Initial token groups:

- **Color:** primary/accent, secondary, background, surface, elevated surface, outline, error, and their content colors.
- **Typography:** display, headline, title, body, and label roles.
- **Shape:** small, medium, large, extra-large, and pill.
- **Spacing:** compact, standard, comfortable, and large spacing steps.
- **Motion:** fast, standard, and emphasized durations; spatial, responsive, and expressive spring presets.

Light and dark color schemes are required. Dynamic system color should be optional; branded palettes remain deterministic.

## Components

The reusable catalogue is organized around:

- **Surfaces:** filled, tonal, elevated, and outlined cards.
- **Actions:** filled, tonal, outlined, text, and icon buttons.
- **Inputs:** text fields, search, checkbox, radio, slider, and switch.
- **Navigation:** app bars, navigation bars, tabs, and destination tiles.
- **Feedback:** progress indicators, snackbars, dialogs, and empty states.
- **Layout:** section headers, list rows, dividers, and responsive grids.
- **Motion:** shared press feedback, animated visibility, shared-axis navigation, and expandable surfaces.

Prefer Material 3 primitives underneath branded wrappers. Do not duplicate every Material API; expose useful, stable customization.

## Motion system

Motion should feel responsive and physical without making routine navigation sluggish.

- **Press:** a subtle scale/tonal response begins immediately and springs back on release.
- **Spatial transitions:** related surfaces move and resize with spring-based motion.
- **Content changes:** fade and size transitions keep updates understandable.
- **Stagger:** use small, bounded delays for groups entering together; never delay interaction.
- **Gestures:** drag, swipe, and sheet movement should track the finger and settle with velocity-aware springs.
- **Interruptibility:** a new interaction can retarget an animation without waiting for the previous one.
- **Reduced motion:** respect Android's system animation settings and provide a low-motion path.

Avoid blanket blur, oversized bounce, long transitions, and animations that block input. Motion must be profiled on mid-range devices.

## Showcase

Showcase is the live reference implementation for the design system. It must contain working interactions, not static mockups:

- a Pixel Player-inspired expressive dashboard;
- a searchable component catalogue;
- theme and shape controls;
- motion demonstrations;
- light/dark previews and component states.

## Icons

Use one consistent icon family and a central `MakakaiIcons` facade. The initial implementation may use the official Compose Material Icons Extended artifact for broad coverage. Keep icon names and usage examples in Showcase. Custom MAKAKAIglitch glyphs can be added later with original vector assets.

## Accessibility

- Preserve Material semantics and content descriptions.
- Maintain comfortable touch targets.
- Support font scaling and screen readers.
- Do not communicate state through color alone.
- Check contrast in both themes.
- Respect system animation settings.
