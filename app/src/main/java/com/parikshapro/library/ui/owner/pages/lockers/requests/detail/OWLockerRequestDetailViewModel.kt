package com.parikshapro.library.ui.owner.pages.lockers.requests.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.lockers.OWLockerRequestRepository
import com.parikshapro.library.domain.owner.offices.OWOfficesRepository
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.ui.owner.pages.lockers.requests.OWLockerRequestsResultArg
import com.parikshapro.library.ui.widgets.notifications.isDecidedRequestStatus
import com.parikshapro.library.utils.getNonBlankOrNullString
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

data class OWLockerRequestDetailUiState(
    val isLoading: Boolean = false,
    val request: OWLockerRequestRM? = null,
    val officesMap: Map<Int, OfficeRM> = emptyMap(),
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class OWLockerRequestDetailViewModel @Inject constructor(
    private val repository: OWLockerRequestRepository,
    private val owOfficesRepository: OWOfficesRepository,
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    var uiState by mutableStateOf(OWLockerRequestDetailUiState())
        private set

    init {
        loadOffices()
        val id = savedStateHandle.getNonBlankOrNullString("id")?.toIntOrNull()
        if (id != null) {
            fetchRequest(id)
        } else {
            uiState = uiState.copy(eventSnackbar = triggered("Invalid request ID"))
        }
    }

    private fun loadOffices() {
        viewModelScope.launch {
            when (val result = owOfficesRepository.getOffices()) {
                is DomainResult.Success -> {
                    uiState = uiState.copy(officesMap = result.value.associateBy { it.id })
                }
                is DomainResult.Failure -> {
                    Timber.w(result.throwable, "loadOffices: Failed to load offices")
                }
            }
        }
    }

    private fun fetchRequest(id: Int) {
        uiState = uiState.copy(isLoading = true)
        viewModelScope.launch {
            when (val result = repository.getRequestById(id)) {
                is DomainResult.Success -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        request = result.value
                    )
                }
                is DomainResult.Failure -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        eventSnackbar = triggered(result.throwable?.message ?: "Failed to fetch request")
                    )
                }
            }
        }
    }

    fun approveRequest() {
        if (isDecidedRequestStatus(uiState.request?.status)) {
            Timber.w("approveRequest: Request is already decided")
            uiState = uiState.copy(eventSnackbar = triggered("This request can no longer be updated"))
            return
        }
        val requestId = uiState.request?.id ?: return
        uiState = uiState.copy(isLoading = true)
        viewModelScope.launch {
            when (val result = repository.approveRequest(requestId)) {
                is DomainResult.Success -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        request = result.value,
                        eventSnackbar = triggered("Request approved successfully"),
                        isUpdated = true
                    )
                }
                is DomainResult.Failure -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        eventSnackbar = triggered(result.throwable?.message ?: "Failed to approve request")
                    )
                }
            }
        }
    }

    fun rejectRequest() {
        if (isDecidedRequestStatus(uiState.request?.status)) {
            Timber.w("rejectRequest: Request is already decided")
            uiState = uiState.copy(eventSnackbar = triggered("This request can no longer be updated"))
            return
        }
        val requestId = uiState.request?.id ?: return
        uiState = uiState.copy(isLoading = true)
        viewModelScope.launch {
            when (val result = repository.rejectRequest(requestId)) {
                is DomainResult.Success -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        request = result.value,
                        eventSnackbar = triggered("Request rejected"),
                        isUpdated = true
                    )
                }
                is DomainResult.Failure -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        eventSnackbar = triggered(result.throwable?.message ?: "Failed to reject request")
                    )
                }
            }
        }
    }

    fun reloadRequest() {
        val id = uiState.request?.id ?: return
        uiState = uiState.copy(isUpdated = true)
        fetchRequest(id)
    }

    fun navigateToLockerAllocationEdit() {
        val request = uiState.request ?: return
        if (isDecidedRequestStatus(request.status)) {
            Timber.w("navigateToLockerAllocationEdit: Request is already decided")
            return
        }
        val route = "${NavDirectionsOwnerApp.OWLockerAllocationEdit.route}${request.lockerAllocationId ?: ""}?allocationRequestId=${request.id ?: ""}&studentId=${request.studentId ?: ""}"
        appNavigator.tryNavigateToInApp(route)
    }

    fun navigateBack() {
        val resultArgs = OWLockerRequestsResultArg(
            resultArg = if (uiState.isUpdated) UiConstants.NavigationResultArgs.resultSuccess
            else UiConstants.NavigationResultArgs.resultCanceled
        )
        appNavigator.tryNavigateBack(
            result = resultArgs,
            resultKey = OWLockerRequestsResultArg.RESULT_KEY
        )
    }

    fun onConsumedSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
