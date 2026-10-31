package com.parikshapro.library.ui.student.pages.dashboard.spaces

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.allocations.STLockerAllocationsRepository
import com.parikshapro.library.domain.student.allocations.STSeatAllocationsRepository
import com.parikshapro.library.domain.student.tenants.STTenantsRepository
import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentApp
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 20-06-2026
 */

data class StudentSpacesUiState(
    val spaces: List<STTenantRM> = emptyList(),
    val isLoading: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class StudentSpacesViewModel @Inject constructor(
    private val tenantsRepository: STTenantsRepository,
    private val seatAllocationsRepository: STSeatAllocationsRepository,
    private val lockerAllocationsRepository: STLockerAllocationsRepository,
    private val preferenceStorage: PreferenceStorage,
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator
) : ViewModel() {

    var uiState by mutableStateOf(StudentSpacesUiState())
        private set

    init {
        loadSpaces()
    }

    fun loadSpaces() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)

            val isMock = preferenceStorage.isMockMode.first() ?: false
            val userId = preferenceStorage.studentUserId.first()
            val emailId = preferenceStorage.studentEmailId.first()

            if (isMock || (userId != null && emailId != null)) {
                val result = tenantsRepository.getTenants(userId ?: 0, emailId ?: "")
                when (result) {
                    is DomainResult.Success -> {
                        uiState = uiState.copy(
                            spaces = result.value,
                            isLoading = false
                        )
                    }

                    is DomainResult.Failure -> {
                        Timber.e(result.throwable, "loadSpaces failed")
                        uiState = uiState.copy(
                            isLoading = false,
                            eventSnackbar = triggered(result.throwable?.message ?: "Failed to load spaces")
                        )
                    }
                }
            } else {
                uiState = uiState.copy(isLoading = false)
            }
        }
    }

    fun onCancelJoin(tenant: STTenantRM) {
        Timber.d("onCancelJoin clicked for tenant=${tenant.tenantId}")
        viewModelScope.launch {
            val isMock = preferenceStorage.isMockMode.first() ?: false
            val joinLibraryId = tenant.joinLibraryId ?: tenant.id ?: if (isMock) 11 else null

            if (joinLibraryId == null) {
                Timber.w("cancelJoin: joinLibraryId is missing for tenant=${tenant.tenantId}")
                uiState = uiState.copy(eventSnackbar = triggered("Cannot cancel: Join request ID is missing"))
                return@launch
            }

            uiState = uiState.copy(isLoading = true)
            val success = cancelJoinDomain(joinLibraryId)
            if (success) {
                uiState = uiState.copy(
                    spaces = uiState.spaces.filterNot { it.tenantId == tenant.tenantId && it.pendingJoinRequest == true },
                    isLoading = false,
                    eventSnackbar = triggered("Join request cancelled")
                )
                loadSpaces()
            } else {
                uiState = uiState.copy(isLoading = false)
            }
        }
    }

    fun cancelJoin(tenant: STTenantRM) = onCancelJoin(tenant)

    fun onCancelSeatPending(tenant: STTenantRM) {
        Timber.d("onCancelSeatPending clicked for tenant=${tenant.tenantId}")
        val requestId = tenant.pendingSeatRequest?.id
        val tenantId = tenant.tenantId ?: tenant.pendingSeatRequest?.tenantId
        if (requestId == null || tenantId.isNullOrEmpty()) {
            Timber.w("cancelSeatPending: requestId or tenantId is missing (requestId=$requestId, tenantId=$tenantId)")
            uiState = uiState.copy(eventSnackbar = triggered("Cannot cancel: Request details missing"))
            return
        }
        viewModelScope.launch {
            val isMock = preferenceStorage.isMockMode.first() ?: false
            val studentId = tenant.studentId
                ?: tenant.pendingSeatRequest?.studentId
                ?: tenant.seatAllocation?.studentId
                ?: tenant.lockerAllocation?.studentId
                ?: preferenceStorage.studentUserDetailId.first()
                ?: preferenceStorage.studentUserId.first()
                ?: if (isMock) 82 else null

            Timber.d("onCancelSeatPending: resolved studentId=$studentId, isMock=$isMock")
            if (studentId == null) {
                Timber.w("cancelSeatPending: studentId is missing for tenant=$tenantId")
                uiState = uiState.copy(eventSnackbar = triggered("Cannot cancel: Student ID missing"))
                return@launch
            }

            uiState = uiState.copy(isLoading = true)
            val success = cancelSeatDomain(requestId, studentId, tenantId)
            if (success) {
                uiState = uiState.copy(
                    spaces = uiState.spaces.map { t ->
                        if (t.tenantId == tenant.tenantId) t.copy(pendingSeatRequest = null) else t
                    },
                    isLoading = false,
                    eventSnackbar = triggered("Seat request cancelled")
                )
                loadSpaces()
            } else {
                uiState = uiState.copy(isLoading = false)
            }
        }
    }

    fun cancelSeatPending(tenant: STTenantRM) = onCancelSeatPending(tenant)

    fun onCancelLockerPending(tenant: STTenantRM) {
        Timber.d("onCancelLockerPending clicked for tenant=${tenant.tenantId}")
        val requestId = tenant.pendingLockerRequest?.id
        val tenantId = tenant.tenantId ?: tenant.pendingLockerRequest?.tenantId
        if (requestId == null || tenantId.isNullOrEmpty()) {
            Timber.w("cancelLockerPending: requestId or tenantId is missing (requestId=$requestId, tenantId=$tenantId)")
            uiState = uiState.copy(eventSnackbar = triggered("Cannot cancel: Request details missing"))
            return
        }
        viewModelScope.launch {
            val isMock = preferenceStorage.isMockMode.first() ?: false
            val studentId = tenant.studentId
                ?: tenant.pendingLockerRequest?.studentId
                ?: tenant.lockerAllocation?.studentId
                ?: tenant.seatAllocation?.studentId
                ?: preferenceStorage.studentUserDetailId.first()
                ?: preferenceStorage.studentUserId.first()
                ?: if (isMock) 82 else null

            Timber.d("onCancelLockerPending: resolved studentId=$studentId, isMock=$isMock")
            if (studentId == null) {
                Timber.w("cancelLockerPending: studentId is missing for tenant=$tenantId")
                uiState = uiState.copy(eventSnackbar = triggered("Cannot cancel: Student ID missing"))
                return@launch
            }

            uiState = uiState.copy(isLoading = true)
            val success = cancelLockerDomain(requestId, studentId, tenantId)
            if (success) {
                uiState = uiState.copy(
                    spaces = uiState.spaces.map { t ->
                        if (t.tenantId == tenant.tenantId) t.copy(pendingLockerRequest = null) else t
                    },
                    isLoading = false,
                    eventSnackbar = triggered("Locker request cancelled")
                )
                loadSpaces()
            } else {
                uiState = uiState.copy(isLoading = false)
            }
        }
    }

    fun cancelLockerPending(tenant: STTenantRM) = onCancelLockerPending(tenant)

    fun onAddSpace() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.JoinLibrary.route)
    }

    fun onChangeSeat(tenantId: String) {
        appNavigator.tryNavigateToInApp(
            NavDirectionsStudentApp.SeatAllocationChange.route.replace(
                "{tenantId}",
                tenantId
            )
        )
    }

    fun onAddSeat(tenantId: String) {
        appNavigator.tryNavigateToInApp(
            NavDirectionsStudentApp.SeatAllocationChange.route.replace(
                "{tenantId}",
                tenantId
            )
        )
    }

    fun onChangeLocker(tenantId: String) {
        appNavigator.tryNavigateToInApp(
            NavDirectionsStudentApp.LockerAllocationEdit.route.replace(
                "{tenantId}",
                tenantId
            )
        )
    }

    fun onAddLocker(tenantId: String) {
        appNavigator.tryNavigateToInApp(
            NavDirectionsStudentApp.LockerAllocationEdit.route.replace(
                "{tenantId}",
                tenantId
            )
        )
    }

    fun onPayNow() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.PendingSeatPayment.route)
    }

    fun onConsumedSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    /* ********************************************************************
     *                              Domain
     */

    private suspend fun cancelJoinDomain(joinLibraryId: Int): Boolean {
        val result = tenantsRepository.cancelJoinLibraryRequest(joinLibraryId)
        return when (result) {
            is DomainResult.Success -> true
            is DomainResult.Failure -> {
                Timber.e(result.throwable, "cancelJoinDomain failed")
                uiState = uiState.copy(
                    eventSnackbar = triggered(result.throwable?.message ?: "Failed to cancel join request")
                )
                false
            }
        }
    }

    private suspend fun cancelSeatDomain(requestId: Int, studentId: Int, tenantId: String): Boolean {
        val result = seatAllocationsRepository.cancelRequest(requestId, studentId, tenantId)
        return when (result) {
            is DomainResult.Success -> true
            is DomainResult.Failure -> {
                Timber.e(result.throwable, "cancelSeatDomain failed")
                uiState = uiState.copy(
                    eventSnackbar = triggered(result.throwable?.message ?: "Failed to cancel seat request")
                )
                false
            }
        }
    }

    private suspend fun cancelLockerDomain(requestId: Int, studentId: Int, tenantId: String): Boolean {
        val result = lockerAllocationsRepository.cancel(requestId, studentId, tenantId)
        return when (result) {
            is DomainResult.Success -> true
            is DomainResult.Failure -> {
                Timber.e(result.throwable, "cancelLockerDomain failed")
                uiState = uiState.copy(
                    eventSnackbar = triggered(result.throwable?.message ?: "Failed to cancel locker request")
                )
                false
            }
        }
    }
}
