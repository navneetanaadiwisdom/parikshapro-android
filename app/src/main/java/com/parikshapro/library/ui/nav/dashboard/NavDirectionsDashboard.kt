package com.parikshapro.library.ui.nav.dashboard

import android.net.Uri
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SnackbarHostState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.MultiNavigationAppState
import com.parikshapro.library.ui.pages.dashboard.DashboardUiState
import com.parikshapro.library.ui.pages.dashboard.home.DashboardHomePage
import com.parikshapro.library.ui.pages.dashboard.payments.PaymentsPage
import com.parikshapro.library.ui.pages.dashboard.root.DashboardRootPage
import com.parikshapro.library.ui.pages.dashboard.seats.SeatsPage
import com.parikshapro.library.ui.pages.dashboard.students.StudentsPage
import timber.log.Timber


/**
 * Created by Niraj on 6-01-2025.
 */
sealed class NavDirectionsDashboard(val route: String) {
    object Root : NavDirectionsDashboard("dashboard-root")

    object Home : NavDirectionsDashboard(UiConstants.DashboardRoutes.HOME)
    object Seats : NavDirectionsDashboard(UiConstants.DashboardRoutes.SEATS)
    object Students : NavDirectionsDashboard(UiConstants.DashboardRoutes.STUDENTS)

    object Payments : NavDirectionsDashboard(UiConstants.DashboardRoutes.PAYMENTS)

    //


}


//@OptIn(ExperimentalPagerApi::class)
fun NavGraphBuilder.dashboardGraph(
    appState: MultiNavigationAppState, route: String,
    snackbarHostState: SnackbarHostState,
    uiSate: DashboardUiState = DashboardUiState(),
    paddingValues: PaddingValues = PaddingValues()) {
    var parsedParams = Uri.parse(appState.getStartDestination)

    Timber.d("dashboardGraph : ${appState.getStartDestination}")
    navigation(startDestination = appState.getStartDestination, route = route) {
        composable(NavDirectionsDashboard.Root.route) { DashboardRootPage() }

        composable(NavDirectionsDashboard.Home.route) {
            DashboardHomePage(
                snackbarHostState,
                it,
                hiltViewModel(it)
            )
        }
        composable(NavDirectionsDashboard.Seats.route) {
            SeatsPage(
                snackbarHostState,
                it,
                hiltViewModel(it)
            )
        }
        composable(NavDirectionsDashboard.Students.route) {
            StudentsPage(
                snackbarHostState,
                it,
                hiltViewModel(it)
            )
        }
        composable(NavDirectionsDashboard.Payments.route) {
            PaymentsPage(
                snackbarHostState,
                it,
                hiltViewModel(it),
                paddingValues
            )
        }

    }
}