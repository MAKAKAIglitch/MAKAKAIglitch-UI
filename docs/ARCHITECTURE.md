# Architecture

## Product direction

MAKAKAIglitch UI is an Android-first design system and component library. The repository contains two deliverables:

1. **makakai-ui** — reusable UI primitives, tokens, themes, icons, and components.
2. **showcase** — a real Android app that demonstrates the library and exposes interactive controls.

The Showcase is not the library itself. Applications consume the library module as a Gradle dependency; the Showcase is its living catalogue and regression playground.

## Module boundaries

### `:makakai-ui`

- `theme/`: color schemes, typography, shapes, spacing, theme entry point.
- `components/`: branded wrappers and higher-level components.
- `icons/`: a consistent icon facade; avoid scattering icon-pack dependencies through consuming apps.
- `motion/`: shared animation specifications and opt-in motion helpers.

### `:showcase`

- Component catalogue with real interactive controls.
- Theme and appearance controls.
- Icon browser.
- Motion demonstrations.
- Example screens that can be used as visual regression references.

## Design principles

- **Compose-native:** public APIs are composable and state-hoisting friendly.
- **Customizable:** provide defaults, but expose meaningful overrides.
- **Accessible:** preserve semantics, touch targets, contrast, and system font scaling.
- **Predictable:** animations respect system animator settings and reduced-motion preferences where available.
- **Modular:** keep optional integrations out of the core when practical.
- **No fake controls:** every visible interactive element must perform its stated action.

## First design system: Makakai Material

Makakai Material uses Material 3 components and theming as a foundation. The brand layer owns its tokens, defaults, component wrappers, and motion language. It should not fork or reimplement Material primitives without a demonstrated need.

## Compatibility policy

Android is the only supported target in the initial releases. Windows and Web are future research items; no cross-platform compatibility is promised until a separate implementation is built and tested.

## API stability

- `0.x`: APIs may change.
- `1.0`: stable public component and theme contracts.
- Internal implementation details should remain internal unless consumers need them.
