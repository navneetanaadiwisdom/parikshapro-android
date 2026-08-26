package com.parikshapro.library.ui.owner.pages.students.joining_requests

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.students.OWJoinLibraryRepository
import com.parikshapro.library.types.students.OWJoinLibraryRequestRM
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created by AI Agent on 26-08-2026
 */

data class OWStudentJoiningRequestsUiState(
    val isLoading: Boolean = false,
    val requests: List<OWJoinLibraryRequestRM> = emptyList(),
    val successRequest: OWJoinLibraryRequestRM? = null,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class OWStudentJoiningRequestsViewModel @Inject constructor(
    private val repository: OWJoinLibraryRepository
) : ViewModel() {

    var uiState by mutableStateOf(OWStudentJoiningRequestsUiState())
        private set

    init {
        fetchRequests()
    }

    fun fetchRequests() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            when (val result = repository.getPendingRequests()) {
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

    fun approveRequest(request: OWJoinLibraryRequestRM) {
        val requestId = request.id ?: return
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            when (val result = repository.approveRequest(requestId)) {
                is DomainResult.Success -> {
                    // Remove from list and show success
                    uiState = uiState.copy(
                        isLoading = false,
                        requests = uiState.requests.filter { it.id != requestId },
                        successRequest = result.value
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

    fun rejectRequest(request: OWJoinLibraryRequestRM) {
        val requestId = request.id ?: return
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            when (val result = repository.rejectRequest(requestId)) {
                is DomainResult.Success -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        requests = uiState.requests.filter { it.id != requestId },
                        eventSnackbar = triggered("Request rejected")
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

    fun onDismissSuccess() {
        uiState = uiState.copy(successRequest = null)
    }

    fun onConsumedSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
