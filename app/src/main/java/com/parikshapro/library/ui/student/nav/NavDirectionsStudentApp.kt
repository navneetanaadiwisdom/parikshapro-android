package com.parikshapro.library.ui.student.nav

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.parikshapro.library.ui.student.pages.dashboard.StudentDashboardPage
import com.parikshapro.library.ui.student.pages.payments.list.STPaymentDetailPage
import com.parikshapro.library.ui.student.pages.payments.pendings.locker.STPendingLockerPaymentPage
import com.parikshapro.library.ui.student.pages.payments.pendings.payout.STPendingPaymentPayoutPage
import com.parikshapro.library.ui.student.pages.payments.pendings.seat.STPendingSeatPaymentPage

/**
 * Created by Niraj on 18-06-2026
 */
sealed class NavDirectionsStudentApp(val route: String) {
    object Dashboard : NavDirectionsStudentApp("st_dashboard")
    object Terms : NavDirectionsStudentApp("st_terms/")
    object JoinLibrary : NavDirectionsStudentApp("st_join_library")
    object SeatAllocationChange : NavDirectionsStudentApp("st_seat_allocation_change/{tenantId}")
    object LockerAllocationEdit : NavDirectionsStudentApp("st_locker_allocation_edit/{tenantId}")
    object PendingSeatPayment : NavDirectionsStudentApp("st_pending_seat_payment")
    object PendingLockerPayment : NavDirectionsStudentApp("st_pending_locker_payment")
    object PendingPaymentPayout : NavDirectionsStudentApp("st_pending_payment_payout/{tenantId}?seatId={seatId}&lockerId={lockerId}&paymentRequestId={paymentRequestId}&kind={kind}&pendingPayment={pendingPayment}") {
        fun createRoute(
            tenantId: String,
            seatId: Int? = null,
            lockerId: Int? = null,
            paymentRequestId: Int? = null,
            kind: String? = null,
            pendingPayment: com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM? = null,
        ): String {
            val encodedPayment = pendingPayment?.let {
                com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM.toEncodedJson(it)
            } ?: ""
            return route
                .replace("{tenantId}", tenantId)
                .replace("{seatId}", seatId?.toString() ?: "")
                .replace("{lockerId}", lockerId?.toString() ?: "")
                .replace("{paymentRequestId}", paymentRequestId?.toString() ?: "")
                .replace("{kind}", kind ?: "")
                .replace("{pendingPayment}", encodedPayment)
        }
    }
    object Notifications : NavDirectionsStudentApp("st_notifications")
    object PaymentDetail : NavDirectionsStudentApp("st_payment_detail/{paymentId}")
    object ProfileEdit : NavDirectionsStudentApp("st_profile_edit")
    object Settings : NavDirectionsStudentApp("st_settings")
    object SupportChat : NavDirectionsStudentApp("st_support_chat")
    object RefundPolicy : NavDirectionsStudentApp("st_refund_policy")
    object PrivacyPolicy : NavDirectionsStudentApp("st_privacy_policy")
    object ChangePassword : NavDirectionsStudentApp("st_change_password")
}

/**
 * Extension function to define all Student App routes.
 */
fun NavGraphBuilder.studentAppGraph(navController: NavController) {
    composable(NavDirectionsStudentApp.Dashboard.route) {
        StudentDashboardPage(hiltViewModel(it))
    }

    composable(NavDirectionsStudentApp.ProfileEdit.route) {
        com.parikshapro.library.ui.student.pages.profile.edit.STProfileEditPage()
    }

    composable(NavDirectionsStudentApp.JoinLibrary.route) {
        com.parikshapro.library.ui.student.pages.join.STJoinLibraryPage(
            onBack = { navController.popBackStack() },
            onNavigateToDashboard = {
                navController.popBackStack(NavDirectionsStudentApp.Dashboard.route, false)
            }
        )
    }

    composable(
        NavDirectionsStudentApp.SeatAllocationChange.route,
        arguments = listOf(
            androidx.navigation.navArgument("tenantId") { type = androidx.navigation.NavType.StringType }
        )
    ) {
        com.parikshapro.library.ui.student.pages.allocations.seats.STSeatAllocationEditPage()
    }

    composable(
        NavDirectionsStudentApp.LockerAllocationEdit.route,
        arguments = listOf(
            androidx.navigation.navArgument("tenantId") { type = androidx.navigation.NavType.StringType }
        )
    ) {
        com.parikshapro.library.ui.student.pages.allocations.lockers.STLockerAllocationEditPage()
    }

    composable(NavDirectionsStudentApp.PendingSeatPayment.route) {
        STPendingSeatPaymentPage()
    }

    composable(NavDirectionsStudentApp.PendingLockerPayment.route) {
        STPendingLockerPaymentPage()
    }

    composable(
        NavDirectionsStudentApp.PendingPaymentPayout.route,
        arguments = listOf(
            androidx.navigation.navArgument("tenantId") { type = androidx.navigation.NavType.StringType },
            androidx.navigation.navArgument("seatId") { 
                type = androidx.navigation.NavType.StringType
                nullable = true
                defaultValue = null
            },
            androidx.navigation.navArgument("lockerId") { 
                type = androidx.navigation.NavType.StringType
                nullable = true
                defaultValue = null
            },
            androidx.navigation.navArgument("paymentRequestId") {
                type = androidx.navigation.NavType.StringType
                nullable = true
                defaultValue = null
            },
            androidx.navigation.navArgument("kind") {
                type = androidx.navigation.NavType.StringType
                nullable = true
                defaultValue = null
            },
            androidx.navigation.navArgument("pendingPayment") {
                type = androidx.navigation.NavType.StringType
                nullable = true
                defaultValue = null
            }
        )
    ) {
        STPendingPaymentPayoutPage()
    }

    composable(NavDirectionsStudentApp.Notifications.route) {
        com.parikshapro.library.ui.student.pages.notifications.STNotificationsPage()
    }

    composable(NavDirectionsStudentApp.Settings.route) {
        com.parikshapro.library.ui.student.pages.settings.STSettingsPage()
    }

    composable(NavDirectionsStudentApp.SupportChat.route) {
        com.parikshapro.library.ui.pages.others.SupportChatPage(navController)
    }

    composable(NavDirectionsStudentApp.RefundPolicy.route) {
        com.parikshapro.library.ui.pages.others.RefundsScreen(
            navController = navController,
            url = "https://parikshapro.com/refund"
        )
    }

    composable(NavDirectionsStudentApp.PrivacyPolicy.route) {
        com.parikshapro.library.ui.pages.others.RefundsScreen(
            navController = navController,
            url = "https://parikshapro.com/privacy"
        )
    }

    composable(
        NavDirectionsStudentApp.PaymentDetail.route,
        arguments = listOf(
            androidx.navigation.navArgument("paymentId") { type = androidx.navigation.NavType.StringType }
        )
    ) {
        STPaymentDetailPage()
    }

    composable(NavDirectionsStudentApp.ChangePassword.route) {
        com.parikshapro.library.ui.student.pages.auth.password.change.StudentChangePasswordPage()
    }
}
