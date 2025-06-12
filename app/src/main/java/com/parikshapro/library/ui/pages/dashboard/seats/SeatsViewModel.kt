package com.parikshapro.library.ui.pages.dashboard.seats

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.ui.nav.base.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 *Created by Niraj on 8-01-2025
 */
data class SeatsUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed(),


//    val dayCycle: DayCycle

)

@HiltViewModel
class SeatsViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_DASHBOARD) val appNavigator: AppNavigator
//    private val authVerifyUseCase: AuthVerifyUseCase

) : ViewModel() {

    var uiState by mutableStateOf(SeatsUiState())
        private set

    init {
        Timber.tag("gjkf").d("init SeatsViewModel $uiState")
        uiState = uiState.copy(state = 1)


        Timber.d("init SeatsViewModel  : : $uiState")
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