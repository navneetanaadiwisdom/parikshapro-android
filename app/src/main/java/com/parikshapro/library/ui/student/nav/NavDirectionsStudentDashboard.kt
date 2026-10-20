package com.parikshapro.library.ui.student.nav

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SnackbarHostState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.MultiNavigationAppState
import com.parikshapro.library.ui.student.pages.dashboard.home.StudentHomePage
import com.parikshapro.library.ui.student.pages.dashboard.root.StudentDashboardRootPage
import com.parikshapro.library.ui.student.pages.dashboard.spaces.StudentSpacesPage
import com.parikshapro.library.ui.student.pages.dashboard.payments.STPaymentsPage
import com.parikshapro.library.ui.student.pages.dashboard.account.StudentAccountPage
import timber.log.Timber

sealed class NavDirectionsStudentDashboard(val route: String) {
    object Root : NavDirectionsStudentDashboard("st_dashboard_root")
    object Home : NavDirectionsStudentDashboard(UiConstants.OwnerDashboardRoutes.STUDENT_HOME)
    object Spaces : NavDirectionsStudentDashboard(UiConstants.OwnerDashboardRoutes.STUDENT_SPACES)
    object Payments : NavDirectionsStudentDashboard(UiConstants.OwnerDashboardRoutes.STUDENT_PAYMENTS)
    object Account : NavDirectionsStudentDashboard(UiConstants.OwnerDashboardRoutes.STUDENT_ACCOUNT)
}

fun NavGraphBuilder.studentDashboardGraph(
    appState: MultiNavigationAppState,
    route: String,
    snackbarHostState: SnackbarHostState,
    paddingValues: PaddingValues = PaddingValues()
) {
    Timber.d("studentDashboardGraph : ${appState.getStartDestination}")
    navigation(startDestination = appState.getStartDestination, route = route) {
        studentDashboardGraphInner(snackbarHostState, paddingValues)
    }
}

fun NavGraphBuilder.studentDashboardGraphInner(
    snackbarHostState: SnackbarHostState,
    paddingValues: PaddingValues = PaddingValues()
) {
    composable(NavDirectionsStudentDashboard.Root.route) {
        StudentDashboardRootPage()
    }

    composable(NavDirectionsStudentDashboard.Home.route) {
        StudentHomePage(entry = it, snackbarHostState = snackbarHostState)
    }
    composable(NavDirectionsStudentDashboard.Spaces.route) {
        StudentSpacesPage()
    }
    composable(NavDirectionsStudentDashboard.Payments.route) {
        STPaymentsPage()
    }
    composable(NavDirectionsStudentDashboard.Account.route) {
        StudentAccountPage()
    }
}
