package com.parikshapro.library.ui.nav

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

/**
 * Created by Niraj on 03-01-2025.
 */


@Composable
fun rememberMultiNavigationAppState(
    startDestination: String,
    navController: NavHostController = rememberNavController()
) = remember(navController, startDestination) {
    MultiNavigationAppState(navController, startDestination)
}

class MultiNavigationAppState(
    private var navController: NavHostController? = null,
    private val startDestination: String? = null,
) {

    fun setNavController(pNavController: NavHostController) {
        navController = pNavController


    }

    var getStartDestination: String = startDestination?:"root"//!!
        private set

    var getNavController: NavHostController = navController!!
        get() {
            return navController!!
        }
        private set

    fun setStartDestination(route: String) {
        getStartDestination = route
    }

    @SuppressLint("RestrictedApi")
    fun printBackStack() {
        println("--------------------")
        navController!!.currentBackStack.value.forEach {
            println("screen : ${it.destination.route}")
        }
        println("--------------------")
    }

    @Composable
    fun isRouteActive(route: String): Boolean {
        var navHostController = navController

        return if (navHostController != null) {
            val destination = navHostController.getDestination()
            return destination?.any {
                (it.route.equals(route))
            } ?: false
        } else {
            false
        }
    }

    fun navigateTo(route: String, popUpTo: Boolean, popUpToInclusive: Boolean) {
        getNavController.navigate(route) {
            if (popUpTo) {
                popUpTo(route) {
                    inclusive = popUpToInclusive
                    saveState = false
                }
            }
        }
    }
}

@Composable
fun NavHostController.getDestination(): Sequence<NavDestination>? {
    val navBackStackEntry by this.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    return currentDestination?.hierarchy
}

data class MultiNavigationStates(
    var rootNavigation: MultiNavigationAppState = MultiNavigationAppState(),
//    var authNavigation: MultiNavigationAppState = MultiNavigationAppState(),
    var ownerDashboardNavigation: MultiNavigationAppState = MultiNavigationAppState(
//        startDestination = NavDirectionsDashboard.TodayQuiz.route
    ),

    var studentDashboardNavigation: MultiNavigationAppState = MultiNavigationAppState(),
//    var labsMultiNav: MultiNavigationAppState = MultiNavigationAppState(),
)

lateinit var LocalNavigationState: MultiNavigationStates