package com.parikshapro.library.ui.pages.splash

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.domain.parts.subscriptions.SubscriptionsRepository
import com.parikshapro.library.types.subscriptions.ClientSubscriptionRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerAuth
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerDashboard
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 *Created by Niraj on 03-01-2025
 */

data class SplashUiState(
    val state: Int = 0,
    val eventSnackbar: StateEventWithContent<String> = consumed(),

//    val search: String = "",


)

@HiltViewModel
class SplashViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,

    private var authRepository: AuthRepository,
    private val officesRepository: OfficesRepository,
    private val sharedOwnerRepository: SharedOwnerRepository,

    private val subscriptionsRepository: SubscriptionsRepository,
) : ViewModel() {

    var uiState by mutableStateOf(SplashUiState())
        private set


    fun checkAuth() {
        viewModelScope.launch {
            if (validateLoggedIn()) {
                return@launch
            }
            if (validateTenant()) {
                return@launch
            }

            delay(timeMillis = 1000)


            navigateToAuthTenant()
        }
    }
    /* ************************************************************************
                                 navigation
  */


    fun navigateToHome() {
        /*LocalNavigationState.dashboardNavigation.setStartDestination(
            NavDirectionsDashboard.Home.route)*/
        appNavigator.tryNavigateToOtherApp(
            route = null,
            startRoute = NavDirectionsOwnerDashboard.Home.route,
            appRoute = UiConstants.AppRoute.OWNER_DASHBOARD,
            popUpToRoute = NavDirectionsOwnerApp.Splash.route,
            inclusive = true
        )
    }

    private fun navigateToLogin() {
        appNavigator.tryNavigateToInApp(
            route = NavDirectionsOwnerAuth.Login.route,
            popUpToRoute = NavDirectionsOwnerApp.Splash.route,
            inclusive = true
        )
    }

    private fun navigateToAuthTenant() {

        appNavigator.tryNavigateToInApp(
            route = NavDirectionsOwnerAuth.Tenant.route,
            popUpToRoute = NavDirectionsOwnerApp.Splash.route,
            inclusive = true
        )

    }

    private fun navigateToSubscriptionPackages() {

        appNavigator.tryNavigateToInApp(
//            NavDirectionsApp.Dashboard.route,
            NavDirectionsOwnerApp.SubscriptionPackages.route,
            popUpToRoute = NavDirectionsOwnerApp.Splash.route,
            inclusive = true

        )
    }


    /*private fun navigateToHome() {

        appNavigator.tryNavigateToOtherApp(
            route = null,
            startRoute = NavDirectionsDashboard.TodayQuiz.route,
            appRoute = UiConstants.AppRoute.DASHBOARD,
            popUpToRoute = NavDirectionsApp.Splash.route,
            inclusive = true
        )
    }*/


    /* ******************************************************************
     *                              load
     */

    private suspend fun validateLoggedIn(): Boolean {
        if (authRepository.hasOwnerAccount()) {

            var subscriptionStats = loadSubscriptionStats()
            if(subscriptionStats!=null && subscriptionStats.isActive()){
                preloadData()
                navigateToHome()

            }else {
                navigateToSubscriptionPackages()
            }

            return true

        }
        authRepository.logout()
        return false

    }

    private suspend fun loadSubscriptionStats(): ClientSubscriptionRM? {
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

    private suspend fun preloadData() {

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

    private suspend fun validateTenant(): Boolean {

        val tenantId = authRepository.getTenantId()

        if (tenantId.isNullOrEmpty()) {
            return false;
        }
        val result = authRepository.validateTenant(tenantId)

        if (result is DomainResult.Success) {
            Timber.d("validateTenant: ${result.value}")
            navigateToLogin()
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


        /* var result =  authRepository.validateTenant("lib123")

         if (result is DomainResult.Success) {
             Timber.d("validateTenant: ${result.value}")

 //            formOtpState.value = formOtpState.value.copy(requestToken = result.value.token)
 //            return true
             *//*            var message = result.value.keywords.joinToString(separator = ", ")
                        bScanMessage.postValue(message)
                        navigateToResult(result.value.keywords.toTypedArray())
                        Log.d("ScanViewModel", "identify: ${result.value}")*//*
        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }*/
    }


    private suspend fun validateTenantTest() {
        var result = authRepository.validateTenant("lib123")

        if (result is DomainResult.Success) {
            Timber.d("validateTenant: ${result.value}")

//            formOtpState.value = formOtpState.value.copy(requestToken = result.value.token)
//            return true
            /*            var message = result.value.keywords.joinToString(separator = ", ")
                        bScanMessage.postValue(message)
                        navigateToResult(result.value.keywords.toTypedArray())
                        Log.d("ScanViewModel", "identify: ${result.value}")*/
        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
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