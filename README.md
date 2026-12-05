# MAKAKAIglitch UI

**Android-first expressive UI system and interactive Showcase.**

MAKAKAIglitch UI is a reusable Kotlin + Jetpack Compose design system. Its visual direction is **Makakai Expressive**: an original Material 3 Expressive system informed by the polish and motion language of Pixel Player, with its own tokens, reusable components, and motion engine.

> Current stage: **0.1.0 — foundation in progress**. APIs and visuals may change before 1.0.

## Repository layout

- `makakai-ui/` — reusable Android UI library.
- `showcase/` — interactive app for exploring components, themes, icons, and motion.
- `docs/` — architecture, design rules, roadmap, and build instructions.

## Goals

- Reusable components with sensible defaults and explicit customization.
- Light and dark themes with centralized design tokens.
- Consistent icons and accessible interaction states.
- Expressive, interruptible motion with configurable spring presets and reduced-motion support.
- A Showcase app with a Pixel Player-inspired dashboard, searchable components, theme controls, and interactive motion examples.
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
