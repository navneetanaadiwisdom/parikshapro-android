package com.parikshapro.library.ui.student.pages.dashboard.spaces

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
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created by Niraj on 20-06-2026
 */

data class StudentSpacesUiState(
    val spaces: List<STTenantRM> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class StudentSpacesViewModel @Inject constructor(
    private val tenantsRepository: STTenantsRepository,
    private val preferenceStorage: PreferenceStorage
) : ViewModel() {

    var uiState by mutableStateOf(StudentSpacesUiState())
        private set

    init {
        loadSpaces()
    }

    fun loadSpaces() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)

            val userId = preferenceStorage.studentUserId.first()
            val emailId = preferenceStorage.studentEmailId.first()

            if (userId != null && emailId != null) {
                val result = tenantsRepository.getTenants(userId, emailId)
                when (result) {
                    is DomainResult.Success -> {
                        uiState = uiState.copy(
                            spaces = result.value,
                            isLoading = false
                        )
                    }

                    is DomainResult.Failure -> {
                        // TODO: Handle error, maybe show snackbar via state event
                        uiState = uiState.copy(isLoading = false)
                    }
                }
            } else {
                uiState = uiState.copy(isLoading = false)
            }
        }
    }
}
