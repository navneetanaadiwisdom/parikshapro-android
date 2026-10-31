# Agent Guide: Pariksha Pro Library

This document is designed to help AI agents understand and navigate the Pariksha Pro Library project efficiently. It serves as the primary entry point for context and architectural standards.

## Project Context
Pariksha Pro Library is a comprehensive management system for libraries.
- **Owner Space (Current Focus)**: Primarily implemented. Focuses on seat/locker management, student onboarding, and payments from the library owner's perspective. Most current navigation and UI flows are scoped to this space.
- **Student Space (Planned)**: Focuses on student profile management and allocation viewing.
- **Global Navigation (Future)**: A new top-level navigation layer will be introduced to seamlessly connect and switch between Owner and Student perspectives.

## Essential Documentation
Before making any changes, please review these documents:
1. **[Project Walkthrough](docs/walkthrough.md)**: A guided tour of the codebase and project structure.
2. **[Project Architecture](docs/architecture.md)**: Understand the Clean Architecture + MVVM layers.
3. **[UI Resources & Theming](docs/ui_resources.md)**: **CRITICAL** - Read this before touching any UI code to ensure consistency with common vs. space-specific resources.
4. **[V2 Widgets](docs/v2_widgets.md)**: Documentation for the new generation of widgets used in the Student Space.
5. **[Owner Space Details](docs/owner_space.md)**: Context on existing administrative features.
6. **[Common Elements](docs/common_elements.md)**: List of reusable widgets and logic patterns.
7. **[API Documentation](docs/api_documentation.md)**: Overview of Retrofit interfaces and data mapping.
8. **[ViewModel & Domain Separation Pattern](docs/patterns/viewmodel_pattern.md)**: Standard for separating UI/click event handlers from private domain repository calls in ViewModels.
9. **[Design Specs & Brand Guidelines](docs/design_specs.md)**: Platform-independent design tokens, typography, grid, and collateral guidelines for websites and marketing.

## AI Agent Instructions

### 1. UI Consistency
- **DO NOT** hardcode colors or dimensions. Use `TdResColors` and `TdResDimens`.
- **DO NOT** create new text styles if a standard one in `TdResTextStyles` exists.
- Always check `ui/widgets/` for existing components before building new ones.

### 2. State Management & ViewModel Architecture
- Use the `UiState` + `ViewModel` pattern documented in `architecture.md`.
- Separate public UI/click event handlers from private domain repository functions using the pattern in `docs/patterns/viewmodel_pattern.md`.
- For one-time UI events (Snackbars, Navigation), use `StateEventWithContent` from the `compose-state-events` library.

### 3. Data Flow
- Respect the DTO (Data Transfer Object) vs. RM (Result Model) separation. API responses should be mapped to RMs in the Domain layer before reaching the UI.
- Use `DomainResult<T>` for all repository return types.

### 4. Navigation & Architecture
- **Current State**: Routes are divided by space. Owner routes are primarily in `ui/owner/nav/`.
- **Modularization**: Navigation is modularized using `NavGraphBuilder` extension functions. When adding new routes, add them to the appropriate function (e.g., `ownerAppGraph` for root pages, `ownerDashboardGraph` for dashboard tabs).
- **Naming Convention**: Use the `Owner` prefix for management-level features and the `Student` prefix for student-facing features.
- **Perspective Switching**: Be mindful that the current architecture is management-heavy. Future updates will involve a global navigation entry point that routes to either the Owner or Student space based on the user's role/selection.
- Add new routes to the appropriate modular graph in `NavDirectionsOwnerApp`.

### 5. Strict ID Handling & No Fake / Random IDs
- **DO NOT** hardcode or generate fallback / random / fake IDs (e.g. `?: 1`, `?: 0`, `?: -1`, `?: 99`) when an entity ID is missing from models, payloads, or arguments.
- Always handle missing or null IDs safely:
  - Validate before making API calls (e.g., `val id = entity.id ?: return` or show user-facing error via `eventSnackbar`).
  - Log a warning using `Timber.w("...: ID is missing")`.
  - Never swallow null by sending an invented ID to the backend or repository.

## Coding Style
- Follow Kotlin best practices and ensure proper null safety.
- Use `Timber` for all logging.
- Maintain a clear separation of concerns between Composables, ViewModels, and Repositories.
