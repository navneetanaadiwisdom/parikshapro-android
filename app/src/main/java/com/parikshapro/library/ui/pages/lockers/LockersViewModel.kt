package com.parikshapro.library.ui.pages.lockers

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.lockers.LockerAllocationsRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.offices.OfficeRM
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
 * Created by Niraj on 28-08-2025
 */
data class LockersUiState(
    val state: Int = 0,
    val isUpdated: Boolean = false,
    val office: OfficeRM? = null,
    val allocations: List<LockerAllocationRM> = emptyList(),
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed(),


//    val dayCycle: DayCycle

)

@HiltViewModel
class LockersViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    val sharedOwnerRepository: SharedOwnerRepository,
    val allocationsRepository: LockerAllocationsRepository,
//    private val authVerifyUseCase: AuthVerifyUseCase

) : ViewModel() {

    var uiState by mutableStateOf(LockersUiState())
        private set

    /* init {
         Timber.tag("gjkf").d("init LockersViewModel $uiState")
 //        uiState = uiState.copy(state = 1)


         Timber.d("init LockersViewModel  : : $uiState")
     }*/

    init {

        Timber.d("init: ..........")
        viewModelScope.launch {
            sharedOwnerRepository.selectedOfficeFlow.collect { result ->
                uiState = uiState.copy(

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

    fun loadStates(isUpdated: Boolean) {
        uiState = uiState.copy(
//            editResultArgs = resultArgs,
            isUpdated = isUpdated
        )
        if (isUpdated) {
            loadStates()
        }
    }

    fun loadStates() {
        viewModelScope.launch {
            loadAllocations()
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Any>(
            result = getResultArgs(),
            resultKey = LockersResultArg.RESULT_KEY
        )

    }

    fun getResultArgs(): LockersResultArg? {
        return if (uiState.isUpdated) {

            Timber.d("getResultArgs: ${uiState.isUpdated}")
            LockersResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess
            )
        } else {
            null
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


    fun navigateToAllocationEdit(
        allocationId: Int? = null, lockerNumber: Int? = null,
    ) {
        Timber.d("navigateToAllocationEdit : ${allocationId} ${lockerNumber}")
        /*savedStateHandle.consumeResultOnce<OfficeEditResultArg> (
            UiConstants.NavigationResultArgs.RESULT_KEY
        ){
            // Handle result of type D1 from B1
            Timber.d("OfficeEditResultArg 2: ${it}")
        }*/
        if (allocationId != null) {
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsOwnerApp.LockerAllocationEdit.route}$allocationId",

                popUpToRoute = null,
                inclusive = false
            )
        } else {
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsOwnerApp.LockerAllocationEdit.route}${""}?lockerNumber=${lockerNumber}&officeId=${uiState.office?.id}",
                popUpToRoute = null,
                inclusive = false
            )
        }

    }


    fun onSelectedLocker(selectedLocker: Int?) {


        Timber.d("onSelectedLocker: ${selectedLocker}")
        val lockerNumber = selectedLocker;
        if (lockerNumber == null) {
            return;
        }
        var foundAllocation: LockerAllocationRM? = null
        foundAllocation = uiState.allocations.firstOrNull {
            it.lockerNumber == lockerNumber
        }

        /* if (foundAllocation != null) {
             break
         } else if(lockerNumber==shiftToLocker.second) {
             shiftIds.add(shiftToLocker.first)
         }*/




        if (foundAllocation != null) {
            navigateToAllocationEdit(allocationId = foundAllocation.lockerAllocationId)
        } else {
            navigateToAllocationEdit(lockerNumber = lockerNumber)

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
            Timber.d("loadLockerAllocation: ${result.value}")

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