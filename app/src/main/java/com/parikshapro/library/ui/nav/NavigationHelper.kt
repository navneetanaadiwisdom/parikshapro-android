package com.parikshapro.library.ui.nav

import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.NavigationIntent
import timber.log.Timber

/**
 *Created by Niraj on 3-01-2025
 */
object NavigationHelper {

    fun getNavigation(appRoute: String? = null): MultiNavigationAppState {
        Timber.d("getNavigation: $appRoute")
//        else if(appRoute == UiConstants.AppRoute.AUTH){
//            LocalNavigationState.authNavigation
//        }
        return if(appRoute == UiConstants.AppRoute.DASHBOARD){
            LocalNavigationState.dashboardNavigation
        }


        else if(appRoute == UiConstants.AppRoute.LABS_MULTI_NAV){
            LocalNavigationState.dashboardNavigation
        }else {
            LocalNavigationState.rootNavigation
        }
    }

    fun navigateBack(intent: NavigationIntent.NavigationIntentBack){


        val navHostController = getNavigation(intent.selfAppRoute).getNavController
        // LocalNavigationState.dashboardNavigation.getNavController
        if (intent.route != null) {
            var isPoped = navHostController.popBackStack(intent.route, intent.inclusive)
            Timber.d("NavigationHelper navigateBack Pop : ${intent.route} ${isPoped}")
        } else {
            var isPoped = navHostController.popBackStack()
            Timber.d("NavigationHelper navigateBack Pop 1 : ${intent.route} ${isPoped}")

            if(!isPoped){
                Timber.d("NavigationHelper navigateBack Pop 2 : ${intent.route}")
                // TODO not poped
                // TODO pop from default root
            }
        }
    }

    fun navigationIntentInApp(intent: NavigationIntent.NavigationIntentInApp){
        val navHostController =  getNavigation(intent.selfAppRoute).getNavController //LocalNavigationState.dashboardNavigation.getNavController
        navHostController.navigate(intent.route) {
            launchSingleTop = intent.isSingleTop
            intent.popUpToRoute?.let { popUpToRoute ->
                popUpTo(popUpToRoute) { inclusive = intent.inclusive }
            }
        }
    }

    fun navigationIntentOtherApp(intent: NavigationIntent.NavigationIntentOtherApp){
        // TODO do check if app root is ready to load into other app if the other app routes are in background of current app

        val navHostSelfController =  getNavigation(intent.selfAppRoute).getNavController //LocalNavigationState.dashboardNavigation.getNavController

        if(intent.popUpToInRoute!=null){

            Timber.d("navigationIntentOtherApp 1: ${intent.popUpToInRoute} ${intent.inclusive}")
            navHostSelfController.popBackStack(intent.popUpToInRoute, intent.inclusive)
        }

//        val navHostNavigation =  getNavigation(intent.appRoute)//LocalNavigationState.dashboardNavigation.getNavController
        val navHostNavigationRoot =  getNavigation(UiConstants.AppRoute.ROOT)//LocalNavigationState.dashboardNavigation.getNavController

        if(intent.appRoute !=null && intent.appRoute != UiConstants.AppRoute.ROOT){
//            navHostController
            val navHostNavigation =  getNavigation(intent.appRoute)//LocalNavigationState.dashboardNavigation.getNavController

            if(intent.startRoute!=null){
                 navHostNavigation.setStartDestination(intent.startRoute)
                navHostNavigationRoot.getNavController.navigate(intent.appRoute)
            }else if(intent.route!=null){
                navHostNavigation.getNavController.navigate(intent.appRoute )
            }


//            navHostNavigation.getNavController.navigate(intent.appRoute )
 /*           LocalNavigationState.dashboardNavigation.setStartDestination(
                NavDirectionsDashboard.MyProfile.route
            )  */
        }else {

            intent.route?.let { navHostNavigationRoot.getNavController.navigate(it) }
        }
    }


}