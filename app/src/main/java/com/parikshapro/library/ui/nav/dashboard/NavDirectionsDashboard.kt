package com.parikshapro.library.ui.nav.dashboard

import android.net.Uri
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SnackbarHostState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.navigation
import com.parikshapro.library.ui.nav.MultiNavigationAppState
import com.parikshapro.library.ui.owner.nav.ownerDashboardGraph
import com.parikshapro.library.ui.owner.nav.ownerDashboardGraphInner
import com.parikshapro.library.ui.owner.pages.dashboard.DashboardUiState
import timber.log.Timber


/**
 * Created by Niraj on 6-01-2025.
 */



//@OptIn(ExperimentalPagerApi::class)
@Deprecated("don't use")
fun NavGraphBuilder.dashboardGraph(
    appState: MultiNavigationAppState, route: String,
    snackbarHostState: SnackbarHostState,
    uiSate: DashboardUiState = DashboardUiState(),
    paddingValues: PaddingValues = PaddingValues()) {
    var parsedParams = Uri.parse(appState.getStartDestination)

    Timber.d("dashboardGraph : ${appState.getStartDestination}")
    navigation(startDestination = appState.getStartDestination, route = route) {
        ownerDashboardGraphInner(snackbarHostState, paddingValues)
//
//        composable(NavDirectionsOwnerDashboard.Root.route) { DashboardRootPage() }
//
//        composable(NavDirectionsOwnerDashboard.Home.route) {
//            DashboardHomePage(
//                snackbarHostState,
//                it,
//                hiltViewModel(it)
//            )
//        }
//        composable(NavDirectionsOwnerDashboard.Seats.route) {
//            SeatsPage(
//                snackbarHostState,
//                it,
//                hiltViewModel(it)
//            )
//        }
//        composable(NavDirectionsOwnerDashboard.Students.route) {
//            StudentsPage(
//                snackbarHostState,
//                it,
//                hiltViewModel(it)
//            )
//        }
//        composable(NavDirectionsOwnerDashboard.Payments.route) {
//            PaymentsPage(
//                snackbarHostState,
//                it,
//                hiltViewModel(it),
//                paddingValues
//            )
//        }

    }
}