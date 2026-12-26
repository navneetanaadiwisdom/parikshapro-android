package com.parikshapro.library.ui.owner.pages.payments.requests.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.branch.owner.payments.dto.OWPaymentRequestEdit
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.lockers.OWLockerAllocationsRepository
import com.parikshapro.library.domain.owner.payments.OWPaymentRequestRepository
import com.parikshapro.library.domain.owner.seats.OWSeatAllocationsRepository
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.shifts.ShiftsRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.pages.payments.requests.OWPaymentRequestsResultArg
import com.parikshapro.library.ui.widgets.notifications.isDecidedRequestStatus
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.toIsoStringOrNull
import com.parikshapro.library.utils.getNonBlankOrNullString
import timber.log.Timber
import java.util.Calendar
import java.util.Date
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
    val validFrom: Date? = null,
    val validTo: Date? = null,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class OWPaymentRequestDetailViewModel @Inject constructor(
    private val repository: OWPaymentRequestRepository,
    private val studentsRepository: StudentsRepository,
    private val officesRepository: OfficesRepository,
    private val shiftsRepository: ShiftsRepository,
    private val seatAllocationsRepository: OWSeatAllocationsRepository,
    private val lockerAllocationsRepository: OWLockerAllocationsRepository,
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
                    request = req,
                    validFrom = null,
                    validTo = null
                )
                enrichRequestDetails(req)
                if (isDecidedRequestStatus(req.status)) {
                    applyStoredRequestPeriod(req)
                } else {
                    applyNextAllocationPeriod(req)
                }
                uiState = uiState.copy(isLoading = false)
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

    /* ********************************************************************
     *                              Domain
     */

    private fun applyStoredRequestPeriod(req: OWPaymentRequestRM) {
        uiState = uiState.copy(
            validFrom = req.validFrom.fromIsoToDateOrNull(),
            validTo = req.validTo.fromIsoToDateOrNull()
        )
    }

    private suspend fun applyNextAllocationPeriod(req: OWPaymentRequestRM) {
        val seatOrLocker = req.kind.equals(DataConstants.PaymentRequest.KIND_SEAT, ignoreCase = true)
                || req.kind.equals(DataConstants.PaymentRequest.KIND_LOCKER, ignoreCase = true)
        if (!seatOrLocker) return

        val previousValidTo = loadPreviousAllocationValidTo(req) ?: return
        val nextFrom = nextDateAfter(previousValidTo)
        val nextTo = thirtyDayPeriodEnd(nextFrom)
        uiState = uiState.copy(validFrom = nextFrom, validTo = nextTo)
    }

    private suspend fun loadPreviousAllocationValidTo(req: OWPaymentRequestRM): Date? {
        val validToIso = if (req.kind.equals(DataConstants.PaymentRequest.KIND_SEAT, ignoreCase = true)) {
            val allocationId = req.seatAllocationId
            if (allocationId == null) {
                Timber.w("Seat payment request allocation ID is missing")
                uiState = uiState.copy(eventSnackbar = triggered("Seat allocation is missing"))
                return null
            }
            when (val result = seatAllocationsRepository.byId(allocationId)) {
                is DomainResult.Success -> result.value.validTo
                is DomainResult.Failure -> {
                    result.throwable?.printStackTrace()
                    uiState = uiState.copy(
                        eventSnackbar = triggered(result.throwable?.message ?: "Failed to load seat allocation")
                    )
                    return null
                }
            }
        } else {
            val allocationId = req.lockerAllocationId
            if (allocationId == null) {
                Timber.w("Locker payment request allocation ID is missing")
                uiState = uiState.copy(eventSnackbar = triggered("Locker allocation is missing"))
                return null
            }
            when (val result = lockerAllocationsRepository.byId(allocationId)) {
                is DomainResult.Success -> result.value.validTo
                is DomainResult.Failure -> {
                    result.throwable?.printStackTrace()
                    uiState = uiState.copy(
                        eventSnackbar = triggered(result.throwable?.message ?: "Failed to load locker allocation")
                    )
                    return null
                }
            }
        }

        val previousValidTo = validToIso.fromIsoToDateOrNull()
        if (previousValidTo == null) {
            Timber.w("Previous allocation valid till is missing")
            uiState = uiState.copy(eventSnackbar = triggered("Previous allocation end date is missing"))
        }
        return previousValidTo
    }

    private fun nextDateAfter(date: Date): Date {
        return Calendar.getInstance().apply {
            time = date
            add(Calendar.DAY_OF_MONTH, 1)
        }.time
    }

    private fun thirtyDayPeriodEnd(validFrom: Date): Date {
        return Calendar.getInstance().apply {
            time = validFrom
            add(Calendar.DAY_OF_MONTH, 29)
        }.time
    }

    fun onValidFromChange(date: Date?) {
        if (isDecidedRequestStatus(uiState.request?.status)) return
        uiState = uiState.copy(validFrom = date)
    }

    fun onValidToChange(date: Date?) {
        if (isDecidedRequestStatus(uiState.request?.status)) return
        uiState = uiState.copy(validTo = date)
    }

    fun approveRequest() {
        val request = uiState.request ?: return
        if (isDecidedRequestStatus(request.status)) {
            Timber.w("approveRequest: Request is already decided")
            uiState = uiState.copy(eventSnackbar = triggered("This request can no longer be updated"))
            return
        }
        val id = request.id ?: return
        val seatOrLocker = request.kind.equals(DataConstants.PaymentRequest.KIND_SEAT, ignoreCase = true)
                || request.kind.equals(DataConstants.PaymentRequest.KIND_LOCKER, ignoreCase = true)
        if (seatOrLocker) {
            val validFrom = uiState.validFrom
            val validTo = uiState.validTo
            if (validFrom == null || validTo == null) {
                uiState = uiState.copy(eventSnackbar = triggered("Select allocation start and end dates"))
                return
            }
            if (validTo.before(validFrom)) {
                uiState = uiState.copy(eventSnackbar = triggered("Allocation end date cannot be before the start date"))
                return
            }
        }
        uiState = uiState.copy(isLoading = true)
        viewModelScope.launch {
            val body = if (seatOrLocker) {
                OWPaymentRequestEdit(
                    validFrom = uiState.validFrom.toIsoStringOrNull(),
                    validTo = uiState.validTo.toIsoStringOrNull()
                )
            } else {
                null
            }
            val result = repository.approveRequest(id, request.kind, body)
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
        if (isDecidedRequestStatus(uiState.request?.status)) {
            Timber.w("rejectRequest: Request is already decided")
            uiState = uiState.copy(eventSnackbar = triggered("This request can no longer be updated"))
            return
        }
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
