package com.parikshapro.library.ui.nav.app

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.composable
import com.parikshapro.library.BuildConfig
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.nav.MultiNavigationStates
import com.parikshapro.library.ui.nav.NavigationEffects
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerDashboard
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.owner.nav.ownerAppGraph
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentDashboard
import com.parikshapro.library.ui.student.nav.studentAppGraph
import com.parikshapro.library.ui.nav.rememberMultiNavigationAppState
import com.parikshapro.library.ui.pagesv2.launcher.LauncherPage
import com.parikshapro.library.ui.pagesv2.splash.SplashV2Page

/**
 * Created by Niraj on 03-01-2025.
 */



sealed class NavDirectionsApp(val route: String) {
    object Launcher : NavDirectionsApp("app_launcher")
    object SplashV2 : NavDirectionsApp("splash_v2")
}




@Composable
fun NavGraphApp(viewModel: NavDirectionsAppViewModel = hiltViewModel()) {
    LocalNavigationState = MultiNavigationStates(
        rootNavigation = rememberMultiNavigationAppState(
            startDestination =
                if (BuildConfig.DEBUG_OVERALL) "labs1" else NavDirectionsApp.SplashV2.route
        ),
        ownerDashboardNavigation = rememberMultiNavigationAppState(startDestination = NavDirectionsOwnerDashboard.Root.route),
        studentDashboardNavigation = rememberMultiNavigationAppState(startDestination = NavDirectionsStudentDashboard.Root.route),
    )
    // rememberMultiNavigationAppState(startDestination = "dsd"),

    val navController = rememberNavController()
    LocalNavigationState.rootNavigation.setNavController(navController)


    NavigationEffects(
        navigationChannel = viewModel.navigationChannel,
    )

//    LocalNavigationState.rootNavigation.setNavController(navController)

//    val navController = rememberNavController()
//NavDirectionsOwnerApp.Splash.route
    NavHost(
        navController = LocalNavigationState.rootNavigation.getNavController,
        startDestination = LocalNavigationState.rootNavigation.getStartDestination,
        route = UiConstants.AppRoute.ROOT
    ) {

        ownerAppGraph(navController)
        studentAppGraph(navController)

        composable(NavDirectionsApp.Launcher.route) { LauncherPage(hiltViewModel(it)) }
        composable(NavDirectionsApp.SplashV2.route) { SplashV2Page(hiltViewModel(it)) }

//        // startDestination "labs1"
////        val viewModelHome: HomeViewModel = HomeViewModel()
////        val viewModelSensor: SensorViewModel = SensorViewModel()
//
//        authGraph(LocalNavigationState.rootNavigation.getNavController)
//        labsGraph(LocalNavigationState.rootNavigation.getNavController)
//        composable(NavDirectionsOwnerApp.Splash.route) { SplashPage(hiltViewModel(it)) }
//        composable(NavDirectionsOwnerApp.Helpbook.route) { HelpbookPage(hiltViewModel(it)) }
//        composable(NavDirectionsOwnerApp.Account.route) { AccountPage(hiltViewModel(it)) }
//
//        composable(NavDirectionsOwnerApp.Dashboard.route) { DashboardPage(hiltViewModel(it)) }
//
//        composable(NavDirectionsOwnerApp.Configure.route) { ConfigurePage(hiltViewModel(it)) }
//
//        composable(NavDirectionsOwnerApp.Shifts.route) { ShiftsPage(it, hiltViewModel(it)) }
//
//
//        composable(
//            "${NavDirectionsOwnerApp.ShiftEdit.route}{id}?officeId={officeId}",
//            arguments = listOf(
//                navArgument("id") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                },
//                navArgument("officeId") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                }
//            )
//        ) {
//            var id = it.arguments?.getString("id")
//
//            id = if (id?.isNotBlank() == true) id else null;
//            Timber.d("composable 2: ${NavDirectionsOwnerApp.ShiftEdit.route}: ${id}")
//            ShiftEditPage(hiltViewModel(it), id)
//        }
//        composable(NavDirectionsOwnerApp.Students.route) {
//            StudentsListPage(
//                hiltViewModel(it)
//            )
//        }
//        composable(
//            "${NavDirectionsOwnerApp.StudentDetails.route}{id}",
//            arguments = listOf(
//                navArgument("id") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                }
//            )
//        ) {
//            var id = it.arguments?.getString("id")
//            id = if (id?.isNotBlank() == true) id else null;
//            StudentDetailsPage(it, hiltViewModel(it), id)
//        }
//        composable(
//            "${NavDirectionsOwnerApp.StudentEdits.route}{id}",
//            arguments = listOf(
//                navArgument("id") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                }
//            )
//        ) {
//            var id = it.arguments?.getString("id")
//            id = if (id?.isNotBlank() == true) id else null;
//            StudentEditPage(hiltViewModel(it), id)
//        }
//        composable(NavDirectionsOwnerApp.Offices.route) {
//            OfficesPage(
//                hiltViewModel(it), it
//            )
//        }
//        composable(
//            "${NavDirectionsOwnerApp.OfficeEdit.route}{id}",
//
//            arguments = listOf(
//                navArgument("id") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                }
//            )
//        ) {
//
//            var id = it.arguments?.getString("id")
//
//            Timber.d("composable ${NavDirectionsOwnerApp.OfficeEdit.route}: ${id}")
//
//            id = if (id?.isNotBlank() == true) id else null;
//            Timber.d("composable 2: ${NavDirectionsOwnerApp.OfficeEdit.route}: ${id}")
//            OfficeEditPage(hiltViewModel(it), id)
//        }
//        composable(NavDirectionsOwnerApp.Payments.route) { PaymentsListPage() }
//
//        composable(
//            "${NavDirectionsOwnerApp.PaymentCreateForStudent.route}{studentId}?paymentType={paymentType}",
//
//            arguments = listOf(
//                navArgument("studentId") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                },
//                navArgument("paymentType") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                }
//            )
//        ) {
//
//            var studentId = it.arguments?.getString("studentId")
//
////            Timber.d("composable ${NavDirectionsOwnerApp.PaymentEditForStudent.route}: ${studentId}")
//
//            studentId = if (studentId?.isNotBlank() == true) studentId else null;
////            Timber.d("composable 2: ${NavDirectionsOwnerApp.SeatAllocationEdit.route}: ${id}")
//            PaymentCreatePage(it, hiltViewModel(it), null, studentId)
//        }
//
//        composable(
//            "${NavDirectionsOwnerApp.PaymentEdit.route}{id}?studentId={studentId}",
//
//            arguments = listOf(
//                navArgument("id") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                },
//                navArgument("studentId") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                }
//            )
//        ) {
//
//            val id = it.arguments?.getString("id")
//            val studentId = it.arguments?.getString("studentId")
//
//            PaymentEditPage(it, hiltViewModel(it), id, studentId)
//        }
//
//        composable(
//            "${NavDirectionsOwnerApp.SeatAllocationEdit.route}{id}?shiftIds={shiftIds}&seatNumber={seatNumber}&studentId={studentId}&officeId={officeId}",
//
//            arguments = listOf(
//                navArgument("id") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                },
//                navArgument("shiftIds") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                },
//                navArgument("seatNumber") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                },
//                navArgument("studentId") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                },
//
//                navArgument("officeId") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                }
//            )
//        ) {
//
//            var id = it.arguments?.getString("id")
//
////            Timber.d("composable ${NavDirectionsOwnerApp.SeatAllocationEdit.route}: ${id}")
//
//            id = if (id?.isNotBlank() == true) id else null;
////            Timber.d("composable 2: ${NavDirectionsOwnerApp.SeatAllocationEdit.route}: ${id}")
//            SeatAllocationEditPage(it, hiltViewModel(it), id)
//        }
//
//        composable(
//            "${NavDirectionsOwnerApp.PaymentHistory.route}{studentId}",
//
//            arguments = listOf(
//                navArgument("studentId") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                }
//            )
//        ) {
//
//            var studentId = it.arguments?.getString("studentId")
//            Timber.d("composable ${NavDirectionsOwnerApp.OfficeEdit.route}: ${studentId}")
//            studentId = if (studentId?.isNotBlank() == true) studentId else null;
//            Timber.d("composable 2: ${NavDirectionsOwnerApp.OfficeEdit.route}: ${studentId}")
//            PaymentHistoryPage(hiltViewModel(it), studentId)
//        }
//
//        composable(NavDirectionsOwnerApp.StudentsPendingPayments.route) {
//            StudentsPendingPaymentsPage(
//                it,
//                hiltViewModel(it)
//            )
//        }
//
//        composable(NavDirectionsOwnerApp.StudentsLockerPendingPayments.route) {
//            StudentsLockerPendingPaymentsPage(
//                it,
//                hiltViewModel(it)
//            )
//        }
//
//
//        composable(
//            "${NavDirectionsOwnerApp.LockerAllocationEdit.route}{id}?lockerNumber={lockerNumber}&studentId={studentId}&officeId={officeId}",
//            arguments = listOf(
//                navArgument("id") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                },
//                navArgument("lockerNumber") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                },
//                navArgument("studentId") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                },
//
//                navArgument("officeId") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                }
//
//            )
//        ) {
//            var id = it.arguments?.getString("id")
////            Timber.d("composable ${NavDirectionsOwnerApp.SeatAllocationEdit.route}: ${id}")
//            id = if (id?.isNotBlank() == true) id else null;
////            Timber.d("composable 2: ${NavDirectionsOwnerApp.SeatAllocationEdit.route}: ${id}")
//            LockerAllocationEditPage(hiltViewModel(it), id)
//        }
//
//        composable(NavDirectionsOwnerApp.Lockers.route) { LockersPage(it, hiltViewModel(it)) }
//
//        composable(NavDirectionsOwnerApp.Expenses.route) { ExpensesPage(it, hiltViewModel(it)) }
//
//        composable(
//            "${NavDirectionsOwnerApp.ExpenseEdit.route}{id}?officeId={officeId}",
//            arguments = listOf(
//                navArgument("id") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                },
//                navArgument("officeId") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                }
//            )
//        ) {
//            var id = it.arguments?.getString("id")
//            id = if (id?.isNotBlank() == true) id else null;
//            ExpenseEditPage(hiltViewModel(it), id)
//        }
//
//        composable(NavDirectionsOwnerApp.SubscriptionPackages.route) {
//            SubscriptionPackagesPage(
//                hiltViewModel(it)
//            )
//        }
//
//        composable(
//            route = "${NavDirectionsOwnerApp.PaymentReceipt.route}{studentId}/{paymentHistoryId}",
//            arguments = listOf(
//
//                navArgument("studentId") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                },
//                navArgument("paymentHistoryId") {
//                    type = NavType.StringType
//                    nullable = true
//                    defaultValue = null
//                }
//                /*navArgument("payment") {
//                    type = NavType.ParcelableType(PaymentHistoryRM::class.java)
//                }*/
//            )
//        ) {
//
//            var studentId = it.arguments?.getString("studentId")
//            studentId = if (studentId?.isNotBlank() == true) studentId else null;
//
//            var paymentHistoryId = it.arguments?.getString("paymentHistoryId")
//            paymentHistoryId =
//                if (paymentHistoryId?.isNotBlank() == true) paymentHistoryId else null;
//
////            val payment = it.arguments?.getParcelableSafe<PaymentHistoryRM>("payment")
////            if (payment != null) {
//            PaymentReceiptPage(it, hiltViewModel(it))
////            }
//        }
//
//        composable(NavDirectionsOwnerApp.Terms.route) {
//            RefundsPage(
//                LocalNavigationState.rootNavigation.getNavController
//            )
//        }
//
//        composable(NavDirectionsOwnerApp.SupportChat.route) {
//            SupportChatPage(
//                LocalNavigationState.rootNavigation.getNavController
//            )
//        }
    }
}
