package com.parikshapro.library.ui.student.nav

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.parikshapro.library.ui.student.pages.auth.StudentAuthSelectorPage


/**
 * Created by Niraj on 20-06-2026
 */
sealed class NavDirectionsStudentAuth(val route: String) {
    object Selector : NavDirectionsStudentAuth("st_authSelector")
}


/**
 * Extension function containing specific Owner Auth routes.
 * This can be reused or moved as the app grows.
 */
fun NavGraphBuilder.studentAuthGraph(navController: NavController) {
    composable(NavDirectionsStudentAuth.Selector.route) {
        StudentAuthSelectorPage (
//            onboarding = false,
//            viewModel = hiltViewModel(it)
        )
    }
}