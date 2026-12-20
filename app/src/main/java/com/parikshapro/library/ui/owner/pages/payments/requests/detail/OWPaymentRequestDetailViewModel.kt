package com.parikshapro.library.ui.owner.pages.payments.requests.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.payments.OWPaymentRequestRepository
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.shifts.ShiftsRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.pages.payments.requests.OWPaymentRequestsResultArg
import com.parikshapro.library.utils.getNonBlankOrNullString
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 21-09-2026
 */
data class OWPaymentRequestDetailUiState(
    val isLoading: Boolean = false,
    val kind: String? = null,
    val request: OWPaymentRequestRM? = null,
    val officeName: String? = null,
    val shiftNames: List<String> = emptyList(),
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class OWPaymentRequestDetailViewModel @Inject constructor(
    private val repository: OWPaymentRequestRepository,
    private val studentsRepository: StudentsRepository,
    private val officesRepository: OfficesRepository,
    private val shiftsRepository: ShiftsRepository,
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    var uiState by mutableStateOf(
        OWPaymentRequestDetailUiState(
            kind = savedStateHandle.getNonBlankOrNullString("kind")
        )
    )
        private set

    init {
        val id = savedStateHandle.getNonBlankOrNullString("id")?.toIntOrNull()
        val kind = uiState.kind
        if (id != null) {
            fetchRequest(id, kind)
        }
    }

    private fun fetchRequest(id: Int, kind: String?) {
        uiState = uiState.copy(isLoading = true)
        viewModelScope.launch {
            val result = repository.getRequestById(id, kind)
            if (result is DomainResult.Success) {
                val req = result.value
                uiState = uiState.copy(
                    isLoading = false,
                    request = req
                )
                enrichRequestDetails(req)
            } else if (result is DomainResult.Failure) {
                uiState = uiState.copy(
                    isLoading = false,
                    eventSnackbar = triggered(result.throwable?.message ?: "Failed to fetch request")
                )
            }
        }
    }

    private suspend fun enrichRequestDetails(req: OWPaymentRequestRM) {
        if (req.student == null && req.studentId != null) {
            val studentResult = studentsRepository.byId(req.studentId, isLocalFirst = true)
            if (studentResult is DomainResult.Success) {
                uiState = uiState.copy(
                    request = uiState.request?.copy(student = studentResult.value)
                )
            }
        }

        val shiftIds = req.shiftId
            ?.split(",")
            ?.mapNotNull { it.trim().toIntOrNull() }
            .orEmpty()

        var resolvedOfficeName: String? = null
        var officeShiftsById: Map<Int, String> = emptyMap()

        if (req.officeId != null) {
            val officeResult = officesRepository.byId(req.officeId, isLocalFirst = true)
            if (officeResult is DomainResult.Success) {
                val office = officeResult.value
                resolvedOfficeName = office.name
                officeShiftsById = office.shifts
                    ?.mapNotNull { shift ->
                        shift.shiftName?.takeIf { it.isNotBlank() }?.let { shift.id to it }
                    }
                    ?.toMap()
                    .orEmpty()
            }
        }

        val resolvedShiftNames = if (req.kind == "SEAT" && shiftIds.isNotEmpty()) {
            shiftIds.mapNotNull { id ->
                officeShiftsById[id] ?: run {
                    val shiftResult = shiftsRepository.byId(id, isLocalFirst = true)
                    if (shiftResult is DomainResult.Success) {
                        shiftResult.value.shiftName?.takeIf { it.isNotBlank() }
                    } else {
                        null
                    }
                }
            }
        } else {
            emptyList()
        }

        uiState = uiState.copy(
            officeName = resolvedOfficeName ?: uiState.officeName,
            shiftNames = resolvedShiftNames
        )
    }

    fun approveRequest() {
        val id = uiState.request?.id ?: return
        uiState = uiState.copy(isLoading = true)
        viewModelScope.launch {
            val result = repository.approveRequest(id, uiState.request?.kind)
            if (result is DomainResult.Success) {
                uiState = uiState.copy(
                    isLoading = false,
                    isUpdated = true,
                    eventSnackbar = triggered("Request approved successfully")
                )
                navigateBack()
            } else if (result is DomainResult.Failure) {
                uiState = uiState.copy(
                    isLoading = false,
                    eventSnackbar = triggered(result.throwable?.message ?: "Approval failed")
                )
            }
        }
    }

    fun rejectRequest() {
        val id = uiState.request?.id ?: return
        uiState = uiState.copy(isLoading = true)
        viewModelScope.launch {
            val result = repository.rejectRequest(id, uiState.request?.kind)
            if (result is DomainResult.Success) {
                uiState = uiState.copy(
                    isLoading = false,
                    isUpdated = true,
                    eventSnackbar = triggered("Request rejected")
                )
                navigateBack()
            } else if (result is DomainResult.Failure) {
                uiState = uiState.copy(
                    isLoading = false,
                    eventSnackbar = triggered(result.throwable?.message ?: "Rejection failed")
                )
            }
        }
    }

    fun navigateBack() {
        val resultArgs = OWPaymentRequestsResultArg(
            resultArg = if (uiState.isUpdated) UiConstants.NavigationResultArgs.resultSuccess
            else UiConstants.NavigationResultArgs.resultCanceled
        )
        appNavigator.tryNavigateBack(
            result = resultArgs,
            resultKey = OWPaymentRequestsResultArg.RESULT_KEY
        )
    }

    fun onConsumedSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
