# Project Architecture & Structure

This document outlines the core architecture and patterns used in the Pariksha Pro Library application. The project follows a Clean Architecture approach combined with MVVM.

## Layered Architecture

### 1. Presentation Layer (`ui/`)
- **Pages**: Top-level screen composables (e.g., `DashboardPage.kt`).
- **ViewModels**: Manage UI state and handle user interactions (e.g., `DashboardViewModel.kt`). Uses `mutableStateOf` for UI state.
- **Sections/Parts**: Reusable UI components specific to a feature (e.g., `StudentInfoCard.kt`).
- **Widgets**: Highly reusable, atomic UI elements (e.g., `FiltersButtonWidget.kt`).
- **Themes**: Material 3 based theming system (`TdThemeM3`).
- **Navigation**: Uses Jetpack Compose Navigation with a centralized `NavDirections` pattern.
    - **Modular Graphs**: Navigation is modularized into space-specific extension functions (e.g., `ownerAppGraph`, `ownerDashboardGraph`, `ownerAuthGraph`) on `NavGraphBuilder`. This allows for clean separation between different app perspectives (Owner vs. Student).
    - **Direction Objects**: Each space has its own sealed class for routes (e.g., `NavDirectionsOwnerApp`, `NavDirectionsOwnerDashboard`).
    - Note: The current navigation is primarily structured for the **Owner Space**. A future global navigation layer will be implemented to unify Owner and Student flows.

### 2. Domain Layer (`domain/`)
- **Repositories**: Interfaces and implementations that orchestrate data flow (e.g., `StudentsRepository.kt`).
- **States**: Shared state holders using `Flow` or `State` (e.g., `rememberActiveUserDetails`).
- **Base**: Common result wrappers like `DomainResult`.

### 3. Data Layer (`data/`)
- **Remote**: Retrofit API interfaces and implementations (`DashboardApi.kt`).
- **Paging**: Paging 3 sources for list data (e.g., `StudentsPendingPaymentPagingSource.kt`).
- **Dummy**: Mock data for previews and testing.
- **Constants**: Centralized strings, URLs, and configuration values (`DataConstants.kt`).

## Common Patterns & Boilerplates

### UI State Management
```kotlin
data class FeatureUiState(
    val isInProgress: Boolean = false,
    val items: List<ItemRM> = emptyList(),
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

// In ViewModel
var uiState by mutableStateOf(FeatureUiState())
    private set
```

### Pagination
For list screens requiring pagination, follow the [Pagination Boilerplate](boilerplates/pagination.md). It uses Paging 3 with `PagingSource`, `Pager`, and `collectAsLazyPagingItems`.

### Filter Popups
For implementing selection modals or filter sheets, refer to the [Filter Popup Boilerplate](boilerplates/filter_popup.md). It uses `ModalBottomSheet` combined with a dedicated `ViewModel`.

### Dependency Injection
- Uses **Hilt** for DI.
- Named dependencies for specific navigators (e.g., `@Named(AppModule.NAVIGATOR_DASHBOARD)`).

### Asynchronous Operations
- Heavy use of **Coroutines** and **Flow**.
- ViewModel scope handles launching and canceling operations.

### API Handling
- Retrofit combined with Moshi for JSON serialization.
- Result-based mapping from Data to Domain using `DomainResult`.

## File Structure Highlights
- `/app/src/main/java/com/parikshapro/library/`
    - `data/`: Remote API, Paging sources, Constants.
    - `di/`: Hilt Modules.
    - `domain/`: Repository logic and shared states.
    - `types/`: Response models (RM) and Data Transfer Objects (DTO).
    - `ui/`: Compose Screens, ViewModels, Themes, and Nav Graphs.
