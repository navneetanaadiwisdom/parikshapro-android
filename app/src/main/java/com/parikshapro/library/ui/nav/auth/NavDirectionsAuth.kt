package com.parikshapro.library.ui.nav.auth

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.navigation
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerAuth
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.owner.nav.ownerAuthGraph
import com.parikshapro.library.ui.student.nav.studentAuthGraph


/**
 * Created by Niraj on 10/06/2025
 */



//@OptIn(ExperimentalPagerApi::class)
fun NavGraphBuilder.authGraph(navController: NavController) {

//    Timber.d("dashboardGraph : ${appState.getStartDestination}")
    navigation(startDestination = NavDirectionsOwnerAuth.Root.route, route = NavDirectionsOwnerApp.Auth.route) {

        ownerAuthGraph(navController)
        studentAuthGraph(navController)

//        composable(NavDirectionsAuth.Tenant.route) {
//            AuthTenantPage(
//                onboarding = false,
//                viewModel = hiltViewModel(it)
//            )
//        }
//        composable(NavDirectionsAuth.Login.route) {
//            AuthLoginPage(
//                onboarding = false,
//                viewModel = hiltViewModel(it)
//            )
//        }
//        composable(NavDirectionsAuth.Signup.route) {
//            AuthSignupPage(
//                onboarding = false,
//                viewModel = hiltViewModel(it)
//            )
//        }
//        composable(NavDirectionsAuth.ChangePassword.route) {
//            AuthChangePasswordPage(
//                viewModel = hiltViewModel(it)
//            )
//        }
//        composable(NavDirectionsAuth.ChangePasswordV2.route) {
//            AuthChangePasswordV2Page(
//                viewModel = hiltViewModel(it)
//            )
//        }
//        composable(NavDirectionsAuth.ForgotPassword.route) {
//            AuthForgotPasswordPage(
//
//                viewModel = hiltViewModel(it)
//            )
//        }
//
//        /*composable(NavDirectionsAuth.Login.route) {
//            AuthSignupPage(
//                onboarding = false,
//                viewModel = hiltViewModel(it)
//            )
//        }*/
//        composable(NavDirectionsAuth.Root.route) { AuthRootPage(navController) }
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