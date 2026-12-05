# MAKAKAIglitch UI

**Android-first UI component library and interactive Showcase.**

MAKAKAIglitch UI is a reusable Kotlin + Jetpack Compose design system. Its first visual system, **Makakai Material**, builds on Material 3 while introducing its own tokens, component defaults, icon layer, and motion guidelines.

> Current stage: **0.1.0 — foundation in progress**. APIs and visuals may change before 1.0.

## Repository layout

- `makakai-ui/` — reusable Android UI library.
- `showcase/` — interactive app for exploring components, themes, icons, and motion.
- `docs/` — architecture, design rules, roadmap, and build instructions.

## Goals

- Reusable components with sensible defaults and explicit customization.
- Light and dark themes with centralized design tokens.
- Consistent icons and accessible interaction states.
- Motion that is useful, restrained, and configurable.
- A Showcase app where controls are real and state changes are visible.
- Android first; other platforms are future work, not a current compatibility promise.

## Build

Open the repository root in a compatible Android Studio version and sync Gradle. See [docs/BUILDING.md](docs/BUILDING.md) for toolchain details and build commands.

The Showcase application module is `:showcase`. The reusable library module is `:makakai-ui`.

## Documentation

- [Architecture](docs/ARCHITECTURE.md)
- [Design system](docs/DESIGN_SYSTEM.md)
- [Roadmap](docs/ROADMAP.md)
- [Building](docs/BUILDING.md)
- [Usage](docs/USAGE.md)
- [GitHub Actions](docs/WORKFLOWS.md)
- [Contributing](CONTRIBUTING.md)

## License

MIT. See [LICENSE](LICENSE).
