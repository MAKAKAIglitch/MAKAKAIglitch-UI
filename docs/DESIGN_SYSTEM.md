# Makakai Material — design system

## Positioning

A recognizable, practical interpretation of Material 3: familiar interaction patterns, more deliberate visual hierarchy, consistent spacing, and MAKAKAIglitch-owned defaults.

## Tokens

Keep visual decisions centralized. Components must use tokens rather than hard-coded values scattered across the codebase.

Initial token groups:

- **Color:** primary/accent, secondary, background, surface, elevated surface, outline, error, and their content colors.
- **Typography:** display, headline, title, body, and label roles.
- **Shape:** small, medium, large, extra-large, and pill.
- **Spacing:** compact, standard, comfortable, and large spacing steps.
- **Motion:** short, standard, and expressive durations with consistent easing.

The first implementation should provide light and dark color schemes. Dynamic system color can be an optional mode later; branded palettes remain deterministic.

## Components

Initial catalogue:

- Buttons: filled, tonal, outlined, text, and icon.
- Cards: elevated, filled, and outlined.
- Inputs: text field, search field, checkbox, radio, and switch.
- Navigation: navigation bar, tabs, and app bar.
- Feedback: progress indicators, snackbars, and dialogs.
- Layout: section headers, list rows, dividers, and empty states.

Prefer Material 3 primitives underneath branded wrappers. Do not duplicate every Material API; expose only useful, stable customization.

## Icons

Use one consistent icon family and a central `MakakaiIcons` facade. The initial implementation may use the official Compose Material Icons Extended artifact for broad coverage. Keep icon names and usage examples in the Showcase. Custom MAKAKAIglitch glyphs can be added later with original vector assets.

## Motion

Motion should explain state changes, not decorate every frame.

- Press feedback: subtle scale or tonal response.
- Content: fade/slide for meaningful entry and exit.
- Expand/collapse: animate size and content visibility.
- Navigation: consistent transitions.
- Loading: use established progress indicators.

All motion should be brief, interruptible, and configurable. Avoid excessive bounce, long transitions, and animations that block input.

## Accessibility

- Preserve Material semantics and content descriptions.
- Maintain comfortable touch targets.
- Support font scaling and screen readers.
- Do not communicate state through color alone.
- Check contrast in both themes.
- Respect system animation settings.
