package com.parikshapro.library.ui.nav.owner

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
sealed class NavDirectionsOwnerDashboard(val route: String) {
    object Root : NavDirectionsOwnerDashboard("dashboard-root")

    object Home : NavDirectionsOwnerDashboard(UiConstants.OwnerDashboardRoutes.HOME)
    object Seats : NavDirectionsOwnerDashboard(UiConstants.OwnerDashboardRoutes.SEATS)
    object Students : NavDirectionsOwnerDashboard(UiConstants.OwnerDashboardRoutes.STUDENTS)

    object Payments : NavDirectionsOwnerDashboard(UiConstants.OwnerDashboardRoutes.PAYMENTS)

    //


}

/**
 * Extension function for Owner Dashboard internal routes.
 */
fun NavGraphBuilder.ownerDashboardGraph(
    snackbarHostState: SnackbarHostState,
    paddingValues: PaddingValues = PaddingValues()
) {
    composable(NavDirectionsOwnerDashboard.Root.route) { DashboardRootPage() }

    composable(NavDirectionsOwnerDashboard.Home.route) {
        DashboardHomePage(
            snackbarHostState,
            it,
            hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerDashboard.Seats.route) {
        SeatsPage(
            snackbarHostState,
            it,
            hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerDashboard.Students.route) {
        StudentsPage(
            snackbarHostState,
            it,
            hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerDashboard.Payments.route) {
        PaymentsPage(
            snackbarHostState,
            it,
            hiltViewModel(it),
            paddingValues
        )
    }

}