package com.parikshapro.library.ui.student.pages.dashboard.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.notifications.STNotificationsRepository
import com.parikshapro.library.domain.student.payments.STStudentPaymentsRepository
import com.parikshapro.library.types.branch.student.STNotificationRM
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentApp
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentDashboard
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 08-09-2026
 */
data class StudentHomeUiState(
    val isInProgress: Boolean = false,
    val pendingSeatPayments: List<STStudentPendingPaymentRM> = emptyList(),
    val pendingLockerPayments: List<STStudentPendingPaymentRM> = emptyList(),
    val recentActivities: List<STNotificationRM> = emptyList(),
    val unreadNotificationCount: Int = 0,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class StudentHomeViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val paymentsRepository: STStudentPaymentsRepository,
    private val notificationsRepository: STNotificationsRepository,
    private val preferenceStorage: PreferenceStorage
) : ViewModel() {

    var uiState by mutableStateOf(StudentHomeUiState())
        private set

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val userId = preferenceStorage.studentUserId.first() ?: 0
            
            val seatResult = paymentsRepository.getPendingSeatPayments()
            val lockerResult = paymentsRepository.getPendingLockerPayments()
            val notificationResult = notificationsRepository.getNotifications(userId, unreadOnly = true)
            
            uiState = uiState.copy(
                isInProgress = false,
                pendingSeatPayments = if (seatResult is DomainResult.Success) seatResult.value else emptyList(),
                pendingLockerPayments = if (lockerResult is DomainResult.Success) lockerResult.value else emptyList(),
                recentActivities = if (notificationResult is DomainResult.Success) notificationResult.value.take(3) else emptyList(),
                unreadNotificationCount = if (notificationResult is DomainResult.Success) notificationResult.value.size else 0
            )
            
            if (seatResult is DomainResult.Failure) {
                 uiState = uiState.copy(eventSnackbar = triggered(seatResult.throwable?.message ?: "Failed to load seat payments"))
            }
            if (lockerResult is DomainResult.Failure) {
                 uiState = uiState.copy(eventSnackbar = triggered(lockerResult.throwable?.message ?: "Failed to load locker payments"))
            }
        }
    }

    fun updateUnreadCount(count: Int) {
        uiState = uiState.copy(unreadNotificationCount = count)
    }

    fun onJoinNewSpace() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.JoinLibrary.route)
    }

    fun onSeeAllPendingSeatPayments() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.PendingSeatPayment.route)
    }

    fun onSeeAllPendingLockerPayments() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.PendingLockerPayment.route)
    }

    fun onSeeAllNotifications() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.Notifications.route)
    }

    fun onAccountClick() {
        // Since we are in the dashboard, we want to select the Account tab
        // However, StudentDashboardViewModel handles tab selection.
        // We can navigate to the account route directly.
        appNavigator.tryNavigateToInApp(NavDirectionsStudentDashboard.Account.route)
    }

    fun onPaymentClick(payment: STStudentPendingPaymentRM) {
        val kind = when {
            payment.seatAllocationId != null -> "SEAT"
            payment.lockerAllocationId != null -> "LOCKER"
            else -> null
        }
        val route = NavDirectionsStudentApp.PendingPaymentPayout.createRoute(
            tenantId = payment.tenantId ?: "",
            seatId = payment.seatAllocationId,
            lockerId = payment.lockerAllocationId,
            paymentRequestId = payment.paymentRequestId,
            kind = kind,
            pendingPayment = payment,
        )
        appNavigator.tryNavigateToInApp(route)
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
