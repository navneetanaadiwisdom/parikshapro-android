# Owner Space: Library Owner Module

The Owner Space focus was on providing tools for Library Owners to manage their offices, shifts, students, and payments.

## Theme & Styles (Owner)
The Owner module uses a professional, management-oriented theme.
- **Base Theme**: `TdThemeM3` (Material 3).
- **Key Colors**: 
    - Primary: `colorPrimary40` (Light) / `colorPrimary50` (Dark).
    - Backgrounds: Use radial gradients (`TdResDrawable.surfaceRadialGradient`).
- **Typography**: Custom scales defined in `TdThemeM3.m3Typography` using `TdResTextStyles`.
- **Forms**: Standardized form widgets (e.g., `StudentInfoFormWidget.kt`) with state management via `FormState` classes.

## Navigation (Owner)
The Owner app is structured around a **Dashboard** with a bottom navigation bar and a side drawer. This currently serves as the main application flow. In the future, this will become a sub-module of a global navigation system that includes the Student Space.
- **Tabs**: Home, Seats, Students, Payments.
- **Drawer**: Shifts, Offices, Lockers, Settings, Expenses.
- **Detail Flows**: Specialized pages for editing students, managing seat allocations, and recording payments.

## Core Features (Owner)
1. **Seat & Locker Management**: Visualizing and allocating seats/lockers to students.
2. **Student Onboarding**: Detailed student profiles with photo and ID uploads.
3. **Payment Tracking**: Managing monthly fees, locker fees, and registration fees.
4. **Analytics**: Dashboard overview of pending payments and dues.
5. **Data Export**: Exporting student lists to CSV for offline management.

## API Integration (Owner)
The Owner Space APIs primarily handle administrative tasks:
- `DashboardApi`: Fetching pending payments, dues summaries.
- `OfficesApi` / `ShiftsApi`: CRUD for library infrastructure.
- `StudentsApi`: Comprehensive student management.
- `PaymentsApi`: Recording and fetching transaction history.

## Navigation Graph
- `NavGraphOwnerApp`: The root entry point that calls `ownerAppGraph`.
- `ownerAppGraph`: Modular graph for all owner-level pages.
- `ownerDashboardGraph`: Nested graph for the owner-specific dashboard views.
- `ownerAuthGraph`: Dedicated graph for owner login and registration flows.
