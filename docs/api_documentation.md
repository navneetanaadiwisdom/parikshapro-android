# API & Data Documentation

This document describes the API structure and key data patterns used in the Owner Space, which will serve as a foundation for the Student Space.

## API Structure

The application communicates with the backend using Retrofit. APIs are organized by functional areas in `data/remote/api/parts/`.

### Key API Interfaces
- **`AuthApi`**: Handles user authentication (login, signup, password reset).
- **`DashboardApi`**: Provides aggregated data for the library owner's dashboard (pending payments, total dues).
- **`StudentsApi`**: Core student management (CRUD, status updates, excel export).
- **`PaymentsApi`**: Recording and retrieving payment history.
- **`SeatAllocationsApi` / `LockerAllocationsApi`**: Managing seat and locker assignments.
- **`OfficesApi` / `ShiftsApi`**: Infrastructure setup and management.
- **`ImageUploadApi`**: Handles uploading student photos, govt IDs, and signatures.

## Data Patterns

### Models
- **DTO (Data Transfer Objects)**: Direct representation of JSON responses.
- **RM (Result Models)**: Cleaned-up, UI-ready models used in the Domain and UI layers.
- **LM (Local Models)**: Used for internal logic or simple data structures (e.g., `InstructionLM`).

### Paging 3
Lists with large datasets use Jetpack Paging 3.
- **PagingSource**: Implementation logic for fetching pages from the API (e.g., `StudentsPendingPaymentPagingSource`).
- **PagingDataAdapter/Compose**: UI integration for smooth scrolling and automatic loading.

### Authentication
- Uses custom headers for authentication:
    - `X-Auth-Token`: User session token.
    - `X-Library-Tenant`: Library identifier (Tenant ID).
- Handled via `AuthInterceptor` (in `di/AppModule.kt`).

## Student Space Considerations
The current API structure is heavily owner-focused. For the Student Space:
- New student-centric endpoints will likely be needed (e.g., `getStudentProfile`, `getStudentPayments`).
- Permissions and auth tokens must be scoped correctly for student-level access.
- Shared resources like `ImageUploadApi` can be reused.
