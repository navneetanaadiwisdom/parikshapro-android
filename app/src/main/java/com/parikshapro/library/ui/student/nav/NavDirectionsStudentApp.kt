package com.parikshapro.library.ui.student.nav

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.parikshapro.library.ui.student.pages.dashboard.StudentDashboardPage

/**
 * Created by Niraj on 18-06-2026
 */
sealed class NavDirectionsStudentApp(val route: String) {
    object Dashboard : NavDirectionsStudentApp("st_dashboard")
    object Terms : NavDirectionsStudentApp("st_terms/")
    object JoinLibrary : NavDirectionsStudentApp("st_join_library")
}

/**
 * Extension function to define all Student App routes.
 */
fun NavGraphBuilder.studentAppGraph(navController: NavController) {
    composable(NavDirectionsStudentApp.Dashboard.route) {
        StudentDashboardPage(hiltViewModel(it))
    }

    composable(NavDirectionsStudentApp.JoinLibrary.route) {
        com.parikshapro.library.ui.student.pages.join.STJoinLibraryPage(
            onBack = { navController.popBackStack() },
            onNavigateToDashboard = {
                navController.popBackStack(NavDirectionsStudentApp.Dashboard.route, false)
            }
        )
    }
}
