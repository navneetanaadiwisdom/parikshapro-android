# Common Resources & Shared Elements

Elements that are shared across the project or designed to be reused across different spaces (like the Student Space). For a detailed breakdown of UI values and themes, see **[UI Resources & Theming](ui_resources.md)**.

## Reusable UI Elements (`ui/widgets/`)
- `FiltersButtonWidget`: Standardized filter interaction.
- `OfficeSelectorModal`: Shared office selection UI.
- `StudentAvatarWidget`: Consistent display of student profiles.
- `PhotoWidget`: Universal image loading with support for local and remote paths.
- `DottedLine`: Visual separator used throughout the app.

## Patterns / Boilerplates

### Result Handling
`DomainResult` is used consistently to wrap repository outputs, providing a unified way to handle `Success` and `Failure` (with throwable).

### Pagination
Standardized implementation of list pagination using Paging 3. See the [Pagination Boilerplate](boilerplates/pagination.md) for implementation details across Data, Domain, and UI layers.

### Filter Popups
Pattern for creating consistent selection modals using `ModalBottomSheet`. See the [Filter Popup Boilerplate](boilerplates/filter_popup.md).

### Event Handling
Uses the `compose-state-events` library to handle one-time UI events like showing Snakbars.
- Pattern: `eventSnackbar: StateEventWithContent<String> = consumed()`.
- Effect: `EventEffect(event = viewModel.uiState.eventSnackbar, ...)` in the Composable.

### Shared States (`domain/parts/*/states/`)
Shared state functions like `rememberActiveUserDetails` or `rememberLibraryId` allow different parts of the UI to react to global state changes (e.g., login status or office selection).

## API & Networking
- **Base URL Configuration**: Managed via `BuildConfig` and exposed in `DataConstants`.
- **Interceptors**: Handle authentication headers (`X-Auth-Token`, `X-Library-Tenant`) globally.
- **DTO to RM Mapping**: Clear separation between Data Transfer Objects (DTO) from the network and Result Models (RM) used in the UI.
