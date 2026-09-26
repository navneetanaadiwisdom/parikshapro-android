# ViewModel Architecture & Domain Separation Pattern

This document outlines the standard architecture pattern for ViewModels in the Pariksha Pro Library project.

## Core Principle

ViewModels must strictly separate **UI Event / User Action Handlers** (e.g., click events, form submissions, state updates) from **Domain / Repository Interactions**.

### Structure Overview

1. **UI State & ViewModel Initialization**
   - Manage state via `UiState` data classes and Compose `mutableStateOf`.
   - Collect or read navigation arguments and initialize forms or state.

2. **User Action / Event Functions** (Public functions)
   - Functions invoked by Composable UI elements (e.g., `onConfirmPaid()`, `bFormSubmit()`, `onToggleExpand()`).
   - Responsible for UI validation, UI state progression (`isInProgress = true`), and orchestrating flow.
   - Delegates all asynchronous backend or repository logic to private domain helper functions.

3. **Domain Section** (Private suspend functions)
   - Grouped under a clear visual section header:
     ```kotlin
     /* ********************************************************************
      *                              Domain
      */
     ```
   - Encapsulate direct repository calls (`DomainResult<T>`).
   - Handle exceptions, print stack traces (`throwable?.printStackTrace()`), and manage error reporting to UI state (e.g., triggering snackbars).
   - Return clean Domain models or primitive flags (`Boolean`, `RM?`) back to the caller.

---

## Example Structure

```kotlin
@HiltViewModel
class FeatureViewModel @Inject constructor(
    private val featureRepository: FeatureRepository,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    var uiState by mutableStateOf(FeatureUiState())
        private set

    // --- Public UI Event Handlers ---

    fun onSubmitClicked() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            val success = submitFeatureData(uiState.formState.toDto())

            uiState = uiState.copy(isInProgress = false)
            if (success) {
                uiState = uiState.copy(eventSuccess = triggered(Unit))
            }
        }
    }

    /* ********************************************************************
     *                              Domain
     */

    private suspend fun submitFeatureData(dto: FeatureDto): Boolean {
        val result = featureRepository.submit(dto)
        return when (result) {
            is DomainResult.Success -> true
            is DomainResult.Failure -> {
                result.throwable?.printStackTrace()
                triggerEventSnackbar(result.throwable?.message ?: "Submission failed")
                false
            }
        }
    }
}
```

## Reference Implementations in Codebase
- [SeatAllocationEditViewModel.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/pages/allocations/seats/edit/SeatAllocationEditViewModel.kt)
- [STPendingPaymentPayoutViewModel.kt](file:///D:/freelance/projects/pariksha_pro/development/ParikshaProLibrary/app/src/main/java/com/parikshapro/library/ui/student/pages/payments/pendings/payout/STPendingPaymentPayoutViewModel.kt)
