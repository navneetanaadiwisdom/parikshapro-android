package com.parikshapro.library.ui.pages.auth.login

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.domain.parts.subscriptions.SubscriptionsRepository
import com.parikshapro.library.providers.google.GoogleCredentialSignInResult
import com.parikshapro.library.providers.google.GoogleSignInLegacy
import com.parikshapro.library.providers.google.GoogleSignInProvider
import com.parikshapro.library.types.subscriptions.ClientSubscriptionRM
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.types.users.AuthGoogleUserRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.auth.NavDirectionsAuth
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.nav.dashboard.NavDirectionsDashboard
import com.parikshapro.library.ui.pages.auth.login.form.AuthLoginFormState
import com.parikshapro.library.ui.utilities.validators.TdInputValidators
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
 * Created by Niraj on 12/06/2025
 */

data class AuthLoginUiState(
    val state: Int = 0,

    val tenant: TenantRM? = null,
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

)

@HiltViewModel
class AuthLoginViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    private var authRepository: AuthRepository,
    private val subscriptionsRepository: SubscriptionsRepository,
    private val sharedRepository: SharedRepository,
) : ViewModel() {


    var uiState by mutableStateOf(AuthLoginUiState())
        private set

    var loginEditFormState = mutableStateOf(AuthLoginFormState())

    init {
        Timber.tag("gjkf").d("init DetailViewModel $uiState")
        uiState = uiState.copy(state = 1)
        Timber.d("init DetailViewModel  : : $uiState")
        observeFormChanges()


//        loadGamer()
    }

    init {
    }

    fun navigateToForgotPassword() {
        appNavigator.tryNavigateToInApp(
            NavDirectionsAuth.ForgotPassword.route,
            popUpToRoute = NavDirectionsAuth.Login.route,
            inclusive = true
        )
    }


    fun navigateToSignup() {
        appNavigator.tryNavigateToInApp(
            NavDirectionsAuth.Signup.route,
            popUpToRoute = NavDirectionsAuth.Login.route,
            inclusive = true
        )
    }

    private fun navigateToHome() {

        // TODO NavDirectionsDashboard.Root.route
        appNavigator.tryNavigateToOtherApp(
//            NavDirectionsApp.Dashboard.route,
            route = null,
            startRoute = NavDirectionsDashboard.Home.route,
            appRoute = UiConstants.AppRoute.DASHBOARD,
            popUpToRoute = NavDirectionsApp.Auth.route,
            inclusive = true,

            )
    }

    private fun navigateToSubscriptionPackages() {

        appNavigator.tryNavigateToInApp(
//            NavDirectionsApp.Dashboard.route,
            NavDirectionsApp.SubscriptionPackages.route,
            popUpToRoute = NavDirectionsApp.Auth.route,
            inclusive = true

        )
    }


    private fun observeFormChanges() {
        viewModelScope.launch {
//            snapshotFlow { loginEditFormState.value }
//                .map { state ->
//                    val valid = state.email.isNotBlank()  && state.password.isNotBlank()
//                    state.copy(isEnabled = valid)
//                }
//                .distinctUntilChanged()
//                .collect { newState ->
//                    loginEditFormState.value = newState
//                }

            snapshotFlow { loginEditFormState.value }
                .map { state ->
                    val valid =
                        state.username.isNotBlank() && state.password.isNotBlank()
//                    val usernameError =
//                        if (state.username.isNotBlank()) null else "Invalid format"


//                    val valid =
//                        state.email.isNotBlank() && TdInputValidators.isValidEmail(state.email) && state.password.isNotBlank()
//                    val emailError =
//                        if (state.email.isBlank() || TdInputValidators.isValidEmail(state.email)) null else "Invalid email format"
                    state.copy(
                        isEnabled = valid,
//                        usernameError = usernameError
                    )
                }
                .distinctUntilChanged()
                .collect { newState ->
                    loginEditFormState.value = newState
                }
        }
    }

    fun loadStates() {
        uiState = uiState.copy(tenant = authRepository.mTenant)
    }

    fun onBackPress() {
        appNavigator.tryNavigateBack<Any>()
    }

    fun bSubmit() {

        submit()
    }

    private fun submit() {

        viewModelScope.launch {

            val username = loginEditFormState.value.username
            val password = loginEditFormState.value.password
            if (username.isBlank() || password.isBlank()) {
                return@launch
            }



            uiState = uiState.copy(isInProgress = true)

            var isSubmitted = login(username, password)

            if (!isSubmitted) {

                uiState = uiState.copy(isInProgress = false)
                return@launch
            }
            val subscriptionStats = loadSubscriptionStats()



            if (subscriptionStats?.isActive() == true) {

//                    navigateToSignup()
                navigateToHome()
            } else {
                navigateToSubscriptionPackages()
            }


        }
    }

    /* **************************************************************************************
     *                                         google
     */

    fun loginWithGoogleIdToken(
        idToken: String,
        signInType: Int = DataConstants.Authorization.SIGN_IN_TYPE_GOOGLE_CREDENTIAL
    ) {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val googleUser = googleLogin(idToken)
            if (googleUser == null) {
                uiState = uiState.copy(isInProgress = false)
                return@launch
            }
            var isSubmitted =
                login(username = googleUser.email, password = googleUser.email, signInType)
            var subscriptionStats = loadSubscriptionStats()
            uiState = uiState.copy(isInProgress = false)
            if (isSubmitted) {

                if (subscriptionStats?.isActive() == true) {

//                    navigateToSignup()
                    navigateToHome()
                } else {
                    navigateToSubscriptionPackages()
                }

            }
        }
    }

    fun getGoogleSignInIntent() = authRepository.getGoogleLegacySignInIntent()


    suspend fun handleGoogleSignInResult(data: Intent?) {
        val idToken = authRepository.handleGoogleLegacySignInResult(data)
        if (!idToken.isNullOrEmpty()) {
            // send to server
            Timber.d("Signed in!")
            loginWithGoogleIdToken(
                idToken,
                signInType = DataConstants.Authorization.SIGN_IN_TYPE_GOOGLE_LEGACY
            )
//            uiState = uiState.copy(message = "Signed in!")
        } else {
            Timber.d("Google sign-in failed")
//            uiState = uiState.copy(error = "Google sign-in failed")
        }
    }

    suspend fun launchCredentialManager(context: Activity): GoogleCredentialSignInResult {
//        viewModelScope.launch {
        return authRepository.launchGoogleCredentialManager(context)
//        }

    }

    /* *************************************************************************************
    *                                               Domain
    */


    private suspend fun googleLogin(idToken: String): AuthGoogleUserRM? {
        var result = authRepository.googleLogin(idToken)

        if (result is DomainResult.Success) {
            Timber.d("validateTenant: ${result.value}")

            return result.value;

        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return null
    }


    private suspend fun login(
        username: String, password: String,
        signInType: Int = DataConstants.Authorization.SIGN_IN_TYPE_DEFAULT
    ): Boolean {
        var result = authRepository.login(username, password, signInType)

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

    private suspend fun loadSubscriptionStats(): ClientSubscriptionRM? {
        var result = subscriptionsRepository.clientSubscription()

        if (result is DomainResult.Success) {
            Timber.d("validateTenant: ${result.value}")
            sharedRepository.setCurrentClientSubscription(result.value)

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