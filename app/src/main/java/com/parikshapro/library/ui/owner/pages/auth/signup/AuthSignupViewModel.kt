package com.parikshapro.library.ui.owner.pages.auth.signup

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
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserSignupDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.providers.google.GoogleCredentialSignInResult
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.types.users.AuthGoogleUserRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerAuth
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerDashboard
import com.parikshapro.library.ui.owner.pages.auth.common.forms.AuthOtpVerifyFormState
import com.parikshapro.library.ui.owner.pages.auth.signup.forms.AuthSignupFormState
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
 * Created by Niraj on 06-08-2025
 */


data class AuthSignupUiState(
    val state: Int = 0,
    val isOtpVerifyActive: Boolean = false,
    val tenant: TenantRM? = null,
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

)

@HiltViewModel
class AuthSignupViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    private var authRepository: AuthRepository,
) : ViewModel() {


    var uiState by mutableStateOf(AuthSignupUiState())
        private set

    var signupEditFormState = mutableStateOf(AuthSignupFormState())

    var otpVerifyFormState = mutableStateOf(AuthOtpVerifyFormState())

    init {
        Timber.tag("gjkf").d("init DetailViewModel $uiState")
        uiState = uiState.copy(state = 1)
        Timber.d("init DetailViewModel  : : $uiState")
        observeFormChanges()


//        loadGamer()
    }

    init {
    }
    fun navigateToLogin() {
        appNavigator.tryNavigateToInApp(
            NavDirectionsOwnerAuth.Login.route,
            popUpToRoute = NavDirectionsOwnerAuth.Signup.route,
            inclusive = true
        )
    }

    private fun navigateToHome() {

        // TODO NavDirectionsDashboard.Root.route
        appNavigator.tryNavigateToOtherApp(
//            NavDirectionsApp.Dashboard.route,
            route = null,
            startRoute = NavDirectionsOwnerDashboard.Home.route,
            appRoute = UiConstants.AppRoute.OWNER_DASHBOARD,
            popUpToRoute = NavDirectionsOwnerApp.Auth.route,
            inclusive = true,

            )
    }


    private fun observeFormChanges() {
        viewModelScope.launch {

            snapshotFlow { signupEditFormState.value }
                .map { state ->

                    val isValid =
                        state.isValid()
//                    val valid =
//                        state.email.isNotBlank() && TdInputValidators.isValidEmail(state.email) && state.username.isNotBlank() && state.password.isNotBlank()
//                    val usernameError =
//                        if (state.username.isNotBlank()) null else "Invalid format"


//                    val valid =
//                        state.email.isNotBlank() && TdInputValidators.isValidEmail(state.email) && state.password.isNotBlank()
                    val emailError =
                        if (state.email.isBlank() || TdInputValidators.isValidEmail(state.email)) null else "Invalid email format"
                    state.copy(
                        isEnabled = isValid,
                        emailError = emailError
//                        usernameError = usernameError
                    )
                }
                .distinctUntilChanged()
                .collect { newState ->
                    signupEditFormState.value = newState
                }
        }

        viewModelScope.launch {
            snapshotFlow { otpVerifyFormState.value }
                .map { state ->
                    val isValid =
                        state.isValid()
                    state.copy(
                        isEnabled = isValid ,
                    )


                }
                .distinctUntilChanged()
                .collect { newState ->
                    otpVerifyFormState.value = newState
                }
        }
    }

    fun loadStates() {
        uiState = uiState.copy(tenant = authRepository.mTenant)
    }

    fun onBackPress() {
        appNavigator.tryNavigateBack<Any>()
    }

    fun bSubmitSignup() {

        submitSignup()
    }

    fun bCancelOtp() {
        viewModelScope.launch {


            uiState = uiState.copy(isOtpVerifyActive = false)
            otpVerifyFormState.value = otpVerifyFormState.value.copy(otpCode = "")

        }
    }

    fun bSubmitOtp() {

        submitOtp()
    }

    fun bResendCode(){

        viewModelScope.launch {

            val username = signupEditFormState.value.username
            uiState = uiState.copy(isInProgress = true)
            resendCode(username)
            uiState = uiState.copy(isInProgress = false)

        }
    }

    private fun activateOtpVerify() {


        uiState = uiState.copy(isOtpVerifyActive = true)
    }

    private fun submitSignup() {

        viewModelScope.launch {


            uiState = uiState.copy(isInProgress = true)

            var isSubmitted = signup(signupEditFormState.value.toDto())

            uiState = uiState.copy(isInProgress = false)
            if (isSubmitted) {

//                    navigateToSignup()
//                navigateToHome()
                activateOtpVerify()

            }


        }
    }

    private fun submitOtp() {
        viewModelScope.launch {


            uiState = uiState.copy(isInProgress = true)

            val isSubmitted = verifyOtp(otpVerifyFormState.value.otpCode)

            uiState = uiState.copy(isInProgress = false)
            if (isSubmitted) {

//                    navigateToSignup()
                navigateToHome()
//                activateOtpVerify()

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
            var isSubmitted =  login(username = googleUser.email, password = googleUser.email, signInType)
//            var subscriptionStats = loadSubscriptionStats()
            uiState = uiState.copy(isInProgress = false)
            if (isSubmitted) {
                navigateToHome()
                /*if (subscriptionStats?.isActive() == true) {

//                    navigateToSignup()
                    navigateToHome()
                } else {
                    navigateToSubscriptionPackages()
                }*/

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

    /* ******************************************************
    *                                               Domain
    */

    private suspend fun googleLogin(idToken: String): AuthGoogleUserRM? {
        var result = authRepository.googleLogin(idToken, role = DataConstants.Auth.ROLE_LIBRARY)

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

    private suspend fun signup(dto: UserSignupDto): Boolean {
        var result = authRepository.signup(dto, role = DataConstants.Auth.ROLE_LIBRARY)

        if (result is DomainResult.Success && result.value) {
//            Timber.d("validateTenant: ${result.value}")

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

    private suspend fun verifyOtp(otpCode: String): Boolean {
        var result = authRepository.signupUserActivateAndLogin(otpCode = otpCode, role = DataConstants.Auth.ROLE_LIBRARY)

        if (result is DomainResult.Success) {
//            Timber.d("validateTenant: ${result.value}")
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


    private suspend fun resendCode(username: String): Boolean {
        var result = authRepository.signupResendCode(username, role = DataConstants.Auth.ROLE_LIBRARY)

        if (result is DomainResult.Success) {
//            Timber.d("validateTenant: ${result.value}")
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