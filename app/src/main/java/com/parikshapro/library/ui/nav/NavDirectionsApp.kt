package com.parikshapro.library.ui.nav

import android.app.Activity
import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.ui.labs.labsGraph
import com.parikshapro.library.BuildConfig
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.dashboard.DashboardPage
import com.parikshapro.library.ui.pages.dashboard.NavDirectionsDashboard
import com.parikshapro.library.ui.pages.splash.SplashPage
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

/**
 * Created by Niraj on 03-01-2025.
 */

sealed class NavDirectionsApp(val route: String) {
    object Root : NavDirectionsApp("root")
    object Dashboard : NavDirectionsApp("dashboard")
    object LabsMultiNav : NavDirectionsApp("lab_multi_nav")
    object Splash : NavDirectionsApp("splash_page")

}


@Composable
fun NavGraphApp(viewModel: NavDirectionsViewModel =  hiltViewModel()) {
    LocalNavigationState = MultiNavigationStates(
        rootNavigation = rememberMultiNavigationAppState(startDestination =
        if(BuildConfig.DEBUG_OVERALL)  "labs1" else NavDirectionsApp.Splash.route),
     dashboardNavigation =  rememberMultiNavigationAppState(startDestination =  NavDirectionsDashboard.Root.route),
    )
    // rememberMultiNavigationAppState(startDestination = "dsd"),
    LocalNavigationState.rootNavigation.setNavController(rememberNavController())


    NavigationEffects(
        navigationChannel = viewModel.navigationChannel,
    )
//    val navController = rememberNavController()
//NavDirectionsApp.Splash.route
    NavHost(navController =  LocalNavigationState.rootNavigation.getNavController,
        startDestination = LocalNavigationState.rootNavigation.getStartDestination,
        route = UiConstants.AppRoute.ROOT) {
        // startDestination "labs1"
//        val viewModelHome: HomeViewModel = HomeViewModel()
//        val viewModelSensor: SensorViewModel = SensorViewModel()

        labsGraph(LocalNavigationState.rootNavigation.getNavController)
        composable(NavDirectionsApp.Splash.route) { SplashPage() }

        composable(NavDirectionsApp.Dashboard.route) { DashboardPage() }
    }
}



@Composable
fun NavigationEffects(
    navigationChannel: Channel<NavigationIntent>,
//    navHostController: NavHostController
) {
    val activity = (LocalActivity.current)
    LaunchedEffect(activity,  navigationChannel) {
        navigationChannel.receiveAsFlow().collect { intent ->
            if (activity?.isFinishing == true) {
                return@collect
            }
            when (intent) {
                is NavigationIntent.NavigationIntentBack -> {

                    NavigationHelper.navigateBack(intent)
                }
                is NavigationIntent.NavigationIntentInApp -> {
                    NavigationHelper.navigationIntentInApp(intent)
                }

                is NavigationIntent.NavigationIntentOtherApp -> {
                    NavigationHelper.navigationIntentOtherApp(intent)
                }
            }
        }
    }
}

