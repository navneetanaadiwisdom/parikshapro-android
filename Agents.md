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
2. **[UI Resources & Theming](docs/ui_resources.md)**: **CRITICAL** - Read this before touching any UI code to ensure consistency with common vs. space-specific resources.
3. **[Owner Space Details](docs/owner_space.md)**: Context on existing administrative features.
4. **[Common Elements](docs/common_elements.md)**: List of reusable widgets and logic patterns.
5. **[API Documentation](docs/api_documentation.md)**: Overview of Retrofit interfaces and data mapping.

## AI Agent Instructions

### 1. UI Consistency
- **DO NOT** hardcode colors or dimensions. Use `TdResColors` and `TdResDimens`.
- **DO NOT** create new text styles if a standard one in `TdResTextStyles` exists.
- Always check `ui/widgets/` for existing components before building new ones.

### 2. State Management
- Use the `UiState` + `ViewModel` pattern documented in `architecture.md`.
- For one-time UI events (Snackbars, Navigation), use `StateEventWithContent` from the `compose-state-events` library.

### 3. Data Flow
- Respect the DTO (Data Transfer Object) vs. RM (Result Model) separation. API responses should be mapped to RMs in the Domain layer before reaching the UI.
- Use `DomainResult<T>` for all repository return types.

### 4. Navigation & Architecture
- **Current State**: Most routes in `NavDirectionsOwnerApp` are currently tied to the Owner Space.
- **Perspective Switching**: Be mindful that the current architecture is management-heavy. Future updates will involve a global navigation entry point that routes to either the Owner or Student space based on the user's role/selection.
- Add new routes to `NavDirectionsOwnerApp`.

## Coding Style
- Follow Kotlin best practices and ensure proper null safety.
- Use `Timber` for all logging.
- Maintain a clear separation of concerns between Composables, ViewModels, and Repositories.
