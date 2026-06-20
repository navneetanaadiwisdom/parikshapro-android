package com.parikshapro.library.ui.owner.pages.auth.tenant

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerAuth
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.pages.auth.tenant.forms.AuthTenantFormState
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 10/06/2025
 */

data class AuthTenantUiState(
    val state: Int = 0,

    val imagePick: Boolean = false,
    val isPicking: Boolean = false,
    val isInProgress: Boolean = false,
    val isOnboarding: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

)

@HiltViewModel
class AuthTenantViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,

    private var authRepository: AuthRepository,
) : ViewModel() {


    var uiState by mutableStateOf(AuthTenantUiState())
        private set

    var authTenantFormState = mutableStateOf(AuthTenantFormState())

    init {
        Timber.tag("gjkf").d("init AuthTenantViewModel $uiState")
        uiState = uiState.copy(state = 1)
        Timber.d("init AuthTenantViewModel  : : $uiState")
        observeFormChanges()

//        loadGamer()
    }

    init {
    }

    /* ************************************************************************
                                 navigation
  */

    private fun navigateToLogin() {
//        NavDirectionsAuth.
        appNavigator.tryNavigateToInApp(
            NavDirectionsOwnerAuth.Login.route,
//            popUpToRoute = NavDirectionsApp.Auth.route,
//            inclusive = true
        )
    }

    private fun navigateToSignup() {
//        NavDirectionsAuth.
        appNavigator.tryNavigateToInApp(
            NavDirectionsOwnerAuth.Signup.route,
            popUpToRoute = NavDirectionsOwnerApp.Auth.route,
            inclusive = true
        )
    }

    private fun navigateToHome() {

        // TODO NavDirectionsDashboard.Root.route
//        appNavigator.tryNavigateToOtherApp(
////            NavDirectionsApp.Dashboard.route,
//            route = null,
//            startRoute = NavDirectionsDashboard.TodayQuiz.route,
//            appRoute = UiConstants.AppRoute.DASHBOARD,
//            popUpToRoute = NavDirectionsApp.Auth.route,
//            inclusive = true,
//
//            )
    }


    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { authTenantFormState.value }
                .map { state ->
                    val valid = state.tenantId.isNotBlank() // && state.name.isNotBlank()
                    state.copy(isEnabled = valid)
                }
                .distinctUntilChanged()
                .collect { newState ->
                    authTenantFormState.value = newState
                }
        }
    }

    fun onBackPress() {
        appNavigator.tryNavigateBack<Any?>()
    }


    fun bSubmit(isForCreate: Boolean = false){
        submit(isForCreate)
    }


    private fun submit(isForCreate: Boolean = false){

        viewModelScope.launch {

            val tenantId = authTenantFormState.value.tenantId
            if(tenantId.isBlank()){
                return@launch
            }



            uiState = uiState.copy(isInProgress = true)

            var isSubmitted =  if(isForCreate) createTenant(tenantId) else validateTenant(tenantId)

            uiState = uiState.copy(isInProgress = false)
            if(isSubmitted){
                if(isForCreate){
                    navigateToSignup()
                }else {
                    navigateToLogin()
                }
            }


        }
    }


    /* ******************************************************
     *                                               Domain
     */

    private suspend fun validateTenant(tenantId: String): Boolean {
        var result =  authRepository.validateTenant(tenantId)

        if (result is DomainResult.Success) {
            Timber.d("validateTenant: ${result.value}")

            return true

        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return false
    }

    private suspend fun createTenant(tenantId: String): Boolean {
        var result =  authRepository.createTenant(tenantId.trimEnd())

        if (result is DomainResult.Success) {
            Timber.d("createTenant: ${result.value}")

            return true

        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return false
    }

    /*  *********************************************************
     *
     */

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }



}