package com.parikshapro.library.ui.pagesv2.splash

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
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 28-09-2026
 */

data class SplashV2UiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
)

@HiltViewModel
class SplashV2ViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val authRepository: AuthRepository,
    private val officesRepository: OfficesRepository,
    private val sharedOwnerRepository: SharedOwnerRepository,
    private val subscriptionsRepository: SubscriptionsRepository,
) : ViewModel() {

    var uiState by mutableStateOf(SplashV2UiState())
        private set

    fun checkAuth() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            if (!ownerValidateLoggedIn()) {
                ownerValidateTenant()
            }

            studentValidateLoggedIn()

            uiState = uiState.copy(isInProgress = false)

            delay(1000)

            navigateToLauncher()
        }
    }

    /* ************************************************************************
     *                            Navigation
     */

    private fun navigateToLauncher() {
        appNavigator.tryNavigateToInApp(
            route = NavDirectionsApp.Launcher.route,
            popUpToRoute = NavDirectionsApp.SplashV2.route,
            inclusive = true,
        )
    }

    /* ********************************************************************
     *                              Domain
     */

    private suspend fun ownerValidateLoggedIn(): Boolean {
        if (authRepository.hasOwnerAccount()) {
            val subscriptionStats = ownerLoadSubscriptionStats()
            if (subscriptionStats != null && subscriptionStats.isActive()) {
                ownerPreloadData()
            }
            return true
        }
        authRepository.logout(role = DataConstants.Auth.ROLE_LIBRARY)
        return false
    }

    private suspend fun ownerLoadSubscriptionStats(): ClientSubscriptionRM? {
        val result = subscriptionsRepository.clientSubscription()
        if (result is DomainResult.Success) {
            Timber.d("ownerLoadSubscriptionStats: ${result.value}")
            sharedOwnerRepository.setCurrentClientSubscription(result.value)
            return result.value
        } else if (result is DomainResult.Failure) {
            result.throwable?.printStackTrace()
            result.throwable?.message?.let { triggerEventSnackbar(it) }
        }
        return null
    }

    private suspend fun ownerPreloadData() {
        val currentOfficeId = sharedOwnerRepository.getOfficeId()
        if (currentOfficeId != null) {
            sharedOwnerRepository.setSelectedOfficeId(currentOfficeId)
            return
        }

        val officesResult = officesRepository.getPreloadedList(true)
        if (officesResult is DomainResult.Success) {
            Timber.d("ownerPreloadData: ${officesResult.value}")
            sharedOwnerRepository.setOfficeSelected(officesResult.value.firstOrNull())
        }
    }

    private suspend fun ownerValidateTenant(): Boolean {
        val tenantId = authRepository.getTenantId()
        if (tenantId.isNullOrEmpty()) {
            return false
        }
        val result = authRepository.validateTenant(tenantId)
        if (result is DomainResult.Success) {
            Timber.d("ownerValidateTenant: ${result.value}")
            return true
        } else if (result is DomainResult.Failure) {
            result.throwable?.printStackTrace()
            result.throwable?.message?.let { triggerEventSnackbar(it) }
            authRepository.logout()
        }
        return false
    }

    private suspend fun studentValidateLoggedIn(): Boolean {
        if (authRepository.hasStudentAccount()) {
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
