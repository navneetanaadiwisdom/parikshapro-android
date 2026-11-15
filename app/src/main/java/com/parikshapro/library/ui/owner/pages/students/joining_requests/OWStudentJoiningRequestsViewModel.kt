package com.parikshapro.library.ui.owner.pages.students.joining_requests

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.students.OWJoinLibraryRepository
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.di.AppModule
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named
import timber.log.Timber

/**
 * Created by Niraj Agent on 26-08-2026
 */

data class OWStudentJoiningRequestsUiState(
    val isLoading: Boolean = false,
    val requests: List<OWJoinLibraryRequestRM> = emptyList(),
    val successRequest: OWJoinLibraryRequestRM? = null,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class OWStudentJoiningRequestsViewModel @Inject constructor(
    private val repository: OWJoinLibraryRepository,
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator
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
        Timber.d("approveRequest: student details: ${request.displayStudent ?: request.student}")
        val requestId = request.id ?: run {
            Timber.w("approveRequest: ID is missing")
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            when (val result = repository.approveRequest(requestId)) {
                is DomainResult.Success -> {
                    Timber.d("approveRequest Success: student details: ${result.value.student}")
                    // Remove from list and show success
                    uiState = uiState.copy(
                        isLoading = false,
                        requests = uiState.requests.filter { it.id != requestId },
                        successRequest = request.copy(status = result.value.status,
                            student = result.value.student),
                        isUpdated = true
                    )
                }
                is DomainResult.Failure -> {
                    Timber.e("approveRequest Failure: ${result.throwable?.message}")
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
        val resultArgs = OWStudentJoiningRequestsResultArg(
            resultArg = if (uiState.isUpdated) UiConstants.NavigationResultArgs.resultSuccess
            else UiConstants.NavigationResultArgs.resultCanceled
        )
        appNavigator.tryNavigateBack(
            result = resultArgs,
            resultKey = OWStudentJoiningRequestsResultArg.RESULT_KEY
        )
    }

    fun onDismissSuccess() {
        uiState = uiState.copy(successRequest = null)
    }

    fun onOpenStudent(studentId: Int) {
        val approvedStudent = uiState.successRequest?.student
        Timber.d("onOpenStudent: studentId=$studentId, student details: $approvedStudent")
        if (approvedStudent?.id != studentId) {
            Timber.w("onOpenStudent: studentId=$studentId is not an approved student id=${approvedStudent?.id}")
            return
        }
        onDismissSuccess()
        navigateToStudentDetail(studentId)
    }

    fun navigateToStudentDetail(studentId: Int) {
        appNavigator.tryNavigateToInApp("${NavDirectionsOwnerApp.StudentDetails.route}$studentId")
    }

    fun onConsumedSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
