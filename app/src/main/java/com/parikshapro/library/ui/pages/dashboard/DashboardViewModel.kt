package com.parikshapro.library.ui.pages.dashboard

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.ui.nav.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEvent
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import timber.log.Timber
import java.util.Calendar
import java.util.Date
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 6-01-2025.
 */
data class DashboardUiState(
    val state: Int = 0,
    val activeTab: Int = 0,
    val isInProgress: Boolean = false,
    val isIntroOpen: Boolean = false,
//    val isInitialHomeLoaded: Boolean = false,
    val currentRoute: String = NavDirectionsDashboard.Root.route,

    val eventSnackbar: StateEventWithContent<String> = consumed(),
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_DASHBOARD) val appNavigator: AppNavigator,


    ) : ViewModel() {
    var uiState by mutableStateOf(DashboardUiState())
        private set

    val navigationChannel = appNavigator.navigationChannel

//    var  = false

    init {
        Timber.tag("gjkf").d("init DashboardViewModel $uiState")
        uiState = uiState.copy(state = 1)
        Timber.d("init DashboardViewModel  : : $uiState")
    }



    fun navigateBack() {
        appNavigator.tryNavigateBack()
    }

    fun clearTabSelection() {
        Timber.d("#activeTab: clearTabSelection")
        uiState = uiState.copy(activeTab = 0)
    }

    fun onTabSelect(index: Int) {
        if (index == uiState.activeTab) {
            return
        }
        val popupto = when (uiState.activeTab) {
//            1 -> NavDirectionsDashboard.YesterdayQuiz.route
//            2 -> NavDirectionsDashboard.Leaderboard.route
//            3 -> NavDirectionsDashboard.MyProfile.route
            else -> null
        }

        Timber.d("#activeTab: onTabSelect ${index}")
        uiState = uiState.copy(activeTab = index)



      /*  when (index) {
            1 -> appNavigator.tryNavigateToInApp(
                NavDirectionsDashboard.YesterdayQuiz.route,
                popUpToRoute = popupto,
                inclusive = true
            )

            2 -> appNavigator.tryNavigateToInApp(
                NavDirectionsDashboard.Leaderboard.route,
                popUpToRoute = popupto,
                inclusive = true
            )

            3 -> appNavigator.tryNavigateToInApp(
                NavDirectionsDashboard.MyProfile.route,
                popUpToRoute = popupto,
                inclusive = true
            )
        }*/

    }

    fun setCurrentRoute(routes: String) {
        uiState = uiState.copy(currentRoute = routes)
    }


    /* ******************************************************************************
     *                             state
     */

    private fun reloadState() {


        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
//            delay(1400)


        }
    }



    /* *******************************************************************************
     *                                      Navigation
     */



    /* ***********************************************************************************
    *                                       Domain
    */

    /* *************************************************************************************
     *                                        Firebase Dynamic Link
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