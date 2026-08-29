package com.parikshapro.library.ui.owner.pages.seats.requests

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.seats.OWSeatRequestRepository
import com.parikshapro.library.types.students.OWSeatRequestRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.di.AppModule
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 28-08-2026
 */

data class OWSeatRequestsUiState(
    val isLoading: Boolean = false,
    val requests: List<OWSeatRequestRM> = emptyList(),
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class OWSeatRequestsViewModel @Inject constructor(
    private val repository: OWSeatRequestRepository,
    private val savedStateHandle: SavedStateHandle,
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator
) : ViewModel() {

    companion object {
        const val KEY_SPECIAL_REQUESTS = "special_requests"
    }

    var uiState by mutableStateOf(OWSeatRequestsUiState())
        private set

    init {
        fetchRequests()
    }

    fun fetchRequests() {
        val specialCaseRequests = savedStateHandle.get<List<OWSeatRequestRM>>(KEY_SPECIAL_REQUESTS)
        if (specialCaseRequests != null) {
            uiState = uiState.copy(
                requests = specialCaseRequests,
                isLoading = false
            )
            return
        }

        viewModelScope.launch {
            val requestTypes = listOf(
                DataConstants.SeatRequest.TYPE_BOOKING,
                DataConstants.SeatRequest.TYPE_CHANGE,
                DataConstants.SeatRequest.TYPE_REMOVE
            )
            when (val result = repository.getPendingRequests(requestTypes)) {
                is DomainResult.Success -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        requests = result.value
                    )
                }
                is DomainResult.Failure -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        eventSnackbar = triggered(result.throwable?.message ?: "Failed to fetch requests")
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
