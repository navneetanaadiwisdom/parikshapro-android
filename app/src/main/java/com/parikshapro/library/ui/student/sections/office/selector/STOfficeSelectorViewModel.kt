package com.parikshapro.library.ui.student.sections.office.selector

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.offices.STOfficesRepository
import com.parikshapro.library.types.offices.OfficeRM
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

/**
 * Created by Niraj Agent on 27-08-2026
 */

data class STOfficeSelectorUiState(
    val isLoading: Boolean = false,
    val tenantId: String? = null,
    val selectedOffice: OfficeRM? = null,
    val offices: List<OfficeRM> = emptyList(),
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventCompleted: StateEventWithContent<OfficeRM?> = consumed(),
)

@HiltViewModel
class STOfficeSelectorViewModel @Inject constructor(
    private val officesRepository: STOfficesRepository
) : ViewModel() {

    var uiState by mutableStateOf(STOfficeSelectorUiState())
        private set

    fun init(tenantId: String?, selectedOffice: OfficeRM? = null) {
        uiState = uiState.copy(
            tenantId = tenantId,
            selectedOffice = selectedOffice
        )
        loadOffices()
    }

    private fun loadOffices() {
        val tenantId = uiState.tenantId ?: return
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            val result = officesRepository.getOfficesByTenantId(tenantId)
            uiState = when (result) {
                is DomainResult.Success -> {
                    uiState.copy(
                        isLoading = false,
                        offices = result.value.data
                    )
                }
                is DomainResult.Failure -> {
                    uiState.copy(
                        isLoading = false,
                        eventSnackbar = triggered(result.throwable?.message ?: "Failed to load offices")
                    )
                }
            }
        }
    }

    fun onSelected(office: OfficeRM?) {
        uiState = uiState.copy(
            selectedOffice = office,
            eventCompleted = triggered(office)
        )
    }

    fun onConsumedEventCompleted() {
        uiState = uiState.copy(eventCompleted = consumed())
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
