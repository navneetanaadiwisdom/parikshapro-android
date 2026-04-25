package com.parikshapro.library.ui.pages.expenses.list.filters

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.types.filters.FilterDateRange
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 25/04/2026
 */
data class ExpenseFiltersUiState(
    val expenseFilters: ExpenseFilters = ExpenseFilters(),
    val isOfficeSelectorOpen: Boolean = false,
    val eventCompleted: StateEventWithContent<ExpenseFilters> = consumed()
)

@HiltViewModel
class ExpenseFiltersViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator
) : ViewModel() {

    var uiState by mutableStateOf(ExpenseFiltersUiState())
        private set

    fun setInitialState(initialFilters: ExpenseFilters) {
        uiState = uiState.copy(expenseFilters = initialFilters.copy())
    }

    fun setOffice(office: OfficeRM?) {
        uiState = uiState.copy(
            expenseFilters = uiState.expenseFilters.copy(office = office)
        )
    }

    fun clearOffice() {
        uiState = uiState.copy(
            expenseFilters = uiState.expenseFilters.copy(office = null)
        )
    }

    fun openOfficeSelector() {
        uiState = uiState.copy(isOfficeSelectorOpen = true)
    }

    fun closeOfficeSelector() {
        uiState = uiState.copy(isOfficeSelectorOpen = false)
    }

    fun setDateRange(dateRange: FilterDateRange) {
        uiState = uiState.copy(
            expenseFilters = uiState.expenseFilters.copy(dateRange = dateRange)
        )
    }

    fun triggerEventComplete() {
        uiState = uiState.copy(eventCompleted = triggered(uiState.expenseFilters))
    }

    fun onConsumedEventCompleted() {
        uiState = uiState.copy(eventCompleted = consumed())
    }
}
