package com.parikshapro.library.ui.owner.nav

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.parikshapro.library.ui.owner.pages.auth.login.AuthLoginPage
import com.parikshapro.library.ui.owner.pages.auth.password.change.AuthChangePasswordPage
import com.parikshapro.library.ui.owner.pages.auth.password.changev2.AuthChangePasswordV2Page
import com.parikshapro.library.ui.owner.pages.auth.password.forgot.AuthForgotPasswordPage
import com.parikshapro.library.ui.owner.pages.auth.root.AuthRootPage
import com.parikshapro.library.ui.owner.pages.auth.signup.AuthSignupPage
import com.parikshapro.library.ui.owner.pages.auth.tenant.AuthTenantPage


/**
 * Created by Niraj on 18-06-2026
 */
sealed class NavDirectionsAuth(val route: String) {
    object Root : NavDirectionsAuth("authRoot")
    object Tenant : NavDirectionsAuth("authTenant")
    object Login : NavDirectionsAuth("authLogin")
    object Signup : NavDirectionsAuth("authSignup")
    object ChangePassword : NavDirectionsAuth("changePassword")
    object ChangePasswordV2 : NavDirectionsAuth("changePasswordV2")
    object ForgotPassword : NavDirectionsAuth("forgotPassword")

    //
//    object Phone : NavDirectionsAuth("phone")


}


/**
 * Extension function containing specific Owner Auth routes.
 * This can be reused or moved as the app grows.
 */
fun NavGraphBuilder.ownerAuthGraph(navController: NavController) {
    composable(NavDirectionsAuth.Tenant.route) {
        AuthTenantPage(
            onboarding = false,
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsAuth.Login.route) {
        AuthLoginPage(
            onboarding = false,
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsAuth.Signup.route) {
        AuthSignupPage(
            onboarding = false,
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsAuth.ChangePassword.route) {
        AuthChangePasswordPage(
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsAuth.ChangePasswordV2.route) {
        AuthChangePasswordV2Page(
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsAuth.ForgotPassword.route) {
        AuthForgotPasswordPage(
            viewModel = hiltViewModel(it)
        )
    }

    composable(NavDirectionsAuth.Root.route) {
        AuthRootPage(navController)
    }
}