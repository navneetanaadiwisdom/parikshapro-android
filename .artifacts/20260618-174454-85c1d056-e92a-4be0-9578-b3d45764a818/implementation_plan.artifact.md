# Create Student Dashboard

This plan outlines the steps to create a new Student Dashboard with four main tabs: Home, Spaces, Payments, and Accounts. All UI components will be located in the `ui/student` package.

## Proposed Changes

### [Constants]

#### [UiConstants.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/UiConstants.kt)
- Add `StudentDashboardRoutes` and `StudentDashboardTabs` to define the new routes, labels, and icons for the student dashboard.

### [Navigation]

#### [NavDirectionsStudentApp.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/nav/NavDirectionsStudentApp.kt)
- Add `Dashboard` route.
- Implement `studentAppGraph` to include the `StudentDashboardPage`.

#### [NEW] [NavDirectionsStudentDashboard.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/nav/NavDirectionsStudentDashboard.kt)
- Define internal routes for the student dashboard (Home, Spaces, Payments, Accounts).
- Implement `studentDashboardGraph` to handle tab navigation.

#### [NavDirectionsApp.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/nav/app/NavDirectionsApp.kt)
- Integrate `studentAppGraph` into the root `NavHost`.

---

### [UI Components - Student Space]

#### [NEW] [StudentDashboardPage.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/pages/dashboard/StudentDashboardPage.kt)
- Main container for the student dashboard, using `StudentDashboardScaffold`.
- Handles tab switching logic.

#### [NEW] [StudentDashboardViewModel.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/pages/dashboard/StudentDashboardViewModel.kt)
- Manages the state for the student dashboard (active tab, UI state).

#### [NEW] [StudentDashboardScaffold.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/pages/dashboard/scaffold/StudentDashboardScaffold.kt)
- A themed scaffold for the student dashboard, featuring a bottom navigation bar.

#### [NEW] [StudentHomePage.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/pages/dashboard/home/StudentHomePage.kt)
- Placeholder for the Home tab.

#### [NEW] [StudentSpacesPage.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/pages/dashboard/spaces/StudentSpacesPage.kt)
- Placeholder for the Spaces tab.

#### [NEW] [StudentPaymentsPage.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/pages/dashboard/payments/StudentPaymentsPage.kt)
- Implementation of the Payments tab UI based on the provided screenshot.
- Includes total amount, search bar, and a list of dummy payment items.

#### [NEW] [StudentAccountPage.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/pages/dashboard/account/StudentAccountPage.kt)
- Placeholder for the Account tab.

---

## Verification Plan

### Automated Tests
- Build the project to ensure no compilation errors: `./gradlew assembleDebug`

### Manual Verification
- Deploy the app and navigate to the student dashboard.
- Verify the bottom navigation works and switches between the four tabs.
- Verify the `StudentPaymentsPage` matches the provided design (titles, search bar, list items).
- Use `render_compose_preview` to verify individual pages if possible.
