package com.parikshapro.library.ui.student.pages.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.nav.NavigationEffects
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentDashboard
import com.parikshapro.library.ui.student.nav.studentDashboardGraph
import com.parikshapro.library.ui.student.pages.dashboard.scaffold.StudentDashboardScaffold
import de.palm.composestateevents.EventEffect
import timber.log.Timber

@Composable
fun StudentDashboardPage(
    viewModel: StudentDashboardViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val navController = rememberNavController()

    LocalNavigationState.studentDashboardNavigation.setNavController(navController)

    LaunchedEffect(navController) {
        LocalNavigationState.studentDashboardNavigation.getNavController.addOnDestinationChangedListener { controller, _, _ ->
            val route = controller.currentDestination?.route
            viewModel.onCurrentRouteChange(route)
            Timber.d("Student Dashboard BackStack: $route")
        }
    }

    NavigationEffects(
        navigationChannel = viewModel.navigationChannel,
    )

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    StudentDashboardScreen(
        snackbarHostState = snackbarHostState,
        uiState = viewModel.uiState,
        onTabSelected = { viewModel.onRouteSelected(it) }
    )
}

@Composable
fun StudentDashboardScreen(
    snackbarHostState: SnackbarHostState,
    uiState: StudentDashboardUiState,
    onTabSelected: (com.parikshapro.library.ui.owner.pages.dashboard.scaffold.DashboardNavigationItem) -> Unit
) {
    StudentDashboardScaffold(
        currentTabRoute = uiState.activeTab,
        tabList = uiState.navigationTabs,
        onTabSelected = onTabSelected
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(TdResDrawable.surfaceRadialGradient(MaterialTheme.colorScheme))
        ) {
            NavHost(
                navController = LocalNavigationState.studentDashboardNavigation.getNavController,
                startDestination = UiConstants.AppRoute.STUDENT_DASHBOARD,
                modifier = Modifier.fillMaxSize()
            ) {
                studentDashboardGraph(
                    appState = LocalNavigationState.studentDashboardNavigation,
                    route = UiConstants.AppRoute.STUDENT_DASHBOARD,
                    snackbarHostState = snackbarHostState
                )
            }
            SnackbarHost(hostState = snackbarHostState)
        }
    }
}
