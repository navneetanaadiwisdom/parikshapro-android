# Implement Notifications Page in Owner Space

Implement a notifications page for the library owner, similar to the existing student notifications implementation, using the admin-specific API endpoints.

## User Review Required

> [!NOTE]
> The implementation will follow the Clean Architecture + MVVM pattern as per project standards.
> New models and API points will be created with the `OW` prefix for the Owner space.

## Proposed Changes

### Data Layer

#### [NEW] [OWNotificationRM.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/types/branch/owner/OWNotificationRM.kt)
Create the Result Model for owner notifications, including mapping for admin-specific read status.

#### [NEW] [OWNotificationsApiPoint.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/data/remote/api/branch/owner/notifications/OWNotificationsApiPoint.kt)
Define Retrofit endpoints for admin notifications:
- `GET v1/admin/notifications`
- `GET v1/admin/notifications/unread-count`
- `PUT v1/admin/notifications/{id}/read`
- `PUT v1/admin/notifications/read-all`

#### [NEW] [OWNotificationsApi.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/data/remote/api/branch/owner/notifications/OWNotificationsApi.kt)
Implement the API wrapper for owner notifications.

### Domain Layer

#### [NEW] [OWNotificationsRepository.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/domain/owner/notifications/OWNotificationsRepository.kt)
Implement the repository for owner notifications.

### UI Layer

#### [NEW] [OWNotificationsViewModel.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/pages/notifications/OWNotificationsViewModel.kt)
Implement the ViewModel for the owner notifications page, managing `UiState` and interaction logic.

#### [NEW] [OWNotificationsPage.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/pages/notifications/OWNotificationsPage.kt)
Implement the Compose UI for the owner notifications page, mirroring the layout of `STNotificationsPage.kt`.

### Navigation

#### [MODIFY] [NavDirectionsOwnerApp.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/owner/nav/NavDirectionsOwnerApp.kt)
Add the notifications route to the owner navigation.

## Verification Plan

### Manual Verification
- Deploy the app to an emulator/device.
- Navigate to the new Notifications page in the Owner space.
- Verify that notifications are loaded correctly.
- Verify that unread status is displayed correctly.
- Verify that clicking a notification marks it as read.
- Verify that "Mark all as read" works.
