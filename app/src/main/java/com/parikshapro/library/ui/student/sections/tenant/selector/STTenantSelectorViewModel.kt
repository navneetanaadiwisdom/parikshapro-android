package com.parikshapro.library.ui.student.sections.tenant.selector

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
 * Created by Niraj Agent on 14-09-2026
 */
data class STTenantSelectorUiState(
    val isLoading: Boolean = false,
    val tenants: List<STTenantRM> = emptyList(),
    val selectedTenant: STTenantRM? = null,
    val eventCompleted: StateEventWithContent<STTenantRM?> = consumed()
)

@HiltViewModel
class STTenantSelectorViewModel @Inject constructor(
    private val tenantsRepository: STTenantsRepository,
    private val preferenceStorage: PreferenceStorage
) : ViewModel() {

    var uiState by mutableStateOf(STTenantSelectorUiState())
        private set

    fun init(selectedTenant: STTenantRM? = null) {
        uiState = uiState.copy(selectedTenant = selectedTenant)
        loadTenants()
    }

    private fun loadTenants() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            val userId = preferenceStorage.studentUserId.first() ?: 0
            val emailId = preferenceStorage.studentEmailId.first() ?: ""
            
            val result = tenantsRepository.getTenants(userId, emailId)
            if (result is DomainResult.Success) {
                uiState = uiState.copy(tenants = result.value)
            }
            uiState = uiState.copy(isLoading = false)
        }
    }

    fun onSelected(tenant: STTenantRM?) {
        uiState = uiState.copy(selectedTenant = tenant)
        uiState = uiState.copy(eventCompleted = triggered(tenant))
    }

    fun onConsumedEventCompleted() {
        uiState = uiState.copy(eventCompleted = consumed())
    }
}
