package com.parikshapro.library.ui.owner.pages.notifications

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.notifications.OWNotificationsRepository
import com.parikshapro.library.types.branch.owner.OWNotificationRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 15-09-2026
 */
data class OWNotificationsUiState(
    val isInProgress: Boolean = false,
    val notifications: List<OWNotificationRM> = emptyList(),
    val unreadCount: Int = 0
)

@HiltViewModel
class OWNotificationsViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val notificationsRepository: OWNotificationsRepository
) : ViewModel() {

    var uiState by mutableStateOf(OWNotificationsUiState())
        private set

    private var hasUnreadCountChanged = false

    init {
        loadNotifications()
    }

    fun loadNotifications() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            
            val result = notificationsRepository.getNotifications()
            if (result is DomainResult.Success) {
                uiState = uiState.copy(
                    notifications = result.value,
                    unreadCount = result.value.count { it.isAdminRead != true }
                )
            }
            uiState = uiState.copy(isInProgress = false)
        }
    }

    fun markAsRead(notification: OWNotificationRM) {
        if (notification.isAdminRead == true || notification.id == null) return
        
        viewModelScope.launch {
            val result = notificationsRepository.markAsRead(notification.id)
            if (result is DomainResult.Success) {
                // Update locally
                uiState = uiState.copy(
                    notifications = uiState.notifications.map {
                        if (it.id == notification.id) it.copy(isAdminRead = true) else it
                    },
                    unreadCount = (uiState.unreadCount - 1).coerceAtLeast(0)
                )
                hasUnreadCountChanged = true
            }
        }
    }

    fun onNotificationClick(notification: OWNotificationRM) {
        Timber.d("onNotificationClick: type=${notification.type}, sourceRequestId=${notification.sourceRequestId}")
        viewModelScope.launch {
            if (notification.isAdminRead != true && notification.id != null) {
                val result = notificationsRepository.markAsRead(notification.id)
                if (result is DomainResult.Success) {
                    uiState = uiState.copy(
                        notifications = uiState.notifications.map {
                            if (it.id == notification.id) it.copy(isAdminRead = true) else it
                        },
                        unreadCount = (uiState.unreadCount - 1).coerceAtLeast(0)
                    )
                    hasUnreadCountChanged = true
                }
            }

            navigateToDestination(notification)
        }
    }

    private fun navigateToDestination(notification: OWNotificationRM) {
        val sourceId = notification.sourceRequestId
        when (notification.type) {
            DataConstants.Notification.TYPE_SEAT_BOOKING_REQUEST,
            DataConstants.Notification.TYPE_SEAT_CHANGE_REQUEST,
            DataConstants.Notification.TYPE_SEAT_REMOVE_REQUEST -> {
                if (sourceId != null) {
                    appNavigator.tryNavigateToInApp("${NavDirectionsOwnerApp.OWSeatRequestDetail.route}$sourceId")
                }
            }

            DataConstants.Notification.TYPE_LOCKER_BOOKING_REQUEST,
            DataConstants.Notification.TYPE_LOCKER_CHANGE_REQUEST,
            DataConstants.Notification.TYPE_LOCKER_REMOVE_REQUEST -> {
                if (sourceId != null) {
                    appNavigator.tryNavigateToInApp("${NavDirectionsOwnerApp.OWLockerRequestDetail.route}$sourceId")
                }
            }

            DataConstants.Notification.TYPE_SEAT_PAYMENT_REQUEST -> {
                if (sourceId != null) {
                    appNavigator.tryNavigateToInApp("${NavDirectionsOwnerApp.OWPaymentRequestDetail.route}$sourceId?kind=${DataConstants.PaymentRequest.KIND_SEAT}")
                }
            }

            DataConstants.Notification.TYPE_LOCKER_PAYMENT_REQUEST -> {
                if (sourceId != null) {
                    appNavigator.tryNavigateToInApp("${NavDirectionsOwnerApp.OWPaymentRequestDetail.route}$sourceId?kind=${DataConstants.PaymentRequest.KIND_LOCKER}")
                }
            }

            DataConstants.Notification.TYPE_REGISTRATION_PAYMENT_REQUEST -> {
                if (sourceId != null) {
                    appNavigator.tryNavigateToInApp("${NavDirectionsOwnerApp.OWPaymentRequestDetail.route}$sourceId?kind=${DataConstants.PaymentRequest.KIND_REGISTRATION}")
                }
            }

            DataConstants.Notification.TYPE_JOIN_LIBRARY_REQUEST -> {
                appNavigator.tryNavigateToInApp(NavDirectionsOwnerApp.StudentJoiningRequests.route)
            }
        }
    }

    fun markAllAsRead() {
        viewModelScope.launch {
            val result = notificationsRepository.markAllAsRead()
            if (result is DomainResult.Success) {
                if (uiState.unreadCount > 0) {
                    hasUnreadCountChanged = true
                }
                uiState = uiState.copy(
                    notifications = uiState.notifications.map { it.copy(isAdminRead = true) },
                    unreadCount = 0
                )
            }
        }
    }

    fun navigateBack() {
        val resultArgs = OWNotificationsResultArg(
            resultArg = if (hasUnreadCountChanged) UiConstants.NavigationResultArgs.resultSuccess
            else UiConstants.NavigationResultArgs.resultCanceled,
            unreadCount = uiState.unreadCount
        )
        appNavigator.tryNavigateBack(
            result = resultArgs,
            resultKey = OWNotificationsResultArg.RESULT_KEY
        )
    }
}
