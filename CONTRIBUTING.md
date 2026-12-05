# Contributing

## Scope

Keep changes focused and easy to review. Prefer small commits that represent one logical piece of work.

## Code

- Kotlin and Jetpack Compose for Android UI.
- Follow existing package and module boundaries.
- Keep reusable UI in `:makakai-ui`; app-specific demonstrations belong in `:showcase`.
- Hoist state in public components where practical.
- Use design tokens instead of arbitrary visual constants.
- Add or update tests when behavior changes.
- Every visible control must work.

## Dependencies

Before adding a dependency, check its official source, maintenance activity, release history, license, and known security advisories. Prefer AndroidX/official libraries when they meet the requirement. Pin versions; avoid dynamic versions.

## UI review

Review light and dark themes, large font sizes, small screens, touch targets, and accessibility semantics.

## Commits

Use concise messages such as `feat: add MakakaiButton` or `docs: explain theme tokens`. Do not include private personal information in repository artifacts.
