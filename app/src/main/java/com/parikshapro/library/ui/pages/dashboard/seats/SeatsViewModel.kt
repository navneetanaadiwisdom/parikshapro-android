package com.parikshapro.library.ui.pages.dashboard.seats

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.seats.SeatAllocationsRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 *Created by Niraj on 8-01-2025
 */
data class SeatsUiState(
    val state: Int = 0,
    val office: OfficeRM? = null,
    val shifts: List<ShiftRM> = emptyList(),
    val activeShifts: List<ShiftRM> = emptyList(),

    val allocations: List<SeatAllocationRM> = emptyList(),
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed(),


//    val dayCycle: DayCycle

)

@HiltViewModel
class SeatsViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_DASHBOARD) val appNavigator: AppNavigator,
    val sharedRepository: SharedRepository,
    val allocationsRepository: SeatAllocationsRepository,
//    private val authVerifyUseCase: AuthVerifyUseCase

) : ViewModel() {

    var uiState by mutableStateOf(SeatsUiState())
        private set

   /* init {
        Timber.tag("gjkf").d("init SeatsViewModel $uiState")
//        uiState = uiState.copy(state = 1)


        Timber.d("init SeatsViewModel  : : $uiState")
    }*/

    init {

        Timber.d("init: ..........")
        viewModelScope.launch {
            sharedRepository.selectedOfficeFlow.collect { result ->
                uiState = uiState.copy(
                    shifts = result?.shifts ?: emptyList(),
                    activeShifts = result?.shifts ?: emptyList(),
                    office = result,

//                    selectedOffice = result
                )

                if (result != null) {
                    loadOfficeDetails()
                }else {
                    uiState = uiState.copy(
                        allocations = emptyList()
                    )

                }


                Timber.d("Office: .......... $result")


            }
        }


    }

    fun onActiveShiftsChanged(activeShifts:  List<ShiftRM>) {
       uiState =  uiState.copy(
           activeShifts = activeShifts
       )
    }


    /* ************************************************************************
                                 navigation
  */




    /* ************************************************************************
     *                  Domain
     */

    /* *
     *    TODO
     *     check for rankers
     */

    private fun loadOfficeDetails() {
        viewModelScope.launch {
            loadAllocations()
        }
    }

    private suspend fun loadAllocations() {
        var officeId = uiState.office?.id;
        if (officeId == null) return;
        var result = allocationsRepository.getAllocations(officeId)

        if (result is DomainResult.Success) {
            Timber.d("loadSeatAllocation: ${result.value}")

            uiState = uiState.copy(
                allocations = result.value
            )

        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }

    /* *******************************************************************
     *                               Firebase
     */




    /* ******************************************************************************
        *                            Event
        */

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }


    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }




}