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
sealed class NavDirectionsOwnerAuth(val route: String) {
    object Root : NavDirectionsOwnerAuth("authRoot")
    object Tenant : NavDirectionsOwnerAuth("authTenant")
    object Login : NavDirectionsOwnerAuth("authLogin")
    object Signup : NavDirectionsOwnerAuth("authSignup")
    object ChangePassword : NavDirectionsOwnerAuth("changePassword")
    object ChangePasswordV2 : NavDirectionsOwnerAuth("changePasswordV2")
    object ForgotPassword : NavDirectionsOwnerAuth("forgotPassword")

    //
//    object Phone : NavDirectionsAuth("phone")


}


/**
 * Extension function containing specific Owner Auth routes.
 * This can be reused or moved as the app grows.
 */
fun NavGraphBuilder.ownerAuthGraph(navController: NavController) {
    composable(NavDirectionsOwnerAuth.Tenant.route) {
        AuthTenantPage(
            onboarding = false,
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerAuth.Login.route) {
        AuthLoginPage(
            onboarding = false,
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerAuth.Signup.route) {
        AuthSignupPage(
            onboarding = false,
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerAuth.ChangePassword.route) {
        AuthChangePasswordPage(
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerAuth.ChangePasswordV2.route) {
        AuthChangePasswordV2Page(
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerAuth.ForgotPassword.route) {
        AuthForgotPasswordPage(
            viewModel = hiltViewModel(it)
        )
    }

    composable(NavDirectionsOwnerAuth.Root.route) {
        AuthRootPage(navController)
    }
}