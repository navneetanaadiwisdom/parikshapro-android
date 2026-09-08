# Implementation Plan: Pending Seat Requests Page (Student Space)

Implement the "Pending Seat Payment" page in the Student Space, allowing students to view their pending seat payments across different libraries (tenants).

## User Review Required

> [!IMPORTANT]
> The UI will follow the provided screenshot design, using existing design system tokens (`TdResColors`, `TdResDimens`, `TdResTextStyles`).

## Proposed Changes

### Data Layer

#### [NEW] [STStudentPendingSeatPaymentDto.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/data/remote/api/branch/student/payments/dto/STStudentPendingSeatPaymentDto.kt)
Define the DTO for the pending seat payment items as returned by `v1/student/pending/payment/seat`.

#### [NEW] [STPaymentDto.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/data/remote/api/branch/student/payments/dto/STPaymentDto.kt)
Define the nested `PaymentDto` structure.

#### [NEW] [STStudentPaymentsApi.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/data/remote/api/branch/student/payments/STStudentPaymentsApi.kt)
Define the Retrofit interface for student payment related endpoints.

---

### Domain Layer

#### [NEW] [STStudentPendingSeatPaymentRM.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/types/branch/student/STStudentPendingSeatPaymentRM.kt)
Define the Result Model for the domain layer, mapped from the DTO.

#### [NEW] [STStudentPaymentsRepository.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/domain/student/payments/STStudentPaymentsRepository.kt)
Implement the repository to fetch pending seat payments.

---

### UI Layer

#### [NEW] [STPendingSeatPaymentViewModel.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/pages/payments/pendings/STPendingSeatPaymentViewModel.kt)
ViewModel to manage the state of the Pending Seat Payment page.

#### [NEW] [STPendingSeatPaymentPage.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/pages/payments/pendings/STPendingSeatPaymentPage.kt)
Compose implementation of the page as per the screenshot.

#### [MODIFY] [NavDirectionsStudentApp.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/nav/NavDirectionsStudentApp.kt)
Register the new `PendingSeatPayment` route.

## Verification Plan

### Automated Tests
- Unit tests for `STStudentPaymentsRepository` mapping.
- Unit tests for `STPendingSeatPaymentViewModel` state transitions.

### Manual Verification
- Deploy the app and navigate to the "Pending Seat Payment" page.
- Verify the list items match the screenshot (Library name, seat number, due date, amount badge).
- Verify the "Close" button functionality.
