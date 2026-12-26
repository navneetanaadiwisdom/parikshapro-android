package com.parikshapro.library.ui.owner.pages.allocations.seats.edit

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAvailabilityReqDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAvailabilityResDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.offices.OWOfficesRepository
import com.parikshapro.library.domain.owner.seats.OWSeatAllocationsRepository
import com.parikshapro.library.domain.owner.seats.OWSeatRequestRepository
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.widgets.notifications.isDecidedRequestStatus
import com.parikshapro.library.ui.owner.pages.allocations.seats.edit.forms.OWSeatAllocationFormState
import com.parikshapro.library.ui.pages.allocations.seats.edit.SeatAllocationEditResultArg
import com.parikshapro.library.utils.getNonBlankOrNullString
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 28-08-2026
 */
data class OWSeatAllocationEditUiState(
    val seatAllocationId: Int? = null,
    val allocationRequestId: Int? = null,
    val seatRequest: OWSeatRequestRM? = null,
    val seatAllocation: SeatAllocationRM? = null,
    val student: StudentRM? = null,
    val office: OfficeRM? = null,
    val shifts: List<ShiftRM> = emptyList(),
    val allocations: List<SeatAllocationRM> = emptyList(),
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val isDeleted: Boolean = false,
    val isMock: Boolean = false,
    val seatRequests: List<OWSeatRequestRM> = emptyList(),
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class OWSeatAllocationEditViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
    val owAllocationsRepository: OWSeatAllocationsRepository,
    val officesRepository: OfficesRepository,
    val owOfficesRepository: OWOfficesRepository,
    val seatRequestRepository: OWSeatRequestRepository,
    val studentsRepository: StudentsRepository,
    val preferenceStorage: PreferenceStorage
) : ViewModel() {

    var uiState by mutableStateOf(
        OWSeatAllocationEditUiState(
            seatAllocationId = savedStateHandle.getNonBlankOrNullString("id")?.toIntOrNull(),
            allocationRequestId = savedStateHandle.getNonBlankOrNullString("allocationRequestId")?.toIntOrNull()
        )
    )
        private set

    var formState = mutableStateOf(OWSeatAllocationFormState())

    init {
        val selectedShiftIds = savedStateHandle.getNonBlankOrNullString("shiftIds")
            ?.split(",")?.mapNotNull { it.toIntOrNull() } ?: emptyList()
        val seatNumber = savedStateHandle.getNonBlankOrNullString("seatNumber")?.toIntOrNull()
        val studentId = savedStateHandle.getNonBlankOrNullString("studentId")?.toIntOrNull()
        val officeId = savedStateHandle.getNonBlankOrNullString("officeId")?.toIntOrNull()

        if (seatNumber != null && selectedShiftIds.isNotEmpty()) {
            formState.value = formState.value.setInitialArgs(selectedShiftIds, seatNumber)
        }
        if (studentId != null) {
            formState.value = formState.value.setInitialStudentIdArg(studentId)
            viewModelScope.launch { loadStudent(studentId) }
        }
        if (officeId != null) {
            formState.value = formState.value.setInitialOfficeIdArg(officeId)
        }

        viewModelScope.launch {
            val isMock = preferenceStorage.isMockMode.first() ?: true
            uiState = uiState.copy(isMock = isMock)
            loadStates()
        }
        observeFormChanges()
    }

    fun loadStates(isUpdated: Boolean = false) {
        if (isUpdated) uiState = uiState.copy(isUpdated = true)
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            if (uiState.allocationRequestId != null) {
                loadAllocationRequest(uiState.allocationRequestId!!)
            }

            val targetAllocationId = uiState.seatAllocationId ?: uiState.seatRequest?.seatAllocationId
            if (targetAllocationId != null) {
                uiState = uiState.copy(seatAllocationId = targetAllocationId)
                loadSeatAllocation()
            }

            uiState.seatRequest?.let { request ->
                formState.value = formState.value.bindRequest(request)
            }

            val targetStudentId = formState.value.studentId ?: uiState.seatRequest?.studentId
            loadStudent(targetStudentId)
            loadOfficeAndDetails()

            uiState = uiState.copy(isInProgress = false)
        }
    }

    private suspend fun loadAllocationRequest(requestId: Int) {
        val result = seatRequestRepository.getRequestById(requestId)
        if (result is DomainResult.Success) {
            Timber.d("OWSeatAllocationEditViewModel loadAllocationRequest Success: id=$requestId, requestType=${result.value.requestType}")
            uiState = uiState.copy(seatRequest = result.value)
        } else if (result is DomainResult.Failure) {
            Timber.e(result.throwable, "OWSeatAllocationEditViewModel loadAllocationRequest Failed: id=$requestId")
            triggerEventSnackbar(result.throwable?.message ?: "Failed to load request")
        }
    }

    private fun loadOfficeAndDetails() {
        viewModelScope.launch {
            val officeId = formState.value.officeId ?: return@launch
            loadOffice(officeId)
            loadAllocations()
            loadSeatRequests()
        }
    }

    fun resetSeatSelections() {
        if (formState.value.initialOfficeId != null && formState.value.officeId != formState.value.initialOfficeId) {
            formState.value = formState.value.resetSeatSelections()
            loadOfficeAndDetails()
        } else {
            formState.value = formState.value.resetSeatSelections()
        }
    }

    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { formState.value.studentId }
                .distinctUntilChanged()
                .collect { id ->
                    if (id != uiState.student?.id) {
                        loadStudent(id)
                    }
                }
        }
        viewModelScope.launch {
            snapshotFlow { formState.value.officeId }
                .distinctUntilChanged()
                .collect { id ->
                    if (id != uiState.office?.id) {
                        loadOfficeAndDetails()
                    }
                }
        }
        viewModelScope.launch {
            snapshotFlow { formState.value }
                .map { state -> formValidate(state, uiState.seatAllocation) }
                .distinctUntilChanged()
                .collect { newState -> formState.value = newState }
        }
    }

    private fun formValidate(state: OWSeatAllocationFormState, seat: SeatAllocationRM?): OWSeatAllocationFormState {
        val isValid = state.isValid()
        val isModified = state.isModified(seat)
        return state.copy(
            isEnabled = isValid && isModified,
            isDeleteEnabled = state.isForDelete()
        )
    }

    private fun setOffice(office: OfficeRM?) {
        uiState = uiState.copy(
            shifts = office?.shifts ?: emptyList(),
            office = office,
        )
        formState.value = formState.value.bindOffice(office)
        if (office?.shifts.isNullOrEmpty() && office != null) triggerEventSnackbar("No Shift available!")
    }

    fun bFormSubmit() {
        viewModelScope.launch {
            val dto = formState.value.toDto() ?: return@launch
            uiState = uiState.copy(isInProgress = true)
            
            var result: SeatAllocationRM? = null
            if (uiState.seatAllocationId != null) {
                val availabilityDto = SeatAvailabilityReqDto(
                    uiState.seatAllocationId!!, officeId = dto.officeId,
                    seatNumber = dto.seatNumber,
                    shiftIds = formState.value.selectedShiftIds
                )
                val availability = checkAvailability(availabilityDto)
                if (availability == null || !availability.availability) {
                    if (availability?.availability == false) {
                        triggerEventSnackbar("Selected seat is not available")
                    }
                    uiState = uiState.copy(isInProgress = false)
                    return@launch
                }
                result = updateSeatAllocation(uiState.seatAllocationId!!, dto)
            } else {
                result = createSeatAllocation(dto)
            }

            val isUpdate = uiState.seatAllocationId != null
            uiState = uiState.copy(
                isInProgress = false,
                seatAllocation = result ?: uiState.seatAllocation,
                isUpdated = result != null
            )
            if (result != null) {
                triggerEventSnackbar(
                    if (isUpdate) "Seat allocation updated successfully" else "Seat allocated successfully"
                )
                delay(1000)
                navigateBack()
            }
        }
    }

    fun onConfirmRequest() {
        if (isDecidedRequestStatus(uiState.seatRequest?.status)) {
            Timber.w("onConfirmRequest: Request is already decided")
            triggerEventSnackbar("This request can no longer be updated")
            return
        }
        val requestId = uiState.allocationRequestId ?: uiState.seatRequest?.id
        if (requestId == null) {
            Timber.w("onConfirmRequest: Seat request ID is missing")
            triggerEventSnackbar("Seat request ID is missing")
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val success = approveSeatRequest(requestId)
            uiState = uiState.copy(isInProgress = false, isUpdated = success || uiState.isUpdated)
            if (success) {
                triggerEventSnackbar("Request approved successfully")
                delay(1000)
                navigateBack()
            }
        }
    }

    fun onRejectRequest() {
        if (isDecidedRequestStatus(uiState.seatRequest?.status)) {
            Timber.w("onRejectRequest: Request is already decided")
            triggerEventSnackbar("This request can no longer be updated")
            return
        }
        val requestId = uiState.allocationRequestId ?: uiState.seatRequest?.id
        if (requestId == null) {
            Timber.w("onRejectRequest: Seat request ID is missing")
            triggerEventSnackbar("Seat request ID is missing")
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val success = rejectSeatRequest(requestId)
            uiState = uiState.copy(isInProgress = false, isUpdated = success || uiState.isUpdated)
            if (success) {
                triggerEventSnackbar("Request rejected")
                delay(1000)
                navigateBack()
            }
        }
    }

    fun bFormDelete() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val result = if (uiState.seatAllocationId != null) deleteSeatAllocation(uiState.seatAllocationId!!) else null
            uiState = uiState.copy(isInProgress = false, isUpdated = result == true, isDeleted = result == true)
            if (result == true) {
                triggerEventSnackbar("Seat allocation removed successfully")
                delay(1000)
                navigateBack()
            }
        }
    }

    fun navigateToAddShift() {
        appNavigator.tryNavigateToInApp("${NavDirectionsOwnerApp.ShiftEdit.route}?officeId=${uiState.office?.id}")
    }


    fun navigateBack() {
        appNavigator.tryNavigateBack(result = getResultArgs(), resultKey = SeatAllocationEditResultArg.RESULT_KEY)
    }

    private fun getResultArgs(): SeatAllocationEditResultArg {
        return if (uiState.isDeleted) {
            SeatAllocationEditResultArg(resultArg = UiConstants.NavigationResultArgs.resultSuccess, data = null, deleted = true)
        } else if (uiState.isUpdated) {
            SeatAllocationEditResultArg(resultArg = UiConstants.NavigationResultArgs.resultSuccess, data = uiState.seatAllocation)
        } else {
            SeatAllocationEditResultArg(resultArg = UiConstants.NavigationResultArgs.resultCanceled, data = uiState.seatAllocation)
        }
    }

    private suspend fun loadOffice(officeId: Int?) {
        if (officeId == null) {
            setOffice(null)
            return
        }
        val result = if (uiState.isMock) owOfficesRepository.getOffices() else officesRepository.byId(officeId)
        if (result is DomainResult.Success) {
            val office = if (uiState.isMock) (result.value as List<*>).filterIsInstance<OfficeRM>().find { it.id == officeId } else result.value as OfficeRM
            setOffice(office)
        } else if (result is DomainResult.Failure) {
            triggerEventSnackbar(result.throwable?.message ?: "Failed to load office")
        }
    }

    private suspend fun loadSeatAllocation() {
        if (uiState.seatAllocationId == null) return
        val result = owAllocationsRepository.byId(uiState.seatAllocationId!!)
        if (result is DomainResult.Success) {
            uiState = uiState.copy(seatAllocation = result.value)
            formState.value = formState.value.bind(result.value)
            loadStudent(result.value.studentId)
        } else if (result is DomainResult.Failure) {
            triggerEventSnackbar(result.throwable?.message ?: "Failed to load allocation")
        }
    }

    private suspend fun loadStudent(studentId: Int?) {
        if (studentId == null) return
        val result = studentsRepository.byId(studentId, isLocalFirst = true)
        if (result is DomainResult.Success) {
            uiState = uiState.copy(student = result.value)
        }
    }

    private suspend fun loadAllocations() {
        val officeId = uiState.office?.id ?: return
        val result = owAllocationsRepository.getAllocations(officeId)
        if (result is DomainResult.Success) {
            uiState = uiState.copy(allocations = result.value)
        } else if (result is DomainResult.Failure) {
            triggerEventSnackbar(result.throwable?.message ?: "Failed to load allocations")
        }
    }

    private suspend fun loadSeatRequests() {
        val result = seatRequestRepository.getPendingRequests(listOf(
            DataConstants.SeatAllocationRequest.TYPE_BOOKING,
            DataConstants.SeatAllocationRequest.TYPE_CHANGE,
            DataConstants.SeatAllocationRequest.TYPE_REMOVE
        ))
        if (result is DomainResult.Success) {
            Timber.d("OWSeatAllocationEditViewModel loadSeatRequests: ${result}")
            uiState = uiState.copy(seatRequests = result.value)
        }
    }

    private suspend fun approveSeatRequest(requestId: Int): Boolean {
        return when (val result = seatRequestRepository.approveRequest(requestId)) {
            is DomainResult.Success -> true
            is DomainResult.Failure -> {
                result.throwable?.printStackTrace()
                triggerEventSnackbar(result.throwable?.message ?: "Failed to approve request")
                false
            }
        }
    }

    private suspend fun rejectSeatRequest(requestId: Int): Boolean {
        return when (val result = seatRequestRepository.rejectRequest(requestId)) {
            is DomainResult.Success -> true
            is DomainResult.Failure -> {
                result.throwable?.printStackTrace()
                triggerEventSnackbar(result.throwable?.message ?: "Failed to reject request")
                false
            }
        }
    }

    private suspend fun createSeatAllocation(dto: SeatAllocationEditDto): SeatAllocationRM? {
        val result = owAllocationsRepository.create(dto)
        return if (result is DomainResult.Success) result.value else {
            if (result is DomainResult.Failure) triggerEventSnackbar(result.throwable?.message ?: "Create failed")
            null
        }
    }

    private suspend fun updateSeatAllocation(id: Int, dto: SeatAllocationEditDto): SeatAllocationRM? {
        val result = owAllocationsRepository.update(id, dto)
        return if (result is DomainResult.Success) result.value else {
            if (result is DomainResult.Failure) triggerEventSnackbar(result.throwable?.message ?: "Update failed")
            null
        }
    }

    private suspend fun deleteSeatAllocation(id: Int): Boolean? {
        val result = owAllocationsRepository.delete(id)
        return if (result is DomainResult.Success) result.value else {
            if (result is DomainResult.Failure) triggerEventSnackbar(result.throwable?.message ?: "Delete failed")
            null
        }
    }

    private suspend fun checkAvailability(dto: SeatAvailabilityReqDto): SeatAvailabilityResDto? {
        val result = owAllocationsRepository.checkAvailability(dto)
        return if (result is DomainResult.Success) result.value else {
            if (result is DomainResult.Failure) triggerEventSnackbar(result.throwable?.message ?: "Availability check failed")
            null
        }
    }

    fun onConsumedEventSnackbar() { uiState = uiState.copy(eventSnackbar = consumed()) }
    fun triggerEventSnackbar(message: String) { uiState = uiState.copy(eventSnackbar = triggered(message)) }
}
