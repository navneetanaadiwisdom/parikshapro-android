package com.parikshapro.library.ui.student.pages.notifications

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.notifications.STNotificationsRepository
import com.parikshapro.library.types.branch.student.STNotificationRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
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
                    unreadCount = result.value.count { it.studentRead != true }
                )
            }
            uiState = uiState.copy(isInProgress = false)
        }
    }

    fun markAsRead(notification: STNotificationRM) {
        if (notification.studentRead == true || notification.id == null) return
        
        viewModelScope.launch {
            val result = notificationsRepository.markAsRead(notification.id)
            if (result is DomainResult.Success) {
                // Update locally
                uiState = uiState.copy(
                    notifications = uiState.notifications.map {
                        if (it.id == notification.id) it.copy(studentRead = true, isStudentRead = true) else it
                    },
                    unreadCount = (uiState.unreadCount - 1).coerceAtLeast(0)
                )
            }
        }
    }

    fun markAllAsRead() {
        viewModelScope.launch {
            val userId = preferenceStorage.studentUserId.first() ?: 0
            val result = notificationsRepository.markAllAsRead(userId)
            if (result is DomainResult.Success) {
                uiState = uiState.copy(
                    notifications = uiState.notifications.map { it.copy(studentRead = true, isStudentRead = true) },
                    unreadCount = 0
                )
            }
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Unit>()
    }
}
