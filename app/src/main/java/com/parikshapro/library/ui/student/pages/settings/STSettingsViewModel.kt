package com.parikshapro.library.ui.student.pages.settings

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentApp
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 25-09-2026
 */
data class STSettingsUiState(
    val versionName: String = BuildConfig.VERSION_NAME,
    val showLogoutDialog: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class STSettingsViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val authRepository: AuthRepository
) : ViewModel() {

    var uiState by mutableStateOf(STSettingsUiState())
        private set

    fun navigateBack() {
        appNavigator.tryNavigateBack<Any?>()
    }

    fun onHelpCenterClick() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.SupportChat.route)
    }

    fun onGetSupportClick() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.SupportChat.route)
    }

    fun onChangePasswordClick() {
        uiState = uiState.copy(eventSnackbar = triggered("Change Password feature coming soon"))
    }

    fun onRefundPolicyClick() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.RefundPolicy.route)
    }

    fun onPrivacyPolicyClick() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentApp.PrivacyPolicy.route)
    }

    fun onLogoutClick() {
        uiState = uiState.copy(showLogoutDialog = true)
    }

    fun dismissLogoutDialog() {
        uiState = uiState.copy(showLogoutDialog = false)
    }

    fun confirmLogout() {
        uiState = uiState.copy(showLogoutDialog = false)
        viewModelScope.launch {
            authRepository.logout(role = DataConstants.Auth.ROLE_STUDENT)
            appNavigator.tryNavigateToInApp(
                route = NavDirectionsStudentAuth.Selector.route,
                popUpToRoute = NavDirectionsStudentApp.Dashboard.route,
                inclusive = true
            )
        }
    }

    fun onSnackbarDismiss() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
