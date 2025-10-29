package com.parikshapro.library.ui.sections.students.filters

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.android.gms.common.api.Status
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.types.filters.FilterDateRange
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named


/**
 * Created by Niraj on 16-08-2025
 */
data class StudentFiltersUiState(
//    val office: OfficeRM? = null,
//    val selectedShifts: List<ShiftRM> = emptyList(),
//    val dateFilter: DateFilter? = null,

    val studentFilters: StudentFilters = StudentFilters(),

    val isOfficeSelectorOpen: Boolean = false,
    val isShiftSelectorOpen: Boolean = false,
//    val eventDone: StateEventWithContent<StudentFilters> = consumed(),
    val eventCompleted: StateEventWithContent<StudentFilters> = consumed(),
)

@HiltViewModel
class StudentFiltersViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator
) : ViewModel() {

    var uiState by mutableStateOf(StudentFiltersUiState())
        private set

    fun setInitialState(initialFilter: StudentFilters) {
        uiState = uiState.copy(initialFilter.copy())
    }

    /*fun onConsumedEventDone() {
        uiState = uiState.copy(eventDone = consumed())
    }

    fun onDone() {
        uiState = uiState.copy(eventDone = triggered(uiState.studentFilters.copy()))
    }*/

    fun setOffice(office: OfficeRM?) {

        if (office?.id != uiState.studentFilters.office?.id) {
            uiState = uiState.copy(
                uiState.studentFilters.copy(
                    office = office,
                    selectedShifts = emptyList()
                )
            )
        }
    }

    fun clearOffice() {
        uiState =
            uiState.copy(uiState.studentFilters.copy(office = null, selectedShifts = emptyList()))
    }

    fun openOfficeSelector() {
        uiState = uiState.copy(isOfficeSelectorOpen = true)
    }

    fun closeOfficeSelector() {
        uiState = uiState.copy(isOfficeSelectorOpen = false)
    }


    fun openShiftSelector() {

        Timber.d("openShiftSelector: ${uiState.studentFilters.selectedShifts.size}")
        uiState = uiState.copy(isShiftSelectorOpen = true)
    }

    fun closeShiftSelector() {
        uiState = uiState.copy(isShiftSelectorOpen = false)
    }

    fun setSelectedShifts(shifts: List<ShiftRM>) {
        uiState = uiState.copy(
            uiState.studentFilters.copy(selectedShifts = shifts),
            isShiftSelectorOpen = false
        )
    }

    fun removeShift(shift: ShiftRM) {
        uiState =
            uiState.copy(
                uiState.studentFilters
                    .copy(selectedShifts = uiState.studentFilters.selectedShifts - shift)
            )
    }

    fun clearShifts() {
        uiState = uiState.copy(uiState.studentFilters.copy(selectedShifts = emptyList()))
    }


    fun onSetSeatNumber(seatNumber: Int?) {
        Timber.d("onSetSeatNumber: ${seatNumber}")
        uiState = uiState.copy(uiState.studentFilters.copy( seatNumber = seatNumber))
    }
    fun onClearSeatNumber() {

        uiState = uiState.copy(uiState.studentFilters.copy(seatNumber = null))
    }

    fun onSetLockerNumber(lockerNumber: Int?) {
        uiState = uiState.copy(uiState.studentFilters.copy( lockerNumber = lockerNumber))
    }

    fun onClearLockerNumber() {
        uiState = uiState.copy(uiState.studentFilters.copy(lockerNumber =  null))
    }


    fun setDateRange(dateRange: FilterDateRange) {
        uiState = uiState.copy(uiState.studentFilters.copy(dateRange = dateRange))
    }



    fun onStatusChanged(status:  String) {
        uiState = uiState.copy(uiState.studentFilters.copy(status = status))
    }


    fun triggerEventComplete() {
        uiState = uiState.copy(eventCompleted = triggered(uiState.studentFilters))
    }

    fun onConsumedEventCompleted() {
        uiState = uiState.copy(eventCompleted = consumed())
    }




    /*fun setDateFilter(dateFilter: DateFilter?) {
        uiState = uiState.copy(dateFilter = dateFilter)
    }*/


}