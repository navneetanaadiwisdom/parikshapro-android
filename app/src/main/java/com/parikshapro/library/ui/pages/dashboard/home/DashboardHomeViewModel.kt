package com.parikshapro.library.ui.pages.dashboard.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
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
 *Created by Niraj on 7-01-2025
 */
data class DashboardHomeUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed(),


//    val dayCycle: DayCycle

)

@HiltViewModel
class DashboardHomeViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_DASHBOARD) val appNavigator: AppNavigator
//    private val authVerifyUseCase: AuthVerifyUseCase

) : ViewModel() {

    var uiState by mutableStateOf(DashboardHomeUiState())
        private set

    init {
        Timber.tag("gjkf").d("init DashboardHomeViewModel $uiState")
        uiState = uiState.copy(state = 1)


        Timber.d("init DashboardHomeViewModel  : : $uiState")
    }

    fun loadStates() {
        viewModelScope.launch {
//            loadAllocations()
        }
    }

    /* ************************************************************************
                                 navigation
  */
    fun navigateToAddOffice() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsApp.OfficeEdit.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToAddShift(){
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsApp.ShiftEdit.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }



    /* ************************************************************************
     *                  Domain
     */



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