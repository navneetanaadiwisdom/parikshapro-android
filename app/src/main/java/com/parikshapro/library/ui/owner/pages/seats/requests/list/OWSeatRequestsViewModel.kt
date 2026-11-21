package com.parikshapro.library.ui.owner.pages.seats.requests.list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.offices.OWOfficesRepository
import com.parikshapro.library.domain.owner.seats.OWSeatRequestRepository
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.di.AppModule
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import com.parikshapro.library.ui.nav.LocalNavigationState
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 28-08-2026
 */

data class OWSeatRequestsUiState(
    val isLoading: Boolean = false,
    val requests: List<OWSeatRequestRM> = emptyList(),
    val officesMap: Map<Int, OfficeRM> = emptyMap(),
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class OWSeatRequestsViewModel @Inject constructor(
    private val repository: OWSeatRequestRepository,
    private val owOfficesRepository: OWOfficesRepository,
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator
) : ViewModel() {

    companion object {
        const val KEY_SPECIAL_REQUESTS = "special_requests"
    }

    var uiState by mutableStateOf(OWSeatRequestsUiState())
        private set

    init {
        loadOffices()
        observeSpecialRequests()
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

    private fun observeSpecialRequests() {
        // Observe KEY_SPECIAL_REQUESTS reactively from previousBackStackEntry
        viewModelScope.launch {
            val navController = LocalNavigationState.rootNavigation.getNavController
            val previousHandle = navController.previousBackStackEntry?.savedStateHandle

            Timber.d("OWSeatRequestsViewModel observeSpecialRequests: previousHandle=$previousHandle")

            if (previousHandle != null) {
                Timber.d("OWSeatRequestsViewModel observeSpecialRequests: previousHandle keys=${previousHandle.keys()}")
                previousHandle.getStateFlow<List<OWSeatRequestRM>?>(KEY_SPECIAL_REQUESTS, null)
                    .collect { specialCaseRequests ->
                        Timber.d("fetchRequests: Observed specialCaseRequests in previous handle, count=${specialCaseRequests?.size}")
                        if (specialCaseRequests != null) {
                            val enriched = repository.enrichRequests(specialCaseRequests)
                            uiState = uiState.copy(
                                requests = enriched,
                                isLoading = false
                            )
                        } else if (uiState.requests.isEmpty()) {
                            fetchRemoteRequests()
                        }
                    }
            } else {
                Timber.d("OWSeatRequestsViewModel observeSpecialRequests: No previous handle found, falling back to remote")
                fetchRemoteRequests()
            }
        }
    }

    fun reloadRequests() {
        uiState = uiState.copy(isUpdated = true)
        fetchRemoteRequests()
    }

    private fun fetchRemoteRequests() {
        uiState = uiState.copy(isLoading = true)
        viewModelScope.launch {
            val requestTypes = listOf(
                DataConstants.SeatAllocationRequest.TYPE_BOOKING,
                DataConstants.SeatAllocationRequest.TYPE_CHANGE,
                DataConstants.SeatAllocationRequest.TYPE_REMOVE
            )
            when (val result = repository.getPendingRequests(requestTypes)) {
                is DomainResult.Success -> {
                    Timber.d("fetchRequests Success: received ${result.value.size} requests from remote")
                    uiState = uiState.copy(
                        isLoading = false,
                        requests = result.value
                    )
                }
                is DomainResult.Failure -> {
                    val error = result.throwable?.message ?: "Failed to fetch requests"
                    Timber.e("fetchRequests Failure: $error")
                    uiState = uiState.copy(
                        isLoading = false,
                        eventSnackbar = triggered(error)
                    )
                }
            }
        }
    }


    fun approveRequest(request: OWSeatRequestRM) {
        val requestId = request.id ?: return
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            when (val result = repository.approveRequest(requestId)) {
                is DomainResult.Success -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        requests = uiState.requests.filter { it.id != requestId },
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

    fun rejectRequest(request: OWSeatRequestRM) {
        val requestId = request.id ?: return
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            when (val result = repository.rejectRequest(requestId)) {
                is DomainResult.Success -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        requests = uiState.requests.filter { it.id != requestId },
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

    fun navigateToSeatAllocationEdit(request: OWSeatRequestRM) {
        val route = "${NavDirectionsOwnerApp.OWSeatAllocationEdit.route}${request.seatAllocationId ?: ""}?allocationRequestId=${request.id ?: ""}&studentId=${request.studentId ?: ""}"
        appNavigator.tryNavigateToInApp(route)
    }

    fun navigateBack() {
        val resultArgs = OWSeatRequestsResultArg(
            resultArg = if (uiState.isUpdated) UiConstants.NavigationResultArgs.resultSuccess
            else UiConstants.NavigationResultArgs.resultCanceled
        )
        appNavigator.tryNavigateBack(
            result = resultArgs,
            resultKey = OWSeatRequestsResultArg.RESULT_KEY
        )
    }

    fun onConsumedSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
