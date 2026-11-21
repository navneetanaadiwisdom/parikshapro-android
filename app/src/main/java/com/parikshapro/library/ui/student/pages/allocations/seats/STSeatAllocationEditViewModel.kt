package com.parikshapro.library.ui.student.pages.allocations.seats

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.allocations.STSeatAllocationsRepository
import com.parikshapro.library.domain.student.offices.STOfficesRepository
import com.parikshapro.library.domain.student.tenants.STTenantsRepository
import com.parikshapro.library.types.branch.student.STSeatRequestRM
import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.student.pages.allocations.seats.forms.STSeatAllocationFormState
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.utils.getNonBlankOrNullString
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 27-08-2026
 */

data class STSeatAllocationEditUiState(
    val isLoading: Boolean = false,
    val tenantId: String? = null,
    val tenant: STTenantRM? = null,
    val offices: List<OfficeRM> = emptyList(),
    val currentOffice: OfficeRM? = null,
    val currentShifts: List<ShiftRM> = emptyList(),
    val allAllocations: List<SeatAllocationRM> = emptyList(),
    val isUpdated: Boolean = false,
    val submittedRequest: STSeatRequestRM? = null,
    val submittedRequestType: String? = null,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class STSeatAllocationEditViewModel @Inject constructor(
    private val tenantsRepository: STTenantsRepository,
    private val officesRepository: STOfficesRepository,
    private val allocationsRepository: STSeatAllocationsRepository,
    private val preferenceStorage: PreferenceStorage,
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    var uiState by mutableStateOf(
        STSeatAllocationEditUiState(
            tenantId = savedStateHandle.getNonBlankOrNullString("tenantId")
        )
    )
        private set

    var formState = mutableStateOf(STSeatAllocationFormState())

    init {
        loadInitialData()
        observeFormChanges()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            val userId = preferenceStorage.studentUserId.first() ?: run {
                uiState = uiState.copy(isLoading = false, eventSnackbar = triggered("Session student ID missing"))
                return@launch
            }
            val emailId = preferenceStorage.studentEmailId.first() ?: ""
            val tenantId = uiState.tenantId ?: ""

            Timber.d("#st_seat_edit loadInitialData: userId=$userId, emailId=$emailId, tenantId=$tenantId")

            if (tenantId.isEmpty()) {
                Timber.w("loadInitialData: tenantId is empty")
                uiState = uiState.copy(isLoading = false, eventSnackbar = triggered("Tenant ID missing"))
                return@launch
            }

            val tenantResult = tenantsRepository.getTenantDetails(userId, emailId, tenantId)
            if (tenantResult is DomainResult.Success) {
                val tenant = tenantResult.value
                Timber.d("#st_seat_edit loadInitialData: tenant details loaded successfully")
                uiState = uiState.copy(tenant = tenant)
                formState.value = formState.value.bind(tenant, userId)
                
                // Load all offices for selection
                loadOffices(tenantId)
                
                // Load current/requested office details if student has allocation or pending request
                val targetOfficeId = formState.value.officeId 
                    ?: tenant.pendingSeatRequest?.office?.id 
                    ?: tenant.seatAllocation?.office?.id

                targetOfficeId?.let { officeId ->
                    Timber.d("#st_seat_edit loadInitialData: loading office details for office $officeId")
                    loadCurrentOfficeDetails(officeId)
                    loadAllAllocations(officeId)
                }
            } else if (tenantResult is DomainResult.Failure) {
                Timber.e(tenantResult.throwable, "loadInitialData: failed to load tenant details")
                uiState = uiState.copy(eventSnackbar = triggered("Failed to load details"))
            }
            uiState = uiState.copy(isLoading = false)
        }
    }

    private suspend fun loadOffices(tenantId: String) {
        Timber.d("#st_seat_edit loadOffices for tenant: $tenantId")
        val result = officesRepository.getOfficesByTenantId(tenantId)
        if (result is DomainResult.Success) {
            Timber.d("#st_seat_edit loadOffices: ${result.value.data.size} offices found")
            uiState = uiState.copy(offices = result.value.data)
        } else if (result is DomainResult.Failure) {
            Timber.e(result.throwable, "loadOffices: failed")
        }
    }

    private suspend fun loadCurrentOfficeDetails(officeId: Int) {
        Timber.d("#st_seat_edit loadCurrentOfficeDetails: officeId=$officeId")
        val office = uiState.offices.find { it.id == officeId }
        if (office != null) {
            Timber.d("#st_seat_edit loadCurrentOfficeDetails: found office '${office.name}'")
            uiState = uiState.copy(
                currentOffice = office,
                currentShifts = office.shifts ?: emptyList()
            )
        } else {
            Timber.w("loadCurrentOfficeDetails: office $officeId not found in loaded offices")
        }
    }

    private suspend fun loadAllAllocations(officeId: Int) {
        val tenantId = uiState.tenantId ?: ""
        if (tenantId.isEmpty()) return
        Timber.d("#st_seat_edit loadAllAllocations: fetching all allocations for tenant $tenantId, office $officeId")
        val result = allocationsRepository.getSeatAllocationsByTenantId(tenantId)
        if (result is DomainResult.Success) {
            val filtered = result.value.filter { it.officeId == officeId }
            Timber.d("#st_seat_edit loadAllAllocations: ${filtered.size} allocations found for office $officeId")
            uiState = uiState.copy(allAllocations = filtered)
        } else if (result is DomainResult.Failure) {
            Timber.e(result.throwable, "loadAllAllocations: failed")
        }
    }

    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { formState.value }
                .map { state ->
                    val isValid = state.isValid()
                    val isModified = state.isModified(uiState.tenant)
                    state.copy(isEnabled = isValid && isModified)
                }
                .distinctUntilChanged()
                .collect { newState ->
                    formState.value = newState
                }
        }
    }

    fun onOfficeChanged(office: OfficeRM?) {
        formState.value = formState.value.bindOffice(office)
        office?.id?.let { officeId ->
            viewModelScope.launch {
                loadCurrentOfficeDetails(officeId)
                loadAllAllocations(officeId)
            }
        }
    }

    fun resetSeatSelections() {
        if (formState.value.initialOfficeId != null &&
            formState.value.officeId != formState.value.initialOfficeId
        ) {
            formState.value = formState.value.resetSeatSelections()
            Timber.d("#st_seat_edit resetSeatSelections: reloading initial office details")
            formState.value.officeId?.let { officeId ->
                viewModelScope.launch {
                    loadCurrentOfficeDetails(officeId)
                    loadAllAllocations(officeId)
                }
            }
        } else {
            Timber.d("#st_seat_edit resetSeatSelections: simple form reset")
            formState.value = formState.value.resetSeatSelections()
        }
    }

    fun submitChange() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            
            val isBooking = uiState.tenant?.seatAllocation == null
            val actionType = if (isBooking) {
                DataConstants.SeatAllocationRequest.TYPE_BOOKING
            } else {
                DataConstants.SeatAllocationRequest.TYPE_CHANGE
            }
            val result = if (isBooking) {
                val dto = formState.value.toBookDto()
                Timber.d("#st_seat_edit submitChange (Booking): sending dto $dto")
                allocationsRepository.bookRequest(dto)
            } else {
                val dto = formState.value.toChangeDto()
                Timber.d("#st_seat_edit submitChange (Change): sending dto $dto")
                allocationsRepository.changeRequest(dto)
            }
            
            handleRequestResult(result, if (isBooking) "submitBook" else "submitChange", actionType)
        }
    }

    fun submitRemove() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            val dto = formState.value.toRemoveDto()
            Timber.d("#st_seat_edit submitRemove: sending dto $dto")
            val result = allocationsRepository.removeRequest(dto)
            handleRequestResult(result, "submitRemove", DataConstants.SeatAllocationRequest.TYPE_REMOVE)
        }
    }

    private fun handleRequestResult(result: DomainResult<STSeatRequestRM>, tag: String, actionType: String) {
        uiState = uiState.copy(isLoading = false)
        when (result) {
            is DomainResult.Success -> {
                Timber.d("#st_seat_edit $tag: success")
                uiState = uiState.copy(
                    isUpdated = true,
                    submittedRequest = result.value,
                    submittedRequestType = actionType
                )
            }
            is DomainResult.Failure -> {
                Timber.e(result.throwable, "$tag: failed")
                val errorMessage = result.throwable?.message?.takeIf { it.isNotBlank() } ?: "Request failed"
                uiState = uiState.copy(eventSnackbar = triggered(errorMessage))
            }
        }
    }

    fun onConfirmSubmittedAlert() {
        uiState = uiState.copy(submittedRequestType = null)
        navigateBack()
    }

    fun onConsumedSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = getResultArgs(),
            resultKey = STSeatAllocationEditResultArg.RESULT_KEY
        )
    }

    private fun getResultArgs(): STSeatAllocationEditResultArg {
        return STSeatAllocationEditResultArg(
            resultArg = if (uiState.isUpdated) UiConstants.NavigationResultArgs.resultSuccess
            else UiConstants.NavigationResultArgs.resultCanceled,
            data = uiState.submittedRequest
        )
    }
}
