package com.parikshapro.library.ui.pagesv2.launcher

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerAuth
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerDashboard
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentAuth
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentDashboard
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 18-06-2026
 */

data class LauncherUiState(
    val state: Int = 0,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val studentLoggedIn: Boolean = false,
    val ownerLoggedIn: Boolean = false,
    val ownerIsValidTenant: Boolean = false,
    val ownerHasSubscription: Boolean = false,
    val isInProgressOwner: Boolean = false,
    val isInProgress: Boolean = false,
)

@HiltViewModel
class LauncherViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val authRepository: AuthRepository,
    private val sharedOwnerRepository: SharedOwnerRepository,
) : ViewModel() {
    var uiState by mutableStateOf(LauncherUiState())
        private set

    fun checkAuth() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            val ownerLoggedIn = authRepository.hasOwnerAccount()
            val subscription = sharedOwnerRepository.mClientSubscription
            val ownerHasSubscription = ownerLoggedIn && (subscription != null && subscription.isActive())

            val tenantId = authRepository.getTenantId()
            val ownerIsValidTenant = !tenantId.isNullOrEmpty()

            val studentLoggedIn = authRepository.hasStudentAccount()

            uiState = uiState.copy(
                ownerLoggedIn = ownerLoggedIn,
                ownerHasSubscription = ownerHasSubscription,
                ownerIsValidTenant = ownerIsValidTenant,
                studentLoggedIn = studentLoggedIn,
                isInProgress = false,
            )

            Timber.d("LauncherViewModel checkAuth from local data: $uiState")
        }
    }

    fun navigateToOwnerSpace() {
        viewModelScope.launch {
            authRepository.switchRole(DataConstants.Auth.ROLE_LIBRARY)

            if (uiState.ownerHasSubscription) {
                appNavigator.tryNavigateToOtherApp(
                    route = null,
                    startRoute = NavDirectionsOwnerDashboard.Home.route,
                    appRoute = UiConstants.AppRoute.OWNER_DASHBOARD,
                    popUpToRoute = NavDirectionsApp.Launcher.route,
                    inclusive = true,
                )
            } else if (uiState.ownerLoggedIn) {
                navigateToSubscriptionPackages()
            } else if (uiState.ownerIsValidTenant) {
                appNavigator.tryNavigateToInApp(
                    route = NavDirectionsOwnerAuth.Login.route,
                    popUpToRoute = NavDirectionsApp.Launcher.route,
                    inclusive = true,
                )
            } else {
                navigateToAuthTenant()
            }
        }
    }

    fun navigateToStudentSpace() {
        viewModelScope.launch {
            authRepository.switchRole(DataConstants.Auth.ROLE_STUDENT)

            if (uiState.studentLoggedIn) {
                appNavigator.tryNavigateToOtherApp(
                    route = null,
                    startRoute = NavDirectionsStudentDashboard.Home.route,
                    appRoute = UiConstants.AppRoute.STUDENT_DASHBOARD,
                    popUpToRoute = NavDirectionsApp.Launcher.route,
                    inclusive = true,
                )
            } else {
                navigateToStudentAuth()
            }
        }
    }

    private fun navigateToAuthTenant() {
        appNavigator.tryNavigateToInApp(
            route = NavDirectionsOwnerAuth.Tenant.route,
        )
    }

    private fun navigateToSubscriptionPackages() {
        appNavigator.tryNavigateToInApp(
            route = NavDirectionsOwnerApp.SubscriptionPackages.route,
            popUpToRoute = NavDirectionsApp.Launcher.route,
            inclusive = true,
        )
    }

    private fun navigateToStudentAuth() {
        appNavigator.tryNavigateToInApp(
            route = NavDirectionsStudentAuth.Selector.route,
        )
    }

    /* ******************************************************************************
     *                            Event
     */

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }
}
