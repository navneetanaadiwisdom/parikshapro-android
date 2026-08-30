# Add Mock Button to Dashboard and Navigate to OWSeatAllocationEditPage

Add a button to `DashboardHomePage` that is only visible when mock mode is enabled. Clicking this button will navigate to the new `OWSeatAllocationEditPage`.

## User Review Required

> [!IMPORTANT]
> The navigation to `OWSeatAllocationEditPage` is being added as a new route `ow_seat_allocation_edit/` to distinguish it from the existing `seat_allocation_edit/`.

## Proposed Changes

### Owner Navigation

#### [MODIFY] [NavDirectionsOwnerApp.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/nav/NavDirectionsOwnerApp.kt)
- Add `OWSeatAllocationEdit` object to `NavDirectionsOwnerApp` sealed class.
- Add `composable` for `OWSeatAllocationEdit` to `ownerAppGraph`.
- Import `OWSeatAllocationEditPage`.

### Dashboard Home

#### [MODIFY] [DashboardHomeViewModel.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/pages/dashboard/home/DashboardHomeViewModel.kt)
- Add `isMock: Boolean = false` to `DashboardHomeUiState`.
- Inject `PreferenceStorage`.
- Load `isMock` state from `PreferenceStorage` in `init`.
- Add `navigateToOWSeatAllocationEdit()` function.

#### [MODIFY] [DashboardHomePage.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/pages/dashboard/home/DashboardHomePage.kt)
- Add `onNavigateToOWSeatAllocationEdit` callback to `DashboardHomeScreen`.
- Add a button (e.g., `AddButtonWidget` or similar) to `DashboardHomeScreen` visible only when `uiState.isMock` is true.
- Wire the button click to `onNavigateToOWSeatAllocationEdit`.
- Pass the callback from `DashboardHomePage` to `DashboardHomeScreen`.

## Verification Plan

### Automated Tests
- N/A (UI focused change)

### Manual Verification
1. Enable mock mode in settings (if available) or verify the logic that sets `isMock`.
2. Open the Dashboard Home page.
3. Verify that the "OW Seat Allocation Edit (Mock)" button appears.
4. Click the button and verify it navigates to the `OWSeatAllocationEditPage`.
5. Verify that the button is hidden when mock mode is disabled.
