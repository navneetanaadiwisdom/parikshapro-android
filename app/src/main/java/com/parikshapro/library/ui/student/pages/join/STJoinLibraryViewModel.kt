package com.parikshapro.library.ui.student.pages.join

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.tenants.STTenantsRepository
import com.parikshapro.library.types.branch.student.STTenantRM
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

/**
 * Created by Niraj Agent on 24-08-2026
 */

data class STJoinLibraryUiState(
    val searchQuery: String = "",
    val libraryResult: STTenantRM? = null,
    val isLoading: Boolean = false,
    val isJoinRequestSuccess: Boolean = false,
    val isAlreadyJoined: Boolean = false,
    val isAlreadyRequested: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class STJoinLibraryViewModel @Inject constructor(
    private val tenantsRepository: STTenantsRepository,
    private val preferenceStorage: PreferenceStorage
) : ViewModel() {

    var uiState by mutableStateOf(STJoinLibraryUiState())
        private set

    fun onSearchQueryChange(query: String) {
        uiState = uiState.copy(
            searchQuery = query,
            libraryResult = null,
            isAlreadyJoined = false,
            isAlreadyRequested = false
        )
    }

    fun searchLibrary() {
        val query = uiState.searchQuery.trim()
        if (query.isEmpty()) return

        Timber.d("searchLibrary query: $query")

        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                libraryResult = null,
                isAlreadyJoined = false,
                isAlreadyRequested = false
            )

            val tenantResult = tenantsRepository.getTenantById(query)
            Timber.d("tenantResult: $tenantResult")

            if (tenantResult is DomainResult.Failure) {
                Timber.e(tenantResult.throwable, "tenantResult Failure")
                uiState = uiState.copy(
                    isLoading = false,
                    eventSnackbar = triggered(tenantResult.throwable?.message ?: "Library not found")
                )
                return@launch
            }

            val tenant = (tenantResult as DomainResult.Success).value
            val tenantId = tenant.tenantId ?: query
            val userId = preferenceStorage.studentUserId.first() ?: run {
                uiState = uiState.copy(isLoading = false, eventSnackbar = triggered("Session student ID missing"))
                return@launch
            }
            val emailId = preferenceStorage.studentEmailId.first() ?: ""

            Timber.d("Fetching details for userId: $userId, emailId: $emailId, tenantId: $tenantId")

            val detailsResult = tenantsRepository.getTenantDetails(userId, emailId, tenantId)
            Timber.d("detailsResult: $detailsResult")

            uiState = when (detailsResult) {
                is DomainResult.Success -> {
                    val detailedTenant = detailsResult.value
                    val isJoined = detailedTenant.seatAllocation != null || detailedTenant.lockerAllocation != null
                    val isRequested = detailedTenant.pendingJoinRequest == true

                    Timber.d("Success: detailedTenant: $detailedTenant, isRequested: $isRequested")

                    uiState.copy(
                        libraryResult = detailedTenant,
                        isLoading = false,
                        isAlreadyJoined = isJoined,
                        isAlreadyRequested = isRequested
                    )
                }

                is DomainResult.Failure -> {
                    Timber.w(detailsResult.throwable, "detailsResult Failure, falling back to basic info")
                    // Fallback to basic tenant info if details fail, or show error
                    uiState.copy(
                        libraryResult = tenant,
                        isLoading = false,
                        // If details fail, we assume not joined/requested yet or just show the result card
                    )
                }
            }
        }
    }

    fun joinLibrary() {
        val tenant = uiState.libraryResult ?: return
        val tenantId = tenant.tenantId ?: return

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            val userId = preferenceStorage.studentUserId.first() ?: return@launch

            val result = tenantsRepository.joinLibraryRequest(userId, tenantId)
            uiState = when (result) {
                is DomainResult.Success -> {
                    uiState.copy(isJoinRequestSuccess = true, isLoading = false)
                }
                is DomainResult.Failure -> {
                    uiState.copy(
                        isLoading = false,
                        eventSnackbar = triggered(result.throwable?.message ?: "Failed to send join request")
                    )
                }
            }
        }
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun onDismissAlerts() {
        uiState = uiState.copy(
            isJoinRequestSuccess = false,
            isAlreadyJoined = false,
            isAlreadyRequested = false
        )
    }

    fun clearSearch() {
        uiState = uiState.copy(
            searchQuery = "",
            libraryResult = null,
            isAlreadyJoined = false,
            isAlreadyRequested = false
        )
    }
}
