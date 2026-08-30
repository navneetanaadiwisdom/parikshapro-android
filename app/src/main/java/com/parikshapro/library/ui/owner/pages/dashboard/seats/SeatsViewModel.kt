package com.parikshapro.library.ui.owner.pages.dashboard.seats

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.seats.SeatAllocationsRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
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
    @Named(AppModule.NAVIGATOR_OWNER_DASHBOARD) val appNavigator: AppNavigator,
    val sharedOwnerRepository: SharedOwnerRepository,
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
            sharedOwnerRepository.selectedOfficeFlow.collect { result ->
                Timber.d("sharedOwnerRepository.selectedOfficeFlow collect: $result")
                uiState = uiState.copy(
                    shifts = result?.shifts ?: emptyList(),
                    activeShifts = result?.shifts ?: emptyList(),
                    office = result,

//                    selectedOffice = result
                )

                if (result != null) {
                    loadStates()
                } else {
                    uiState = uiState.copy(
                        allocations = emptyList()
                    )

                }


                Timber.d("Office: .......... $result")


            }
        }


    }

    fun loadStates() {
        viewModelScope.launch {
            loadAllocations()
        }
    }
    fun navigateToAddOffice() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.OfficeEdit.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToAddShift(){
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.ShiftEdit.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToAllocationEdit(allocationId: Int? = null, seatNumber:Int? = null, shiftIds: String?=null ){
        /*savedStateHandle.consumeResultOnce<OfficeEditResultArg> (
            UiConstants.NavigationResultArgs.RESULT_KEY
        ){
            // Handle result of type D1 from B1
            Timber.d("OfficeEditResultArg 2: ${it}")
        }*/
        if(allocationId!=null) {
            appNavigator.tryNavigateToOtherApp(
                "${NavDirectionsOwnerApp.SeatAllocationEdit.route}$allocationId",
                startRoute = null,
                appRoute = UiConstants.AppRoute.ROOT,
                popUpToRoute = null,
                inclusive = false
            )
        }else {
            appNavigator.tryNavigateToOtherApp(
                "${NavDirectionsOwnerApp.SeatAllocationEdit.route}${""}?shiftIds=${shiftIds}&seatNumber=${seatNumber}&officeId=${uiState.office?.id}",
               startRoute = null,
                appRoute = UiConstants.AppRoute.ROOT,
                popUpToRoute = null,
                inclusive = false
            )
        }

    }

    fun onActiveShiftsChanged(activeShifts: List<ShiftRM>) {
        uiState = uiState.copy(
            activeShifts = activeShifts
        )
    }

    fun onSelectedShiftWithSeat(selectedShiftToSeats: List<Pair<Int, Int>>) {

        val seatNumber = selectedShiftToSeats.firstOrNull()?.second;
        if (seatNumber == null) {
            return;
        }
        var shiftIds = mutableSetOf<Int>()
        var foundAllocation: SeatAllocationRM? = null
        for (shiftToSeat in selectedShiftToSeats) {
            foundAllocation = uiState.allocations.firstOrNull {
                it.seatNumber == shiftToSeat.second && it.containShift(shiftToSeat.first)
            }

            if (foundAllocation != null) {
                break
            } else if(seatNumber==shiftToSeat.second) {
                shiftIds.add(shiftToSeat.first)
            }
        }


        shiftIds.joinToString(",")

        if(foundAllocation!=null){
            navigateToAllocationEdit(allocationId = foundAllocation.seatAllocationId)
        }else if(shiftIds.isNotEmpty()){
            navigateToAllocationEdit(shiftIds= shiftIds.joinToString(","), seatNumber = seatNumber)

        }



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

    /*private fun loadOfficeDetails() {

    }*/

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