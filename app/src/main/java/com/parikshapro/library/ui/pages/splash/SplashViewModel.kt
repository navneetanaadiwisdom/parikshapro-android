package com.parikshapro.library.ui.pages.splash

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.AppNavigator
import com.parikshapro.library.ui.nav.NavDirectionsApp
import com.parikshapro.library.ui.pages.dashboard.NavDirectionsDashboard
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 *Created by Niraj on 03-01-2025
 */

data class SplashUiState(
    val state: Int = 0,

//    val search: String = "",


)

@HiltViewModel
class SplashViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context
) : ViewModel() {

    var uiState by mutableStateOf(SplashUiState())
        private set



    /* ************************************************************************
                                 navigation
  */


     fun navigateToHome() {

        appNavigator.tryNavigateToOtherApp(
            route = null,
            startRoute = NavDirectionsDashboard.Root.route,
            appRoute = UiConstants.AppRoute.DASHBOARD,
            popUpToRoute = NavDirectionsApp.Splash.route,
            inclusive = true
        )
    }


    /*private fun navigateToHome() {

        appNavigator.tryNavigateToOtherApp(
            route = null,
            startRoute = NavDirectionsDashboard.TodayQuiz.route,
            appRoute = UiConstants.AppRoute.DASHBOARD,
            popUpToRoute = NavDirectionsApp.Splash.route,
            inclusive = true
        )
    }*/


    /* ******************************************************************
     *                              load
     */


}