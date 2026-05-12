package com.parikshapro.library.ui.sections.payments.filters

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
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
 * Created by Niraj on 21-08-2025
 */
data class PaymentFiltersUiState(
//    val office: OfficeRM? = null,
//    val selectedShifts: List<ShiftRM> = emptyList(),
//    val dateFilter: DateFilter? = null,

    val paymentFilters: PaymentFilters = PaymentFilters(),

    val isOfficeSelectorOpen: Boolean = false,
    val isShiftSelectorOpen: Boolean = false,
//    val eventDone: StateEventWithContent<PaymentFilters> = consumed(),
    val eventCompleted: StateEventWithContent<PaymentFilters> = consumed(),
)

@HiltViewModel
class PaymentFiltersViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator
) : ViewModel() {

    var uiState by mutableStateOf(PaymentFiltersUiState())
        private set

    fun setInitialState(initialFilter: PaymentFilters) {
        uiState = uiState.copy(initialFilter.copy())
    }

    /*fun onConsumedEventDone() {
        uiState = uiState.copy(eventDone = consumed())
    }

    fun onDone() {
        uiState = uiState.copy(eventDone = triggered(uiState.paymentFilters.copy()))
    }*/

    fun setOffice(office: OfficeRM?) {

        if (office?.id != uiState.paymentFilters.office?.id) {
            uiState = uiState.copy(
                paymentFilters = uiState.paymentFilters.copy(
                    office = office,
                    selectedShifts = emptyList()
                )
            )
        }
    }

    fun clearOffice() {
        uiState =
            uiState.copy(uiState.paymentFilters.copy(office = null, selectedShifts = emptyList()))
    }

    fun openOfficeSelector() {
        uiState = uiState.copy(isOfficeSelectorOpen = true)
    }

    fun closeOfficeSelector() {
        uiState = uiState.copy(isOfficeSelectorOpen = false)
    }


    fun openShiftSelector() {

        Timber.d("openShiftSelector: ${uiState.paymentFilters.selectedShifts.size}")
        uiState = uiState.copy(isShiftSelectorOpen = true)
    }

    fun closeShiftSelector() {
        uiState = uiState.copy(isShiftSelectorOpen = false)
    }

    fun setSelectedShifts(shifts: List<ShiftRM>) {
        uiState = uiState.copy(
            paymentFilters = uiState.paymentFilters.copy(selectedShifts = shifts),
            isShiftSelectorOpen = false
        )
    }

    fun removeShift(shift: ShiftRM) {
        uiState =
            uiState.copy(
                paymentFilters = uiState.paymentFilters
                    .copy(selectedShifts = uiState.paymentFilters.selectedShifts - shift)
            )
    }

    fun clearShifts() {
        uiState = uiState.copy(paymentFilters = uiState.paymentFilters.copy(selectedShifts = emptyList()))
    }


    fun setDateRange(dateRange: FilterDateRange) {
        uiState = uiState.copy(paymentFilters = uiState.paymentFilters.copy(dateRange = dateRange))
    }


    fun triggerEventComplete() {
        uiState = uiState.copy(eventCompleted = triggered(uiState.paymentFilters))
    }

    fun onConsumedEventCompleted() {
        uiState = uiState.copy(eventCompleted = consumed())
    }


}