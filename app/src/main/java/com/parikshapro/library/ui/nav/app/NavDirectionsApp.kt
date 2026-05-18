package com.parikshapro.library.ui.nav.app

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.parikshapro.library.ui.labs.labsGraph
import com.parikshapro.library.BuildConfig
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.nav.MultiNavigationStates
import com.parikshapro.library.ui.nav.auth.authGraph
import com.parikshapro.library.ui.pages.dashboard.DashboardPage
import com.parikshapro.library.ui.nav.dashboard.NavDirectionsDashboard
import com.parikshapro.library.ui.nav.rememberMultiNavigationAppState
import com.parikshapro.library.ui.pages.account.AccountPage
import com.parikshapro.library.ui.pages.allocations.locker.edit.LockerAllocationEditPage
import com.parikshapro.library.ui.pages.allocations.seats.edit.SeatAllocationEditPage
import com.parikshapro.library.ui.pages.configure.ConfigurePage
import com.parikshapro.library.ui.pages.expenses.edit.ExpenseEditPage
import com.parikshapro.library.ui.pages.expenses.list.ExpensesPage
import com.parikshapro.library.ui.pages.helpbook.HelpbookPage
import com.parikshapro.library.ui.pages.lockers.LockersPage
import com.parikshapro.library.ui.pages.offices.edit.OfficeEditPage
import com.parikshapro.library.ui.pages.offices.list.OfficesPage
import com.parikshapro.library.ui.pages.payments.create.PaymentCreatePage
import com.parikshapro.library.ui.pages.payments.edit.PaymentEditPage
import com.parikshapro.library.ui.pages.payments.history.PaymentHistoryPage
import com.parikshapro.library.ui.pages.payments.list.PaymentsListPage
import com.parikshapro.library.ui.pages.payments.pendings.locker.StudentsLockerPendingPaymentsPage
import com.parikshapro.library.ui.pages.payments.pendings.monthly.StudentsPendingPaymentsPage
import com.parikshapro.library.ui.pages.shifts.edit.ShiftEditPage
import com.parikshapro.library.ui.pages.shifts.list.ShiftsPage
import com.parikshapro.library.ui.pages.splash.SplashPage
import com.parikshapro.library.ui.pages.students.details.StudentDetailsPage
import com.parikshapro.library.ui.pages.students.edit.StudentEditPage
import com.parikshapro.library.ui.pages.students.list.StudentsListPage
import com.parikshapro.library.ui.pages.subscriptions.packages.SubscriptionPackagesPage
import com.parikshapro.library.ui.pages.dashboard.NavigationEffects
import com.parikshapro.library.ui.pages.others.RefundsPage
import com.parikshapro.library.ui.pages.others.SupportChatPage
import com.parikshapro.library.ui.pages.payments.receipt.PaymentReceiptPage
import timber.log.Timber

/**
 * Created by Niraj on 03-01-2025.
 */

sealed class NavDirectionsApp(val route: String) {
    object Root : NavDirectionsApp("appRoot")
    object Dashboard : NavDirectionsApp("dashboard")
    object LabsMultiNav : NavDirectionsApp("lab_multi_nav")
    object Splash : NavDirectionsApp("splash_page")
    object Helpbook : NavDirectionsApp("helpbook_page")
    object Account : NavDirectionsApp("account_page")
    object Auth : NavDirectionsApp("auth")
    object Students : NavDirectionsApp("students")
    object StudentDetails : NavDirectionsApp("student_details/")
    object StudentEdits : NavDirectionsApp("student_edit/")
    object Shifts : NavDirectionsApp(UiConstants.DashboardRoutes.SHIFTS)
    object ShiftEdit : NavDirectionsApp("shift_edit/")
    object Offices : NavDirectionsApp(UiConstants.DashboardRoutes.OFFICES)
    object Configure : NavDirectionsApp(UiConstants.DashboardRoutes.CONFIGURE)
    object OfficeEdit : NavDirectionsApp("office_edit/")
    object Payments : NavDirectionsApp("payments")
    object PaymentCreateForStudent : NavDirectionsApp("payments_create_by_student/")
    object PaymentEdit : NavDirectionsApp("payment_edit/")
    object SeatAllocationEdit : NavDirectionsApp("seat_allocation_edit/")
    object PaymentHistory : NavDirectionsApp("payment_history/")
    object StudentsPendingPayments : NavDirectionsApp("students_pending_payments/")
    object StudentsLockerPendingPayments : NavDirectionsApp("students_locker_pending_payments/")
    object LockerAllocationEdit : NavDirectionsApp("locker_allocation_edit/")
    object Lockers : NavDirectionsApp(UiConstants.DashboardRoutes.LOCKERS)
    object Expenses : NavDirectionsApp(UiConstants.DashboardRoutes.EXPENSES)
    object ExpenseEdit : NavDirectionsApp("expense_edit/")
    object SubscriptionPackages : NavDirectionsApp("subscription_packages/")
    object PaymentReceipt : NavDirectionsApp("payment_receipt/")
    object Terms : NavDirectionsApp("terms/")
    object SupportChat : NavDirectionsApp("support_chat")

}


@Composable
fun NavGraphApp(viewModel: NavDirectionsAppViewModel = hiltViewModel()) {
    LocalNavigationState = MultiNavigationStates(
        rootNavigation = rememberMultiNavigationAppState(
            startDestination =
                if (BuildConfig.DEBUG_OVERALL) "labs1" else NavDirectionsApp.Splash.route
        ),
        dashboardNavigation = rememberMultiNavigationAppState(startDestination = NavDirectionsDashboard.Root.route),
    )
    // rememberMultiNavigationAppState(startDestination = "dsd"),
    LocalNavigationState.rootNavigation.setNavController(rememberNavController())


    NavigationEffects(
        navigationChannel = viewModel.navigationChannel,
    )
//    val navController = rememberNavController()
//NavDirectionsApp.Splash.route
    NavHost(
        navController = LocalNavigationState.rootNavigation.getNavController,
        startDestination = LocalNavigationState.rootNavigation.getStartDestination,
        route = UiConstants.AppRoute.ROOT
    ) {
        // startDestination "labs1"
//        val viewModelHome: HomeViewModel = HomeViewModel()
//        val viewModelSensor: SensorViewModel = SensorViewModel()

        authGraph(LocalNavigationState.rootNavigation.getNavController)
        labsGraph(LocalNavigationState.rootNavigation.getNavController)
        composable(NavDirectionsApp.Splash.route) { SplashPage(hiltViewModel(it)) }
        composable(NavDirectionsApp.Helpbook.route) { HelpbookPage(hiltViewModel(it)) }
        composable(NavDirectionsApp.Account.route) { AccountPage(hiltViewModel(it)) }

        composable(NavDirectionsApp.Dashboard.route) { DashboardPage(hiltViewModel(it)) }

        composable(NavDirectionsApp.Configure.route) { ConfigurePage(hiltViewModel(it)) }

        composable(NavDirectionsApp.Shifts.route) { ShiftsPage(it, hiltViewModel(it)) }


        composable(
            "${NavDirectionsApp.ShiftEdit.route}{id}?officeId={officeId}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
                navArgument("officeId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {
            var id = it.arguments?.getString("id")

            id = if (id?.isNotBlank() == true) id else null;
            Timber.d("composable 2: ${NavDirectionsApp.ShiftEdit.route}: ${id}")
            ShiftEditPage(hiltViewModel(it), id)
        }
        composable(NavDirectionsApp.Students.route) {
            StudentsListPage(
                hiltViewModel(it)
            )
        }
        composable(
            "${NavDirectionsApp.StudentDetails.route}{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {
            var id = it.arguments?.getString("id")
            id = if (id?.isNotBlank() == true) id else null;
            StudentDetailsPage(it, hiltViewModel(it), id)
        }
        composable(
            "${NavDirectionsApp.StudentEdits.route}{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {
            var id = it.arguments?.getString("id")
            id = if (id?.isNotBlank() == true) id else null;
            StudentEditPage(hiltViewModel(it), id)
        }
        composable(NavDirectionsApp.Offices.route) {
            OfficesPage(
                hiltViewModel(it), it
            )
        }
        composable(
            "${NavDirectionsApp.OfficeEdit.route}{id}",

            arguments = listOf(
                navArgument("id") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {

            var id = it.arguments?.getString("id")

            Timber.d("composable ${NavDirectionsApp.OfficeEdit.route}: ${id}")

            id = if (id?.isNotBlank() == true) id else null;
            Timber.d("composable 2: ${NavDirectionsApp.OfficeEdit.route}: ${id}")
            OfficeEditPage(hiltViewModel(it), id)
        }
        composable(NavDirectionsApp.Payments.route) { PaymentsListPage() }

        composable(
            "${NavDirectionsApp.PaymentCreateForStudent.route}{studentId}?paymentType={paymentType}",

            arguments = listOf(
                navArgument("studentId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
                navArgument("paymentType") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {

            var studentId = it.arguments?.getString("studentId")

//            Timber.d("composable ${NavDirectionsApp.PaymentEditForStudent.route}: ${studentId}")

            studentId = if (studentId?.isNotBlank() == true) studentId else null;
//            Timber.d("composable 2: ${NavDirectionsApp.SeatAllocationEdit.route}: ${id}")
            PaymentCreatePage(it, hiltViewModel(it), null, studentId)
        }

        composable(
            "${NavDirectionsApp.PaymentEdit.route}{id}?studentId={studentId}",

            arguments = listOf(
                navArgument("id") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
                navArgument("studentId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {

            val id = it.arguments?.getString("id")
            val studentId = it.arguments?.getString("studentId")

            PaymentEditPage(it, hiltViewModel(it), id, studentId)
        }

        composable(
            "${NavDirectionsApp.SeatAllocationEdit.route}{id}?shiftIds={shiftIds}&seatNumber={seatNumber}&studentId={studentId}&officeId={officeId}",

            arguments = listOf(
                navArgument("id") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
                navArgument("shiftIds") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
                navArgument("seatNumber") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
                navArgument("studentId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },

                navArgument("officeId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {

            var id = it.arguments?.getString("id")

//            Timber.d("composable ${NavDirectionsApp.SeatAllocationEdit.route}: ${id}")

            id = if (id?.isNotBlank() == true) id else null;
//            Timber.d("composable 2: ${NavDirectionsApp.SeatAllocationEdit.route}: ${id}")
            SeatAllocationEditPage(it, hiltViewModel(it), id)
        }

        composable(
            "${NavDirectionsApp.PaymentHistory.route}{studentId}",

            arguments = listOf(
                navArgument("studentId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {

            var studentId = it.arguments?.getString("studentId")
            Timber.d("composable ${NavDirectionsApp.OfficeEdit.route}: ${studentId}")
            studentId = if (studentId?.isNotBlank() == true) studentId else null;
            Timber.d("composable 2: ${NavDirectionsApp.OfficeEdit.route}: ${studentId}")
            PaymentHistoryPage(hiltViewModel(it), studentId)
        }

        composable(NavDirectionsApp.StudentsPendingPayments.route) {
            StudentsPendingPaymentsPage(
                it,
                hiltViewModel(it)
            )
        }

        composable(NavDirectionsApp.StudentsLockerPendingPayments.route) {
            StudentsLockerPendingPaymentsPage(
                it,
                hiltViewModel(it)
            )
        }


        composable(
            "${NavDirectionsApp.LockerAllocationEdit.route}{id}?lockerNumber={lockerNumber}&studentId={studentId}&officeId={officeId}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
                navArgument("lockerNumber") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
                navArgument("studentId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },

                navArgument("officeId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }

            )
        ) {
            var id = it.arguments?.getString("id")
//            Timber.d("composable ${NavDirectionsApp.SeatAllocationEdit.route}: ${id}")
            id = if (id?.isNotBlank() == true) id else null;
//            Timber.d("composable 2: ${NavDirectionsApp.SeatAllocationEdit.route}: ${id}")
            LockerAllocationEditPage(hiltViewModel(it), id)
        }

        composable(NavDirectionsApp.Lockers.route) { LockersPage(it, hiltViewModel(it)) }

        composable(NavDirectionsApp.Expenses.route) { ExpensesPage(it, hiltViewModel(it)) }

        composable(
            "${NavDirectionsApp.ExpenseEdit.route}{id}?officeId={officeId}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
                navArgument("officeId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {
            var id = it.arguments?.getString("id")
            id = if (id?.isNotBlank() == true) id else null;
            ExpenseEditPage(hiltViewModel(it), id)
        }

        composable(NavDirectionsApp.SubscriptionPackages.route) {
            SubscriptionPackagesPage(
                hiltViewModel(it)
            )
        }

        composable(
            route = "${NavDirectionsApp.PaymentReceipt.route}{studentId}/{paymentHistoryId}",
            arguments = listOf(

                navArgument("studentId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
                navArgument("paymentHistoryId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
                /*navArgument("payment") {
                    type = NavType.ParcelableType(PaymentHistoryRM::class.java)
                }*/
            )
        ) {

            var studentId = it.arguments?.getString("studentId")
            studentId = if (studentId?.isNotBlank() == true) studentId else null;

            var paymentHistoryId = it.arguments?.getString("paymentHistoryId")
            paymentHistoryId =
                if (paymentHistoryId?.isNotBlank() == true) paymentHistoryId else null;

//            val payment = it.arguments?.getParcelableSafe<PaymentHistoryRM>("payment")
//            if (payment != null) {
            PaymentReceiptPage(it, hiltViewModel(it))
//            }
        }

        composable(NavDirectionsApp.Terms.route) {
            RefundsPage(
                LocalNavigationState.rootNavigation.getNavController
            )
        }

        composable(NavDirectionsApp.SupportChat.route) {
            SupportChatPage(
                LocalNavigationState.rootNavigation.getNavController
            )
        }
    }
}
