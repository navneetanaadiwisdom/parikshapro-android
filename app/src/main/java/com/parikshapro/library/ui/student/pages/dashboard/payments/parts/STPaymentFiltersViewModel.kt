package com.parikshapro.library.ui.student.pages.dashboard.payments.parts

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.types.filters.FilterDateRange
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import javax.inject.Inject

/**
 * Created by Niraj Agent on 14-09-2026
 */
data class STPaymentFiltersUiState(
    val paymentFilters: STPaymentFilters = STPaymentFilters(),
    val isLibrarySelectorOpen: Boolean = false,
    val eventCompleted: StateEventWithContent<STPaymentFilters> = consumed()
)

@HiltViewModel
class STPaymentFiltersViewModel @Inject constructor() : ViewModel() {

    var uiState by mutableStateOf(STPaymentFiltersUiState())
        private set

    fun setInitialState(filters: STPaymentFilters) {
        uiState = uiState.copy(paymentFilters = filters)
    }

    fun openLibrarySelector() {
        uiState = uiState.copy(isLibrarySelectorOpen = true)
    }

    fun closeLibrarySelector() {
        uiState = uiState.copy(isLibrarySelectorOpen = false)
    }

    fun setLibrary(library: STTenantRM?) {
        uiState = uiState.copy(
            paymentFilters = uiState.paymentFilters.copy(library = library)
        )
    }

    fun clearLibrary() {
        uiState = uiState.copy(
            paymentFilters = uiState.paymentFilters.copy(library = null)
        )
    }

    fun setDateRange(dateRange: FilterDateRange) {
        uiState = uiState.copy(
            paymentFilters = uiState.paymentFilters.copy(dateRange = dateRange)
        )
    }

    fun triggerEventComplete() {
        uiState = uiState.copy(eventCompleted = triggered(uiState.paymentFilters))
    }

    fun onConsumedEventCompleted() {
        uiState = uiState.copy(eventCompleted = consumed())
    }
}
