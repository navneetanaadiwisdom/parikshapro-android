package com.parikshapro.library.ui.owner.nav

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.labs.labsGraph
import com.parikshapro.library.ui.nav.auth.authGraph
import com.parikshapro.library.ui.pages.account.AccountPage
import com.parikshapro.library.ui.pages.allocations.locker.edit.LockerAllocationEditPage
import com.parikshapro.library.ui.pages.allocations.seats.edit.SeatAllocationEditPage
import com.parikshapro.library.ui.pages.configure.ConfigurePage
import com.parikshapro.library.ui.owner.pages.dashboard.DashboardPage
import com.parikshapro.library.ui.owner.pages.students.joining_requests.OWStudentJoiningRequestsPage
import com.parikshapro.library.ui.pages.expenses.edit.ExpenseEditPage
import com.parikshapro.library.ui.pages.expenses.list.ExpensesPage
import com.parikshapro.library.ui.pages.helpbook.HelpbookPage
import com.parikshapro.library.ui.pages.lockers.LockersPage
import com.parikshapro.library.ui.pages.offices.edit.OfficeEditPage
import com.parikshapro.library.ui.pages.offices.list.OfficesPage
import com.parikshapro.library.ui.pages.others.RefundsPage
import com.parikshapro.library.ui.pages.others.SupportChatPage
import com.parikshapro.library.ui.pages.payments.create.PaymentCreatePage
import com.parikshapro.library.ui.pages.payments.edit.PaymentEditPage
import com.parikshapro.library.ui.pages.payments.history.PaymentHistoryPage
import com.parikshapro.library.ui.pages.payments.list.PaymentsListPage
import com.parikshapro.library.ui.pages.payments.pendings.locker.StudentsLockerPendingPaymentsPage
import com.parikshapro.library.ui.pages.payments.pendings.monthly.StudentsPendingPaymentsPage
import com.parikshapro.library.ui.pages.payments.receipt.PaymentReceiptPage
import com.parikshapro.library.ui.pages.shifts.edit.ShiftEditPage
import com.parikshapro.library.ui.pages.shifts.list.ShiftsPage
import com.parikshapro.library.ui.pages.splash.SplashPage
import com.parikshapro.library.ui.pages.students.details.StudentDetailsPage
import com.parikshapro.library.ui.pages.students.edit.StudentEditPage
import com.parikshapro.library.ui.pages.students.list.StudentsListPage
import com.parikshapro.library.ui.pages.subscriptions.packages.SubscriptionPackagesPage
import com.parikshapro.library.ui.owner.pages.allocations.seats.edit.OWSeatAllocationEditPage
import com.parikshapro.library.ui.owner.pages.allocations.lockers.edit.OWLockerAllocationEditPage
import com.parikshapro.library.ui.owner.pages.lockers.requests.OWLockerRequestsPage
import com.parikshapro.library.ui.owner.pages.lockers.requests.detail.OWLockerRequestDetailPage
import com.parikshapro.library.ui.owner.pages.notifications.OWNotificationsPage
import com.parikshapro.library.ui.owner.pages.payments.requests.OWPaymentRequestsPage
import com.parikshapro.library.ui.owner.pages.payments.requests.detail.OWPaymentRequestDetailPage
import com.parikshapro.library.ui.owner.pages.seats.requests.detail.OWSeatRequestDetailPage
import com.parikshapro.library.ui.owner.pages.seats.requests.list.OWSeatRequestsPage


/**
 * Created by Niraj on 17-06-2026
 */

sealed class NavDirectionsOwnerApp(val route: String) {
    object Root : NavDirectionsOwnerApp("appRoot")
    object Dashboard : NavDirectionsOwnerApp("owner_dashboard")
    object LabsMultiNavOwner : NavDirectionsOwnerApp("lab_multi_nav")
    object Splash : NavDirectionsOwnerApp("splash_page")
    object SplashV2 : NavDirectionsOwnerApp("splash_v2")
    object Helpbook : NavDirectionsOwnerApp("helpbook_page")
    object Account : NavDirectionsOwnerApp("account_page")
    object Auth : NavDirectionsOwnerApp("auth")
    object Students : NavDirectionsOwnerApp("students")
    object StudentJoiningRequests : NavDirectionsOwnerApp("student_joining_requests")
    object OWSeatRequests : NavDirectionsOwnerApp("ow_seat_requests")
    object OWSeatRequestDetail : NavDirectionsOwnerApp("ow_seat_request_detail/")
    object OWPaymentRequests : NavDirectionsOwnerApp("ow_payment_requests")
    object OWPaymentRequestDetail : NavDirectionsOwnerApp("ow_payment_request_detail/")
    object OWLockerRequests : NavDirectionsOwnerApp("ow_locker_requests")
    object OWLockerRequestDetail : NavDirectionsOwnerApp("ow_locker_request_detail/")
    object StudentDetails : NavDirectionsOwnerApp("student_details/")
    object StudentEdits : NavDirectionsOwnerApp("student_edit/")
    object Shifts : NavDirectionsOwnerApp(UiConstants.OwnerDashboardRoutes.SHIFTS)
    object ShiftEdit : NavDirectionsOwnerApp("shift_edit/")
    object Offices : NavDirectionsOwnerApp(UiConstants.OwnerDashboardRoutes.OFFICES)
    object Configure : NavDirectionsOwnerApp(UiConstants.OwnerDashboardRoutes.CONFIGURE)
    object OfficeEdit : NavDirectionsOwnerApp("office_edit/")
    object Payments : NavDirectionsOwnerApp("payments")
    object PaymentCreateForStudent : NavDirectionsOwnerApp("payments_create_by_student/")
    object PaymentEdit : NavDirectionsOwnerApp("payment_edit/")
    object SeatAllocationEdit : NavDirectionsOwnerApp("seat_allocation_edit/")
    object OWSeatAllocationEdit : NavDirectionsOwnerApp("ow_seat_allocation_edit/")
    object PaymentHistory : NavDirectionsOwnerApp("payment_history/")
    object StudentsPendingPayments : NavDirectionsOwnerApp("students_pending_payments/")
    object StudentsLockerPendingPayments :
        NavDirectionsOwnerApp("students_locker_pending_payments/")

    object LockerAllocationEdit : NavDirectionsOwnerApp("locker_allocation_edit/")
    object OWLockerAllocationEdit : NavDirectionsOwnerApp("ow_locker_allocation_edit/")
    object Lockers : NavDirectionsOwnerApp(UiConstants.OwnerDashboardRoutes.LOCKERS)
    object Expenses : NavDirectionsOwnerApp(UiConstants.OwnerDashboardRoutes.EXPENSES)
    object ExpenseEdit : NavDirectionsOwnerApp("expense_edit/")
    object SubscriptionPackages : NavDirectionsOwnerApp("subscription_packages/")
    object PaymentReceipt : NavDirectionsOwnerApp("payment_receipt/")
    object Terms : NavDirectionsOwnerApp("terms/")
    object SupportChat : NavDirectionsOwnerApp("support_chat")
    object OWNotifications : NavDirectionsOwnerApp("ow_notifications")

}

/**
 * Extension function to define all Owner App routes.
 */
fun NavGraphBuilder.ownerAppGraph(navController: NavController) {
    // Nested graphs
    authGraph(navController)
    labsGraph(navController)

    // Common Pages
    composable(NavDirectionsOwnerApp.Splash.route) { SplashPage(hiltViewModel(it)) }
    composable(NavDirectionsOwnerApp.Helpbook.route) { HelpbookPage(hiltViewModel(it)) }
    composable(NavDirectionsOwnerApp.Account.route) { AccountPage(hiltViewModel(it)) }
    composable(NavDirectionsOwnerApp.Dashboard.route) {
        DashboardPage(
            entry = it,
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerApp.Configure.route) { ConfigurePage(hiltViewModel(it)) }
    composable(NavDirectionsOwnerApp.Shifts.route) {
        ShiftsPage(
            it,
            hiltViewModel(it)
        )
    }

    // Shift Edit
    composable(
        "${NavDirectionsOwnerApp.ShiftEdit.route}{id}?officeId={officeId}",
        arguments = listOf(
            navArgument("id") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("officeId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            }
        )
    ) {
        val id = it.arguments?.getString("id")?.takeIf { it.isNotBlank() }
        ShiftEditPage(hiltViewModel(it), id)
    }

    // Students
    composable(NavDirectionsOwnerApp.Students.route) { StudentsListPage(hiltViewModel(it)) }
    composable(NavDirectionsOwnerApp.StudentJoiningRequests.route) {
        OWStudentJoiningRequestsPage(
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerApp.OWSeatRequests.route) {
        OWSeatRequestsPage(
            viewModel = hiltViewModel(it)
        )
    }
    composable(
        "${NavDirectionsOwnerApp.OWSeatRequestDetail.route}{id}",
        arguments = listOf(navArgument("id") { type = NavType.StringType })
    ) {
        OWSeatRequestDetailPage(
            viewModel = hiltViewModel(it)
        )
    }
    composable("${NavDirectionsOwnerApp.OWPaymentRequests.route}?kind={kind}") {
        OWPaymentRequestsPage(
            viewModel = hiltViewModel(it)
        )
    }
    composable(
        "${NavDirectionsOwnerApp.OWPaymentRequestDetail.route}{id}?kind={kind}",
        arguments = listOf(
            navArgument("id") { type = NavType.StringType },
            navArgument("kind") { type = NavType.StringType; nullable = true; defaultValue = null }
        )
    ) {
        OWPaymentRequestDetailPage(
            viewModel = hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerApp.OWLockerRequests.route) {
        OWLockerRequestsPage(
            viewModel = hiltViewModel(it)
        )
    }
    composable(
        "${NavDirectionsOwnerApp.OWLockerRequestDetail.route}{id}",
        arguments = listOf(navArgument("id") { type = NavType.StringType })
    ) {
        OWLockerRequestDetailPage(
            viewModel = hiltViewModel(it)
        )
    }
    composable(
        "${NavDirectionsOwnerApp.StudentDetails.route}{id}",
        arguments = listOf(navArgument("id") {
            type = NavType.StringType; nullable = true; defaultValue = null
        })
    ) {
        val id = it.arguments?.getString("id")?.takeIf { it.isNotBlank() }
        StudentDetailsPage(it, hiltViewModel(it), id)
    }
    composable(
        "${NavDirectionsOwnerApp.StudentEdits.route}{id}",
        arguments = listOf(navArgument("id") {
            type = NavType.StringType; nullable = true; defaultValue = null
        })
    ) {
        val id = it.arguments?.getString("id")?.takeIf { it.isNotBlank() }
        StudentEditPage(hiltViewModel(it), id)
    }

    // Offices
    composable(NavDirectionsOwnerApp.Offices.route) { OfficesPage(hiltViewModel(it), it) }
    composable(
        "${NavDirectionsOwnerApp.OfficeEdit.route}{id}",
        arguments = listOf(navArgument("id") {
            type = NavType.StringType; nullable = true; defaultValue = null
        })
    ) {
        val id = it.arguments?.getString("id")?.takeIf { it.isNotBlank() }
        OfficeEditPage(hiltViewModel(it), id)
    }

    // Payments
    composable(NavDirectionsOwnerApp.Payments.route) { PaymentsListPage() }
    composable(
        "${NavDirectionsOwnerApp.PaymentCreateForStudent.route}{studentId}?paymentType={paymentType}",
        arguments = listOf(
            navArgument("studentId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("paymentType") {
                type = NavType.StringType; nullable = true; defaultValue = null
            }
        )
    ) {
        val studentId = it.arguments?.getString("studentId")?.takeIf { it.isNotBlank() }
        PaymentCreatePage(it, hiltViewModel(it), null, studentId)
    }
    composable(
        "${NavDirectionsOwnerApp.PaymentEdit.route}{id}?studentId={studentId}",
        arguments = listOf(
            navArgument("id") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("studentId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            }
        )
    ) {
        val id = it.arguments?.getString("id")
        val studentId = it.arguments?.getString("studentId")
        PaymentEditPage(it, hiltViewModel(it), id, studentId)
    }

    // Allocations
    composable(
        "${NavDirectionsOwnerApp.SeatAllocationEdit.route}{id}?shiftIds={shiftIds}&seatNumber={seatNumber}&studentId={studentId}&officeId={officeId}",
        arguments = listOf(
            navArgument("id") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("shiftIds") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("seatNumber") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("studentId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("officeId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            }
        )
    ) {
        val id = it.arguments?.getString("id")?.takeIf { it.isNotBlank() }
        SeatAllocationEditPage(it, hiltViewModel(it), id)
    }

    composable(
        "${NavDirectionsOwnerApp.OWSeatAllocationEdit.route}{id}?shiftIds={shiftIds}&seatNumber={seatNumber}&studentId={studentId}&officeId={officeId}&allocationRequestId={allocationRequestId}",
        arguments = listOf(
            navArgument("id") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("shiftIds") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("seatNumber") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("studentId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("officeId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("allocationRequestId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            }
        )
    ) {
        OWSeatAllocationEditPage(it, hiltViewModel(it))
    }

    composable(
        "${NavDirectionsOwnerApp.PaymentHistory.route}{studentId}",
        arguments = listOf(navArgument("studentId") {
            type = NavType.StringType; nullable = true; defaultValue = null
        })
    ) {
        val studentId = it.arguments?.getString("studentId")?.takeIf { it.isNotBlank() }
        PaymentHistoryPage(hiltViewModel(it), studentId)
    }

    composable(NavDirectionsOwnerApp.StudentsPendingPayments.route) {
        StudentsPendingPaymentsPage(
            it,
            hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerApp.StudentsLockerPendingPayments.route) {
        StudentsLockerPendingPaymentsPage(
            it,
            hiltViewModel(it)
        )
    }

    composable(
        "${NavDirectionsOwnerApp.LockerAllocationEdit.route}{id}?lockerNumber={lockerNumber}&studentId={studentId}&officeId={officeId}",
        arguments = listOf(
            navArgument("id") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("lockerNumber") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("studentId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("officeId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            }
        )
    ) {
        val id = it.arguments?.getString("id")?.takeIf { it.isNotBlank() }
        LockerAllocationEditPage(hiltViewModel(it), id)
    }

    composable(
        "${NavDirectionsOwnerApp.OWLockerAllocationEdit.route}{id}?lockerNumber={lockerNumber}&studentId={studentId}&officeId={officeId}&allocationRequestId={allocationRequestId}",
        arguments = listOf(
            navArgument("id") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("lockerNumber") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("studentId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("officeId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("allocationRequestId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            }
        )
    ) {
        OWLockerAllocationEditPage(hiltViewModel(it))
    }

    // Others
    composable(NavDirectionsOwnerApp.Lockers.route) {
        LockersPage(
            it,
            hiltViewModel(it)
        )
    }
    composable(NavDirectionsOwnerApp.Expenses.route) {
        ExpensesPage(
            it,
            hiltViewModel(it)
        )
    }
    composable(
        "${NavDirectionsOwnerApp.ExpenseEdit.route}{id}?officeId={officeId}",
        arguments = listOf(
            navArgument("id") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("officeId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            }
        )
    ) {
        val id = it.arguments?.getString("id")?.takeIf { it.isNotBlank() }
        ExpenseEditPage(hiltViewModel(it), id)
    }

    composable(NavDirectionsOwnerApp.SubscriptionPackages.route) {
        SubscriptionPackagesPage(
            hiltViewModel(it)
        )
    }

    composable(
        route = "${NavDirectionsOwnerApp.PaymentReceipt.route}{studentId}/{paymentHistoryId}",
        arguments = listOf(
            navArgument("studentId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            },
            navArgument("paymentHistoryId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            }
        )
    ) {
        PaymentReceiptPage(it, hiltViewModel(it))
    }

    composable(NavDirectionsOwnerApp.Terms.route) { RefundsPage(navController) }
    composable(NavDirectionsOwnerApp.SupportChat.route) { SupportChatPage(navController) }
    composable(NavDirectionsOwnerApp.OWNotifications.route) {
        OWNotificationsPage(
            viewModel = hiltViewModel(it)
        )
    }
}