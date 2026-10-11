# UI Resources & Theming

This document details the organization of UI resources, separating common shared elements from space-specific (Owner vs. Student) themes.

## Common UI Resources (`ui/resources/`)

These resources are designed to be used across all spaces in the application to maintain a unified look and feel. For web portals, responsive marketing sites, and print collateral, refer to the platform-independent [Design Specs & Brand Guidelines](design_specs.md).

### 1. Values (`ui/resources/values/`)
- **`TdResColors`**: Centralized color palette. Includes:
    - Base colors (Brand colors).
    - State colors (Success, Error, Warning).
    - Background and Surface colors for both light and dark modes.
- **`TdResDimens`**: Standardized spacing and sizing constants.
    - Paddings/Margins: `dp4`, `dp8`, `dp16`, etc.
    - Text sizes: `sp12`, `sp14`, `sp24`, etc.
- **`TdResTextStyles`**: Predefined `TextStyle` objects (h1 to h6, p1 to p3).
    - Uses standard font weights and sizes to ensure typographic consistency.

### 2. Drawables & Extensions (`ui/resources/drawable/` & `ui/resources/extends/`)
- **`TdResDrawable`**: Contains helper functions for complex UI drawing:
    - `surfaceRadialGradient`: Used for background gradients throughout the app.
    - Common shapes and icons.
- **Extensions**: Kotlin extension functions for simplified UI manipulations (e.g., color transformations or modifier helpers).

---

## Owner Space Specific Resources

The Owner Space uses a management-focused theme defined in the following locations.

### 1. Themes (`ui/resources/themes/`)
- **`TdThemeBase.kt`**: Contains the foundational color constants for the Owner module.
- **`TdTheme.kt` (`TdThemeM3`)**: 
    - Defines the `LightColorScheme` and `DarkColorScheme` specifically for library management.
    - Configures the Material 3 `Typography` by mapping `TdResTextStyles` to M3 headline and body slots.
    - Provides the `ParikshaProLibraryTheme` (or similar) wrapper used in all Owner Space screens.

### 2. Space-Specific Assets
- Images and illustrations specifically for the owner context (e.g., mascots, background patterns for the owner dashboard).

---

## Student Space (Future Expansion)

When implementing the Student Space, a new theme should be created in `ui/resources/themes/`:
- **New Theme File**: Should define a different color palette (e.g., student-friendly colors) while still referencing the common `TdResDimens` and `TdResTextStyles` for structural consistency.
- **Reusing Common Resources**: The Student Space will leverage all elements in the "Common UI Resources" section above to ensure the app feels like part of the same ecosystem.
