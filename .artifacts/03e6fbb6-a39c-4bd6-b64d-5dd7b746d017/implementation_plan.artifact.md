# Implementation Plan: Locker Requests for Library Owner

This plan outlines the implementation of Locker Requests in the Owner Space, following the established pattern for Seat Requests. This includes the UI for listing, approving, and rejecting locker requests (BOOKING, CHANGE, REMOVE).

## Proposed Changes

### [Component] Navigation & Routing

#### [MODIFY] [NavDirectionsOwnerApp.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/nav/NavDirectionsOwnerApp.kt)
- Add `OWLockerRequests` route.
- Register `OWLockerRequestsPage` in the `ownerAppGraph`.

### [Component] Locker Requests UI

#### [NEW] [OWLockerRequestsResultArg.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/pages/allocations/lockers/requests/OWLockerRequestsResultArg.kt)
- Create result argument class for locker requests page navigation.

#### [NEW] [OWLockerRequestsViewModel.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/pages/allocations/lockers/requests/OWLockerRequestsViewModel.kt)
- Implement ViewModel to handle fetching, approving, and rejecting locker requests using `OWLockerRequestRepository`.

#### [NEW] [OWLockerRequestsPage.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/pages/allocations/lockers/requests/OWLockerRequestsPage.kt)
- Implement the main page for locker requests, including a confirmation dialog for REMOVE requests.

#### [NEW] [OWLockerRequestItem.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/pages/allocations/lockers/requests/parts/OWLockerRequestItem.kt)
- Implement the item card for individual locker requests, adapted from `OWSeatRequestItem`.

### [Component] Home Dashboard Integration

#### [MODIFY] [DashboardHomeViewModel.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/pages/dashboard/home/DashboardHomeViewModel.kt)
- Inject `OWLockerRequestRepository`.
- Add `loadLockerRequests()` to fetch pending locker requests and update `uiState`.
- Add `navigateToLockerRequests()` navigation function.

#### [MODIFY] [DashboardHomePage.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/pages/dashboard/home/DashboardHomePage.kt)
- Pass `lockerRequestsCount` and `lockerRequestAvatars` to `OWPendingRequestsWidget`.
- Wire `onLockerRequestsClick` to call `viewModel.navigateToLockerRequests()`.

### [Component] Locker Allocation Integration

#### [MODIFY] [OWLockerAllocationEditPage.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/pages/allocations/lockers/edit/OWLockerAllocationEditPage.kt)
- Implement `onViewRequests` to navigate to the locker requests page (optionally passing filtered requests if supported).

## Verification Plan

### Automated Tests
- N/A (Project primarily relies on manual verification for UI features in the owner branch).

### Manual Verification
1. **Dashboard Verification**: Ensure pending locker requests count and avatars appear in the `OWPendingRequestsWidget`.
2. **Navigation**: Click on the locker requests item in the dashboard to navigate to the `OWLockerRequestsPage`.
3. **List Rendering**: Verify that BOOKING, CHANGE, and REMOVE requests are displayed correctly with student details and locker info.
4. **Approval Flow**:
   - Approve a CHANGE request and verify it's removed from the list.
   - Approve a REMOVE request (triggers confirmation dialog) and verify removal.
5. **Rejection Flow**: Reject a request and verify it's removed from the list.
6. **Locker Allocation Integration**: Navigate to locker allocation edit page and click "View Requests" on the locker input to see it navigates to the requests page.
