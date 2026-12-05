# Roadmap

The Android-first design direction is Material 3 Expressive, using Pixel Player as a visual quality reference. The implementation remains original and reusable; it does not copy Pixel Player source code or assets.

## 0.1.0 — Foundation

- [x] Establish project direction and module boundaries.
- [x] Create Android Gradle project and library module.
- [x] Create the Showcase application.
- [x] Add Makakai Material light/dark theme tokens.
- [x] Add a first set of branded components.
- [x] Add an interactive component catalogue.
- [x] Add a persistent theme editor and icon catalogue.
- [x] Add a manual-only Android CI workflow.
- [ ] Verify a clean debug build and install on an Android device.

## 0.2.0 — Expressive surfaces

- [x] Add reusable search, category tile, and settings-row components.
- [x] Add shared spring motion presets.
- [x] Redesign the Showcase dashboard around expressive surfaces and clear hierarchy.
- [ ] Add responsive grid and adaptive navigation components.
- [ ] Add tonal, elevated, outlined, and large-feature card variants.
- [ ] Add reusable app bars, top-level navigation, and bottom sheets.
- [ ] Add accessibility and font-scale checks.

## 0.3.0 — Motion system

- [x] Central motion tokens for spatial, responsive, and expressive springs.
- [x] Animated visibility helper and press-scale primitive.
- [ ] Shared-axis screen transitions with interruptible motion.
- [ ] Expandable/morphing cards and search transitions.
- [ ] Gesture-driven sheets and swipe actions with velocity-aware settling.
- [ ] Respect Android reduced-motion/system animation settings throughout the library.
- [ ] Profile scroll and transition performance on mid-range devices.

## 0.4.0 — Design customization

- [x] Live theme editor in Showcase.
- [x] Colors, shapes, and animation toggle.
- [x] Persist Showcase preferences locally.
- [ ] Typography, density, and spacing controls.
- [ ] Export/import a versioned theme configuration.
- [ ] Add component previews for light and dark themes.
- [ ] Add per-component shape and tonal customization.

## 0.5.0 — Quality and documentation

- [ ] Usage samples for consuming apps.
- [ ] API documentation and stability annotations.
- [ ] Screenshot/visual regression references.
- [ ] UI tests for key interactions and navigation.
- [ ] Dependency and license review.
- [ ] Verify build and artifact upload in GitHub Actions.

## 1.0.0 — Stable Android library

- [ ] Freeze and document public APIs.
- [ ] Define semantic versioning and compatibility policy.
- [ ] Publish a signed release artifact.
- [ ] Provide migration notes and release notes.

## Later

Investigate Compose Multiplatform for desktop and web only after the Android library is stable. Each target requires its own compatibility and interaction testing.
