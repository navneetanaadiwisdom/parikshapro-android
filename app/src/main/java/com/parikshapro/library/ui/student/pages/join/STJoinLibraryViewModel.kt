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
import javax.inject.Inject

/**
 * Created by AI Agent on 24-08-2026
 */

data class STJoinLibraryUiState(
    val searchQuery: String = "",
    val libraryResult: STTenantRM? = null,
    val isLoading: Boolean = false,
    val isJoinRequestSuccess: Boolean = false,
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
        uiState = uiState.copy(searchQuery = query, libraryResult = null)
    }

    fun searchLibrary() {
        val query = uiState.searchQuery.trim()
        if (query.isEmpty()) return

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, libraryResult = null)
            val result = tenantsRepository.getTenantById(query)
            uiState = when (result) {
                is DomainResult.Success -> {
                    uiState.copy(libraryResult = result.value, isLoading = false)
                }
                is DomainResult.Failure -> {
                    uiState.copy(
                        isLoading = false,
                        eventSnackbar = triggered(result.throwable?.message ?: "Library not found")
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

    fun clearSearch() {
        uiState = uiState.copy(searchQuery = "", libraryResult = null)
    }
}
