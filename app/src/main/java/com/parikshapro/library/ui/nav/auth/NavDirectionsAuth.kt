package com.parikshapro.library.ui.nav.auth

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.pages.auth.login.AuthLoginPage
import com.parikshapro.library.ui.pages.auth.password.change.AuthChangePasswordPage
import com.parikshapro.library.ui.pages.auth.password.changev2.AuthChangePasswordV2Page
import com.parikshapro.library.ui.pages.auth.password.forget.AuthForgotPasswordPage
import com.parikshapro.library.ui.pages.auth.root.AuthRootPage
import com.parikshapro.library.ui.pages.auth.signup.AuthSignupPage
import com.parikshapro.library.ui.pages.auth.tenant.AuthTenantPage
import timber.log.Timber


/**
 * Created by Niraj on 10/06/2025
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

//@OptIn(ExperimentalPagerApi::class)
fun NavGraphBuilder.authGraph(navController: NavController) {

//    Timber.d("dashboardGraph : ${appState.getStartDestination}")
    navigation(startDestination = NavDirectionsAuth.Root.route, route = NavDirectionsApp.Auth.route) {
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

        /*composable(NavDirectionsAuth.Login.route) {
            AuthSignupPage(
                onboarding = false,
                viewModel = hiltViewModel(it)
            )
        }*/
        composable(NavDirectionsAuth.Root.route) { AuthRootPage(navController) }
//        composable(
//            "${NavDirectionsAuth.Phone.route}?section={section}",
//            listOf(navArgument("section") {
//                nullable = true
//            })
//        ) {
//            AuthPhonePage(
//                navController,
//
//                section = it.arguments?.getString("section")?.toInt()
//                    ?: AuthUiConstants.Phone.SECTION_NUMBER,
//            )
//        }
    }
}