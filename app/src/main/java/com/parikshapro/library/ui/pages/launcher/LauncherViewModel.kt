package com.parikshapro.library.ui.pages.launcher

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.subscriptions.SubscriptionsRepository
import com.parikshapro.library.types.subscriptions.ClientSubscriptionRM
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

//    val search: String = "",


)

@HiltViewModel
class LauncherViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,

    private var authRepository: AuthRepository,
    private val officesRepository: OfficesRepository,
    private val sharedOwnerRepository: SharedOwnerRepository,
    private val subscriptionsRepository: SubscriptionsRepository,
) : ViewModel() {
    var uiState by mutableStateOf(LauncherUiState())
        private set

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
                    inclusive = true
                )
            } else {
                navigateToAuthTenant()

            }

        }

    }

    private fun navigateToAuthTenant() {

        appNavigator.tryNavigateToInApp(
            route = NavDirectionsOwnerAuth.Tenant.route,
//            popUpToRoute = NavDirectionsApp.Launcher.route,
//            inclusive = true
        )

    }

    private fun navigateToSubscriptionPackages() {

        appNavigator.tryNavigateToInApp(
//            NavDirectionsApp.Dashboard.route,
            NavDirectionsOwnerApp.SubscriptionPackages.route,
            popUpToRoute = NavDirectionsApp.Launcher.route,
            inclusive = true

        )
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


    fun navigateToStudentAuth() {
//        viewModelScope.launch {
//            authRepository.switchRole(DataConstants.Auth.ROLE_STUDENT)

        appNavigator.tryNavigateToInApp(
            route = NavDirectionsStudentAuth.Selector.route
        )
//        }
    }


    fun checkAuth() {
        viewModelScope.launch {
            uiState = uiState.copy(
                isInProgress = true
            )
            if (!ownerValidateLoggedIn()) {
                ownerValidateTenant()
//                return@launch
            }

            studentValidateLoggedIn()

            Timber.d("checkAuth: $uiState");

            uiState = uiState.copy(
                isInProgress = false
            )
//            if (ownerValidateTenant()) {
//                return@launch
//            }


//            delay(timeMillis = 1000)


//      TODO      navigateToAuthTenant()
        }
    }

    private suspend fun ownerPreloadData() {

        val currentOfficeId = sharedOwnerRepository.getOfficeId()
        if (currentOfficeId != null) {

            sharedOwnerRepository.setSelectedOfficeId(currentOfficeId)
            return;
        }

        val officesResult = officesRepository.getPreloadedList(true)
        Timber.d("preloadData: 1: ")
        if (officesResult is DomainResult.Success) {
            Timber.d("preloadData: 2: ${officesResult.value}")
            sharedOwnerRepository.setOfficeSelected(officesResult.value.firstOrNull())
        }

    }

    private suspend fun ownerValidateTenant(): Boolean {

        val tenantId = authRepository.getTenantId()

        if (tenantId.isNullOrEmpty()) {
            return false;
        }
        val result = authRepository.validateTenant(tenantId)

        if (result is DomainResult.Success) {
            Timber.d("validateTenant: ${result.value}")
            uiState = uiState.copy(ownerIsValidTenant = true)
//      TODO      navigateToLogin()
            return true

        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
            authRepository.logout()
        }

        return false;

    }


    private suspend fun ownerValidateLoggedIn(): Boolean {
        if (authRepository.hasOwnerAccount()) {

            var subscriptionStats = ownerLoadSubscriptionStats()
            if (subscriptionStats != null && subscriptionStats.isActive()) {
                ownerPreloadData()
                uiState = uiState.copy(ownerHasSubscription = true)
//         TODO        navigateToHome()


            } else {
                uiState = uiState.copy(ownerLoggedIn = true)
//          TODO      navigateToSubscriptionPackages()
            }

            return true

        }
        authRepository.logout(role = DataConstants.Auth.ROLE_LIBRARY)
//        authRepository.logout()
        return false

    }


    private suspend fun ownerLoadSubscriptionStats(): ClientSubscriptionRM? {
        var result = subscriptionsRepository.clientSubscription()

        if (result is DomainResult.Success) {
            Timber.d("validateTenant: ${result.value}")
            sharedOwnerRepository.setCurrentClientSubscription(result.value)

            return result.value

        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return null
    }


    private suspend fun studentValidateLoggedIn(): Boolean {
        if (authRepository.hasStudentAccount()) {
            uiState = uiState.copy(studentLoggedIn = true)
            return true
        }

        authRepository.logout(role = DataConstants.Auth.ROLE_STUDENT)
        return false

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
