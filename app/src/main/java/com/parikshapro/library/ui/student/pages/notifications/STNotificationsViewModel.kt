package com.parikshapro.library.ui.student.pages.notifications

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.notifications.STNotificationsRepository
import com.parikshapro.library.types.branch.student.STNotificationRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentApp
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 10-09-2026
 */
data class STNotificationsUiState(
    val isInProgress: Boolean = false,
    val notifications: List<STNotificationRM> = emptyList(),
    val unreadCount: Int = 0
)

@HiltViewModel
class STNotificationsViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val notificationsRepository: STNotificationsRepository,
    private val preferenceStorage: PreferenceStorage
) : ViewModel() {

    var uiState by mutableStateOf(STNotificationsUiState())
        private set

    private var hasUnreadCountChanged = false

    init {
        loadNotifications()
    }

    fun loadNotifications() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val userId = preferenceStorage.studentUserId.first() ?: 0
            
            val result = notificationsRepository.getNotifications(userId)
            if (result is DomainResult.Success) {
                uiState = uiState.copy(
                    notifications = result.value,
                    unreadCount = result.value.count { it.isStudentRead != true }
                )
            }
            uiState = uiState.copy(isInProgress = false)
        }
    }

    fun markAsRead(notification: STNotificationRM) {
        if (notification.isStudentRead == true || notification.id == null) return
        
        viewModelScope.launch {
            val result = notificationsRepository.markAsRead(notification.id)
            if (result is DomainResult.Success) {
                // Update locally
                uiState = uiState.copy(
                    notifications = uiState.notifications.map {
                        if (it.id == notification.id) it.copy(isStudentRead = true) else it
                    },
                    unreadCount = (uiState.unreadCount - 1).coerceAtLeast(0)
                )
                hasUnreadCountChanged = true
            }
        }
    }

    fun onNotificationClick(notification: STNotificationRM) {
        Timber.d("onNotificationClick: type=${notification.type}, tenantId=${notification.tenantId}")
        viewModelScope.launch {
            if (notification.isStudentRead != true && notification.id != null) {
                val result = notificationsRepository.markAsRead(notification.id)
                if (result is DomainResult.Success) {
                    uiState = uiState.copy(
                        notifications = uiState.notifications.map {
                            if (it.id == notification.id) it.copy(isStudentRead = true) else it
                        },
                        unreadCount = (uiState.unreadCount - 1).coerceAtLeast(0)
                    )
                    hasUnreadCountChanged = true
                }
            }

            navigateToDestination(notification)
        }
    }

    private fun navigateToDestination(notification: STNotificationRM) {
        val tenantId = notification.tenantId
        when (notification.type) {
            DataConstants.Notification.TYPE_SEAT_PAYMENT_REQUEST -> {
                appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.PendingSeatPayment.route)
            }
            DataConstants.Notification.TYPE_LOCKER_PAYMENT_REQUEST -> {
                appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.PendingLockerPayment.route)
            }
            DataConstants.Notification.TYPE_REGISTRATION_PAYMENT_REQUEST -> {
                val requestId = notification.sourceRequestId
                if (!tenantId.isNullOrEmpty() && requestId != null) {
                    appNavigator.tryNavigateToInApp(
                        NavDirectionsStudentApp.PendingPaymentPayout.createRoute(
                            tenantId = tenantId,
                            paymentRequestId = requestId,
                            kind = DataConstants.PaymentRequest.KIND_REGISTRATION
                        )
                    )
                }
            }
            DataConstants.Notification.TYPE_SEAT_BOOKING_REQUEST,
            DataConstants.Notification.TYPE_SEAT_CHANGE_REQUEST,
            DataConstants.Notification.TYPE_SEAT_REMOVE_REQUEST -> {
                if (!tenantId.isNullOrEmpty()) {
                    appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.SeatAllocationChange.route.replace("{tenantId}", tenantId))
                }
            }
            DataConstants.Notification.TYPE_LOCKER_BOOKING_REQUEST,
            DataConstants.Notification.TYPE_LOCKER_CHANGE_REQUEST,
            DataConstants.Notification.TYPE_LOCKER_REMOVE_REQUEST -> {
                if (!tenantId.isNullOrEmpty()) {
                    appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.LockerAllocationEdit.route.replace("{tenantId}", tenantId))
                }
            }
            DataConstants.Notification.TYPE_JOIN_LIBRARY_REQUEST -> {
                appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.JoinLibrary.route)
            }
            DataConstants.Notification.TYPE_PROFILE_REMINDER -> {
                appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.ProfileEdit.route)
            }
        }
    }

    fun markAllAsRead() {
        viewModelScope.launch {
            val userId = preferenceStorage.studentUserId.first() ?: 0
            val result = notificationsRepository.markAllAsRead(userId)
            if (result is DomainResult.Success) {
                if (uiState.unreadCount > 0) {
                    hasUnreadCountChanged = true
                }
                uiState = uiState.copy(
                    notifications = uiState.notifications.map { it.copy(isStudentRead = true) },
                    unreadCount = 0
                )
            }
        }
    }

    fun navigateBack() {
        val resultArgs = STNotificationsResultArg(
            resultArg = if (hasUnreadCountChanged) UiConstants.NavigationResultArgs.resultSuccess
            else UiConstants.NavigationResultArgs.resultCanceled,
            unreadCount = uiState.unreadCount
        )
        appNavigator.tryNavigateBack(
            result = resultArgs,
            resultKey = STNotificationsResultArg.RESULT_KEY
        )
    }
}
