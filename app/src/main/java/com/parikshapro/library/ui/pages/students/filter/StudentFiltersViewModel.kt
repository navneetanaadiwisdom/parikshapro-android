package com.parikshapro.library.ui.pages.students.filter

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import javax.inject.Inject
import javax.inject.Named


/**
 * Created by Niraj on 16-08-2025
 */
data class StudentFiltersUiState(
    val office: OfficeRM? = null,
    val selectedShifts: List<ShiftRM> = emptyList(),
//    val dateFilter: DateFilter? = null,

    val isShiftSelectorOpen: Boolean = false,
    val eventDone: StateEventWithContent<Boolean> = consumed()
)

@HiltViewModel
class StudentFiltersViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator
) : ViewModel() {

    var uiState by mutableStateOf(StudentFiltersUiState())
        private set

    fun setOffice(office: OfficeRM) {
        uiState = uiState.copy(office = office)
    }

    fun clearOffice() {
        uiState = uiState.copy(office = null, selectedShifts = emptyList())
    }

    fun openShiftSelector() {
        uiState = uiState.copy(isShiftSelectorOpen = true)
    }

    fun closeShiftSelector() {
        uiState = uiState.copy(isShiftSelectorOpen = false)
    }

    fun setSelectedShifts(shifts: List<ShiftRM>) {
        uiState = uiState.copy(selectedShifts = shifts, isShiftSelectorOpen = false)
    }

    fun removeShift(shift: ShiftRM) {
        uiState = uiState.copy(selectedShifts = uiState.selectedShifts - shift)
    }

    fun clearShifts() {
        uiState = uiState.copy(selectedShifts = emptyList())
    }

    /*fun setDateFilter(dateFilter: DateFilter?) {
        uiState = uiState.copy(dateFilter = dateFilter)
    }*/


}