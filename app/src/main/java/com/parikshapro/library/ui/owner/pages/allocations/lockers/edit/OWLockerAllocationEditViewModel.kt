package com.parikshapro.library.ui.owner.pages.allocations.lockers.edit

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
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAvailabilityReqDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAvailabilityResDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.lockers.OWLockerAllocationsRepository
import com.parikshapro.library.domain.owner.lockers.OWLockerRequestRepository
import com.parikshapro.library.domain.owner.offices.OWOfficesRepository
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.widgets.notifications.isDecidedRequestStatus
import com.parikshapro.library.ui.owner.pages.allocations.lockers.edit.forms.OWLockerAllocationFormState
import com.parikshapro.library.ui.pages.allocations.locker.edit.LockerAllocationEditResultArg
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
 * Created by Niraj Agent on 01-09-2026
 */
data class OWLockerAllocationEditUiState(
    val lockerAllocationId: Int? = null,
    val allocationRequestId: Int? = null,
    val lockerRequest: OWLockerRequestRM? = null,
    val lockerAllocation: LockerAllocationRM? = null,
    val student: StudentRM? = null,
    val office: OfficeRM? = null,
    val allocations: List<LockerAllocationRM> = emptyList(),
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val isDeleted: Boolean = false,
    val isMock: Boolean = false,
    val lockerRequests: List<OWLockerRequestRM> = emptyList(),
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class OWLockerAllocationEditViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
    val owAllocationsRepository: OWLockerAllocationsRepository,
    val officesRepository: OfficesRepository,
    val owOfficesRepository: OWOfficesRepository,
    val lockerRequestRepository: OWLockerRequestRepository,
    val studentsRepository: StudentsRepository,
    val preferenceStorage: PreferenceStorage
) : ViewModel() {

    var uiState by mutableStateOf(
        OWLockerAllocationEditUiState(
            lockerAllocationId = savedStateHandle.getNonBlankOrNullString("id")?.toIntOrNull(),
            allocationRequestId = savedStateHandle.getNonBlankOrNullString("allocationRequestId")?.toIntOrNull()
                ?: savedStateHandle.getNonBlankOrNullString("requestId")?.toIntOrNull()
        )
    )
        private set

    var formState = mutableStateOf(OWLockerAllocationFormState())

    init {
        val lockerNumber = savedStateHandle.getNonBlankOrNullString("lockerNumber")?.toIntOrNull()
        val studentId = savedStateHandle.getNonBlankOrNullString("studentId")?.toIntOrNull()
        val officeId = savedStateHandle.getNonBlankOrNullString("officeId")?.toIntOrNull()

        if (lockerNumber != null) {
            formState.value = formState.value.setInitialArgs(lockerNumber)
        }
        if (studentId != null) {
            formState.value = formState.value.setInitialStudentIdArg(studentId)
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

            // 1. If allocationRequestId is present, load the locker request first
            val requestId = uiState.allocationRequestId
            if (requestId != null) {
                loadLockerRequest(requestId)
            }

            // 2. Load locker allocation if lockerAllocationId is present (from nav args or lockerRequest.lockerAllocationId)
            val targetAllocationId = uiState.lockerAllocationId ?: uiState.lockerRequest?.lockerAllocationId
            if (targetAllocationId != null) {
                uiState = uiState.copy(lockerAllocationId = targetAllocationId)
                loadLockerAllocation()
            }

            // 3. Apply locker request details as changes on top of formState
            uiState.lockerRequest?.let { request ->
                formState.value = formState.value.bindRequest(request)
            }

            // 4. Load student, office, and allocations
            val targetStudentId = formState.value.studentId ?: uiState.lockerRequest?.studentId
            loadStudent(targetStudentId)
            loadOfficeAndDetails()

            uiState = uiState.copy(isInProgress = false)
        }
    }

    private suspend fun loadLockerRequest(requestId: Int) {
        val result = lockerRequestRepository.getRequestById(requestId)
        if (result is DomainResult.Success) {
            Timber.d("OWLockerAllocationEditViewModel loadLockerRequest Success: id=$requestId, type=${result.value.requestType}")
            uiState = uiState.copy(lockerRequest = result.value)
        } else if (result is DomainResult.Failure) {
            Timber.e(result.throwable, "OWLockerAllocationEditViewModel loadLockerRequest Failed: id=$requestId")
            triggerEventSnackbar(result.throwable?.message ?: "Failed to load request")
        }
    }

    private fun loadOfficeAndDetails() {
        viewModelScope.launch {
            val officeId = formState.value.officeId ?: return@launch
            loadOffice(officeId)
            loadAllocations()
            loadLockerRequests()
        }
    }

    fun resetLockerSelections() {
        if (formState.value.initialOfficeId != null && formState.value.officeId != formState.value.initialOfficeId) {
            formState.value = formState.value.resetLockerSelections()
            loadOfficeAndDetails()
        } else {
            formState.value = formState.value.resetLockerSelections()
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
                .map { state -> formValidate(state, uiState.lockerAllocation) }
                .distinctUntilChanged()
                .collect { newState -> formState.value = newState }
        }
    }

    private fun formValidate(state: OWLockerAllocationFormState, locker: LockerAllocationRM?): OWLockerAllocationFormState {
        val isValid = state.isValid()
        val isModified = state.isModified(locker)
        return state.copy(
            isEnabled = isValid && isModified,
            isDeleteEnabled = state.isForDelete()
        )
    }

    private fun setOffice(office: OfficeRM?) {
        uiState = uiState.copy(office = office)
        formState.value = formState.value.bindOffice(office)
        if ((office?.totalLocker ?: 0) <= 0 && office != null) triggerEventSnackbar("No Locker Available!")
    }

    fun bFormSubmit() {
        viewModelScope.launch {
            val dto = formState.value.toDto() ?: return@launch
            uiState = uiState.copy(isInProgress = true)

            var result: LockerAllocationRM? = null
            if (uiState.lockerAllocationId != null) {
                val availabilityDto = LockerAvailabilityReqDto(
                    uiState.lockerAllocationId!!, officeId = dto.officeId,
                    lockerNumber = dto.lockerNumber
                )
                val availability = checkAvailability(availabilityDto)
                if (availability == null || !availability.availability) {
                    if (availability?.availability == false) {
                        triggerEventSnackbar("Selected locker is not available")
                    }
                    uiState = uiState.copy(isInProgress = false)
                    return@launch
                }
                result = updateLockerAllocation(uiState.lockerAllocationId!!, dto)
            } else {
                result = createLockerAllocation(dto)
            }

            val isUpdate = uiState.lockerAllocationId != null
            uiState = uiState.copy(
                isInProgress = false,
                lockerAllocation = result ?: uiState.lockerAllocation,
                isUpdated = result != null
            )
            if (result != null) {
                triggerEventSnackbar(
                    if (isUpdate) "Locker allocation updated successfully" else "Locker allocated successfully"
                )
                delay(1000)
                navigateBack()
            }
        }
    }

    fun onConfirmRequest() {
        if (isDecidedRequestStatus(uiState.lockerRequest?.status)) {
            Timber.w("onConfirmRequest: Request is already decided")
            triggerEventSnackbar("This request can no longer be updated")
            return
        }
        val requestId = uiState.allocationRequestId ?: uiState.lockerRequest?.id
        if (requestId == null) {
            Timber.w("onConfirmRequest: Locker request ID is missing")
            triggerEventSnackbar("Locker request ID is missing")
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val success = approveLockerRequest(requestId)
            uiState = uiState.copy(isInProgress = false, isUpdated = success || uiState.isUpdated)
            if (success) {
                triggerEventSnackbar("Request approved successfully")
                delay(1000)
                navigateBack()
            }
        }
    }

    fun onRejectRequest() {
        if (isDecidedRequestStatus(uiState.lockerRequest?.status)) {
            Timber.w("onRejectRequest: Request is already decided")
            triggerEventSnackbar("This request can no longer be updated")
            return
        }
        val requestId = uiState.allocationRequestId ?: uiState.lockerRequest?.id
        if (requestId == null) {
            Timber.w("onRejectRequest: Locker request ID is missing")
            triggerEventSnackbar("Locker request ID is missing")
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val success = rejectLockerRequest(requestId)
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
            val result = if (uiState.lockerAllocationId != null) deleteLockerAllocation(uiState.lockerAllocationId!!) else null
            uiState = uiState.copy(isInProgress = false, isUpdated = result == true, isDeleted = result == true)
            if (result == true) {
                triggerEventSnackbar("Locker allocation removed successfully")
                delay(1000)
                navigateBack()
            }
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack(result = getResultArgs(), resultKey = LockerAllocationEditResultArg.RESULT_KEY)
    }

    fun navigateToLockerRequests() {
        appNavigator.tryNavigateToOtherApp(
            com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp.OWLockerRequests.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    private fun getResultArgs(): LockerAllocationEditResultArg {
        return if (uiState.isDeleted) {
            LockerAllocationEditResultArg(resultArg = UiConstants.NavigationResultArgs.resultSuccess, data = null, deleted = true)
        } else if (uiState.isUpdated) {
            LockerAllocationEditResultArg(resultArg = UiConstants.NavigationResultArgs.resultSuccess, data = uiState.lockerAllocation)
        } else {
            LockerAllocationEditResultArg(resultArg = UiConstants.NavigationResultArgs.resultCanceled, data = uiState.lockerAllocation)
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

    private suspend fun loadLockerAllocation() {
        if (uiState.lockerAllocationId == null) return
        val result = owAllocationsRepository.byId(uiState.lockerAllocationId!!)
        if (result is DomainResult.Success) {
            uiState = uiState.copy(lockerAllocation = result.value)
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

    private suspend fun loadLockerRequests() {
        val result = lockerRequestRepository.getPendingRequests(listOf(
            DataConstants.SeatAllocationRequest.TYPE_BOOKING,
            DataConstants.SeatAllocationRequest.TYPE_CHANGE,
            DataConstants.SeatAllocationRequest.TYPE_REMOVE
        ))
        if (result is DomainResult.Success) {
            Timber.d("OWLockerAllocationEditViewModel loadLockerRequests: ${result.value}")
            uiState = uiState.copy(lockerRequests = result.value)
        }
    }

    private suspend fun approveLockerRequest(requestId: Int): Boolean {
        return when (val result = lockerRequestRepository.approveRequest(requestId)) {
            is DomainResult.Success -> true
            is DomainResult.Failure -> {
                result.throwable?.printStackTrace()
                triggerEventSnackbar(result.throwable?.message ?: "Failed to approve request")
                false
            }
        }
    }

    private suspend fun rejectLockerRequest(requestId: Int): Boolean {
        return when (val result = lockerRequestRepository.rejectRequest(requestId)) {
            is DomainResult.Success -> true
            is DomainResult.Failure -> {
                result.throwable?.printStackTrace()
                triggerEventSnackbar(result.throwable?.message ?: "Failed to reject request")
                false
            }
        }
    }

    private suspend fun createLockerAllocation(dto: LockerAllocationEditDto): LockerAllocationRM? {
        val result = owAllocationsRepository.create(dto)
        return if (result is DomainResult.Success) result.value else {
            if (result is DomainResult.Failure) triggerEventSnackbar(result.throwable?.message ?: "Create failed")
            null
        }
    }

    private suspend fun updateLockerAllocation(id: Int, dto: LockerAllocationEditDto): LockerAllocationRM? {
        val result = owAllocationsRepository.update(id, dto)
        return if (result is DomainResult.Success) result.value else {
            if (result is DomainResult.Failure) triggerEventSnackbar(result.throwable?.message ?: "Update failed")
            null
        }
    }

    private suspend fun deleteLockerAllocation(id: Int): Boolean? {
        val result = owAllocationsRepository.delete(id)
        return if (result is DomainResult.Success) result.value else {
            if (result is DomainResult.Failure) triggerEventSnackbar(result.throwable?.message ?: "Delete failed")
            null
        }
    }

    private suspend fun checkAvailability(dto: LockerAvailabilityReqDto): LockerAvailabilityResDto? {
        val result = owAllocationsRepository.checkAvailability(dto)
        return if (result is DomainResult.Success) result.value else {
            if (result is DomainResult.Failure) triggerEventSnackbar(result.throwable?.message ?: "Availability check failed")
            null
        }
    }

    fun onConsumedEventSnackbar() { uiState = uiState.copy(eventSnackbar = consumed()) }
    fun triggerEventSnackbar(message: String) { uiState = uiState.copy(eventSnackbar = triggered(message)) }
}
