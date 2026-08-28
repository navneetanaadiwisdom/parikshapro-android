# Implementation Plan - "No Seat Assigned" State for STStudentSpaceSeatCard

Implement the empty state UI for `STStudentSpaceSeatCard` when no seat is allocated and no request is pending, as per the provided design.

## Proposed Changes

### [MODIFY] [STStudentSpaceSeatCard.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/pages/dashboard/spaces/parts/STStudentSpaceSeatCard.kt)

- **Update Function Signature**: Add `onAddSeat: () -> Unit = {}` parameter.
- **Conditional Rendering**:
    - If `allocation == null && pendingRequest == null`, render a simplified horizontal card layout.
    - Otherwise, render the existing header, allocation details, and pending request sections.
- **Empty State UI Implementation**:
    - **Icon**: Use `painterResource(id = R.drawable.ic_if_book_saved)` with `alpha = 0.6f`.
    - **Text**: "No Seat Assigned" using `TdResTextStyles.p2` with `FontWeight.Medium`.
    - **Action Button**: "Add New +" using a styled `TextButton` with `TdResColors.ParikshaProPurple` theme (light purple background, dark purple text).
    - **Container Styling**: Match the existing card's background and rounded corners (`TdResDimens.dp20`).

## Verification Plan

### Automated Tests
- N/A (UI-only change in a composable).

### Manual Verification
- Update `STStudentSpaceSeatCardPreview` to show the empty state and verify it matches the image.
- Check both light and dark modes if applicable.
