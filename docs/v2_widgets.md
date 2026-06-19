# V2 UI Widgets

V2 widgets are a new set of refined UI components designed for the next generation of the Pariksha Pro application, with a focus on the Student Space and updated branding.

## Design Philosophy
- **Rounded Corners**: V2 widgets typically use a larger corner radius (e.g., `TdResDimens.dp20`).
- **Subtle Gradients**: Use of vertical gradients for borders and backgrounds to add depth.
- **Color Blending**: Leveraging `TdResColors.blendColors` for dynamic and harmonious color schemes.
- **Accessibility**: High contrast text and clear touch targets (min height 48dp).

## Available Widgets (`ui/widgets/v2/`)

### SolidButtonV2Widget
A highly customizable button with a subtle gradient border and themed background.

**Location**: `ui/widgets/v2/buttons/SolidButtonV2Widget.kt`

**Parameters**:
- `modifier`: Standard Compose Modifier.
- `label`: Text displayed on the button (default: "Submit").
- `colorPrimary`: The primary color for the button background (default: `MaterialTheme.colorScheme.primary`).
- `enabled`: Boolean to control the clickability and visual state.
- `onClick`: Callback lambda for click events.

**Usage Example**:
```kotlin
SolidButtonV2Widget(
    onClick = { /* handle click */ },
    label = "Explore your Space",
    enabled = true,
    colorPrimary = MaterialTheme.colorScheme.primary
)
```

## Widgets in Transition (Candidates for V2)
These components are currently implemented within specific pages but are designed with the V2 aesthetic and may be promoted to global widgets.

- **V2 Search Input**: Features rounded corners (`24.dp`) and `ParikshaProPurple` accents. Currently in `StudentPaymentsPage.kt`.
- **V2 Payment Card**: A clean, surface-based card with status badges for "UPI" or "CASH". Currently in `StudentPaymentsPage.kt`.

---
*Note: When building for the Student Space, always prefer V2 widgets where available to maintain visual consistency.*
