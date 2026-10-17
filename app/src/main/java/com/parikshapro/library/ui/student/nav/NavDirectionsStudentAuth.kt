package com.parikshapro.library.ui.student.nav

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.parikshapro.library.ui.student.pages.auth.StudentAuthSelectorPage
import com.parikshapro.library.ui.student.pages.auth.login.StudentLoginPage
import com.parikshapro.library.ui.student.pages.auth.password.forgot.StudentForgotPasswordPage
import com.parikshapro.library.ui.student.pages.auth.signup.StudentSignupPage

/**
 * Created by Niraj on 20-06-2026
 */
sealed class NavDirectionsStudentAuth(val route: String) {
    object Selector : NavDirectionsStudentAuth("st_authSelector")
    object Login : NavDirectionsStudentAuth("st_auth_login")
    object Signup : NavDirectionsStudentAuth("st_auth_signup")
    object ForgotPassword : NavDirectionsStudentAuth("st_auth_forgot_password")
}

/**
 * Extension function containing specific Student Auth routes.
 */
fun NavGraphBuilder.studentAuthGraph(navController: NavController) {
    composable(NavDirectionsStudentAuth.Selector.route) {
        StudentAuthSelectorPage(
            viewModel = hiltViewModel(it),
            onLogin = {
                navController.navigate(NavDirectionsStudentAuth.Login.route)
            },
            onCreateAccount = {
                navController.navigate(NavDirectionsStudentAuth.Signup.route)
            }
        )
    }

    composable(NavDirectionsStudentAuth.Signup.route) {
        StudentSignupPage(
            viewModel = hiltViewModel(it)
        )
    }
    
    composable(NavDirectionsStudentAuth.Login.route) {
         StudentLoginPage(
             viewModel = hiltViewModel(it)
         )
    }

    composable(NavDirectionsStudentAuth.ForgotPassword.route) {
        StudentForgotPasswordPage(
            viewModel = hiltViewModel(it)
        )
    }
}
