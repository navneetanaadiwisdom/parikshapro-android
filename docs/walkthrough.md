# Project Walkthrough: A Guided Tour

This document provides a guided tour of the Pariksha Pro Library codebase. It's intended to help developers (and AI agents) quickly orient themselves within the project.

## 1. Entry Point & Core Configuration
- **Root Level**: Start with `Agents.md` for high-level rules and `README.md` (at the root) for an index.
- **`DataConstants.kt`**: Located in `app/src/main/java/com/parikshapro/library/data/`. This is the "brain" for URLs, pagination, status labels, and feature flags.

## 2. Navigation Flow
- **`NavDirectionsOwnerApp.kt`**: The central authority for all top-level owner routes. It uses the `ownerAppGraph` extension function to define the root navigation host.
- **`NavDirectionsOwnerDashboard.kt`**: Manages internal dashboard tabs via the `ownerDashboardGraph` function.
- **`NavDirectionOwnerAuth.kt`**: Encapsulates the authentication flow for owners via `ownerAuthGraph`.
- **`NavigationHelper.kt`**: Contains the logic for triggering navigation intents across the app.

## 3. UI Composition (Owner Space)
- **Scaffold**: The `DashboardScaffold` handles the layout, including the bottom navigation and the side drawer.
- **Themes**: All owner-specific styling flows through `TdTheme.kt`.
- **Pages**: Screens like `StudentsListPage.kt` or `PaymentsListPage.kt` are the main UI entry points for features.

## 4. Data & Logic Layer
- **Repositories**: Find them in `domain/parts/`. They act as the bridge between UI and Data.
- **Paging Sources**: For lists like pending payments, check `data/remote/paging/`.
- **ViewModels**: Each page has a corresponding ViewModel (e.g., `DashboardViewModel.kt`) that manages its state using the `UiState` pattern.

## 5. Key Common Elements
- **Widgets**: Reusable components like `StudentAvatarWidget` or `FiltersButtonWidget` are located in `ui/widgets/`.
- **Resource Values**: Standardized colors and dimensions are in `ui/resources/values/`.

## 6. Development Workflow
1. **Adding a Feature**:
   - Define new routes in the appropriate `NavDirections` class (e.g., `NavDirectionsOwnerApp`).
   - Add the route to the corresponding modular graph function (e.g., `ownerAppGraph`).
   - Create the `UiState` and `ViewModel`.
   - Implement the `Page` composable.
   - Update the Repository and API interfaces if needed.
2. **Theming**: Always use `TdResColors` and `TdResDimens`. Never hardcode values.
3. **Logging**: Use `Timber` for all console output.

---

## Next Steps: Student Space
As we move into the Student Space, you will find new sub-packages or modules that mirror this structure but with a student-focused theme and set of features. Refer to `owner_space.md` to see how the management side was built.
