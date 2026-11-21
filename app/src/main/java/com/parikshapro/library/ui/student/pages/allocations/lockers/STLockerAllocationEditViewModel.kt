package com.parikshapro.library.ui.student.pages.allocations.lockers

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
import com.parikshapro.library.domain.student.allocations.STLockerAllocationsRepository
import com.parikshapro.library.domain.student.offices.STOfficesRepository
import com.parikshapro.library.domain.student.tenants.STTenantsRepository
import com.parikshapro.library.types.branch.student.STLockerRequestRM
import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.ui.student.pages.allocations.lockers.forms.STLockerAllocationFormState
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
 * Created by Niraj Agent on 01-09-2026
 */

data class STLockerAllocationEditUiState(
    val isLoading: Boolean = false,
    val tenantId: String? = null,
    val tenant: STTenantRM? = null,
    val offices: List<OfficeRM> = emptyList(),
    val currentOffice: OfficeRM? = null,
    val allAllocations: List<LockerAllocationRM> = emptyList(),
    val isUpdated: Boolean = false,
    val submittedRequest: STLockerRequestRM? = null,
    val submittedRequestType: String? = null,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class STLockerAllocationEditViewModel @Inject constructor(
    private val tenantsRepository: STTenantsRepository,
    private val officesRepository: STOfficesRepository,
    private val allocationsRepository: STLockerAllocationsRepository,
    private val preferenceStorage: PreferenceStorage,
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    var uiState by mutableStateOf(
        STLockerAllocationEditUiState(
            tenantId = savedStateHandle.getNonBlankOrNullString("tenantId")
        )
    )
        private set

    var formState = mutableStateOf(STLockerAllocationFormState())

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

            Timber.d("loadInitialData: userId=$userId, emailId=$emailId, tenantId=$tenantId")

            if (tenantId.isEmpty()) {
                Timber.w("loadInitialData: tenantId is empty")
                uiState = uiState.copy(isLoading = false, eventSnackbar = triggered("Tenant ID missing"))
                return@launch
            }

            val tenantResult = tenantsRepository.getTenantDetails(userId, emailId, tenantId)
            if (tenantResult is DomainResult.Success) {
                val tenant = tenantResult.value
                Timber.d("loadInitialData: tenant details loaded successfully")
                uiState = uiState.copy(tenant = tenant)
                formState.value = formState.value.bind(tenant, userId)
                
                // Load all offices for selection
                loadOffices(tenantId)
                
                // Load current/requested office details if student has allocation or pending request
                val targetOfficeId = formState.value.officeId 
                    ?: tenant.pendingLockerRequest?.office?.id 
                    ?: tenant.lockerAllocation?.office?.id

                targetOfficeId?.let { officeId ->
                    Timber.d("loadInitialData: student has active/pending locker allocation in office $officeId")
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
        Timber.d("loadOffices for tenant: $tenantId")
        val result = officesRepository.getOfficesByTenantId(tenantId)
        if (result is DomainResult.Success) {
            Timber.d("loadOffices: ${result.value.data.size} offices found")
            uiState = uiState.copy(offices = result.value.data)
        } else if (result is DomainResult.Failure) {
            Timber.e(result.throwable, "loadOffices: failed")
        }
    }

    private fun loadCurrentOfficeDetails(officeId: Int) {
        Timber.d("loadCurrentOfficeDetails: officeId=$officeId")
        val office = uiState.offices.find { it.id == officeId }
        if (office != null) {
            Timber.d("loadCurrentOfficeDetails: found office '${office.name}'")
            uiState = uiState.copy(
                currentOffice = office
            )
        } else {
            Timber.w("loadCurrentOfficeDetails: office $officeId not found in loaded offices")
        }
    }

    private suspend fun loadAllAllocations(officeId: Int) {
        val tenantId = uiState.tenantId ?: ""
        if (tenantId.isEmpty()) return
        Timber.d("loadAllAllocations: fetching all locker allocations for tenant $tenantId, office $officeId")
        val result = allocationsRepository.getLockerAllocationsByTenantId(tenantId)
        if (result is DomainResult.Success) {
            val filtered = result.value.filter { it.officeId == officeId }
            Timber.d("loadAllAllocations: ${filtered.size} locker allocations found for office $officeId")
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

    fun resetLockerSelections() {
        if (formState.value.initialOfficeId != null &&
            formState.value.officeId != formState.value.initialOfficeId
        ) {
            formState.value = formState.value.resetLockerSelections()
            Timber.d("resetLockerSelections: reloading initial office details")
            formState.value.officeId?.let { officeId ->
                viewModelScope.launch {
                    loadCurrentOfficeDetails(officeId)
                    loadAllAllocations(officeId)
                }
            }
        } else {
            Timber.d("resetLockerSelections: simple form reset")
            formState.value = formState.value.resetLockerSelections()
        }
    }

    fun submitChange() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            
            val isBooking = uiState.tenant?.lockerAllocation == null
            val actionType = if (isBooking) {
                DataConstants.LockerAllocationRequest.TYPE_BOOKING
            } else {
                DataConstants.LockerAllocationRequest.TYPE_CHANGE
            }
            val result = if (isBooking) {
                val dto = formState.value.toBookDto()
                Timber.d("submitChange (Booking): sending dto $dto")
                allocationsRepository.book(dto)
            } else {
                val dto = formState.value.toChangeDto()
                Timber.d("submitChange (Change): sending dto $dto")
                allocationsRepository.change(dto)
            }
            
            handleRequestResult(result, if (isBooking) "submitBook" else "submitChange", actionType)
        }
    }

    fun submitRemove() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            val dto = formState.value.toRemoveDto()
            Timber.d("submitRemove: sending dto $dto")
            val result = allocationsRepository.remove(dto)
            handleRequestResult(result, "submitRemove", DataConstants.LockerAllocationRequest.TYPE_REMOVE)
        }
    }

    private fun handleRequestResult(result: DomainResult<STLockerRequestRM>, tag: String, actionType: String) {
        uiState = uiState.copy(isLoading = false)
        when (result) {
            is DomainResult.Success -> {
                Timber.d("$tag: success")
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
            resultKey = STLockerAllocationEditResultArg.RESULT_KEY
        )
    }

    private fun getResultArgs(): STLockerAllocationEditResultArg {
        return STLockerAllocationEditResultArg(
            resultArg = if (uiState.isUpdated) UiConstants.NavigationResultArgs.resultSuccess
            else UiConstants.NavigationResultArgs.resultCanceled,
            data = uiState.submittedRequest
        )
    }
}
