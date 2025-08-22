package com.parikshapro.library.ui.pages.auth.password.forget

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.remote.api.parts.auth.dto.ResetPasswordDto
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserSignupDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.auth.NavDirectionsAuth
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.nav.dashboard.NavDirectionsDashboard
import com.parikshapro.library.ui.pages.auth.password.forget.forms.AuthForgotPasswordFormState
import com.parikshapro.library.ui.pages.auth.password.forget.forms.AuthResetPasswordFormState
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
 * Created by Niraj on 22-08-2025
 */

data class AuthForgotPasswordUiState(
    val state: Int = 0,
    val isResetPasswordActive: Boolean = false,
    val tenant: TenantRM? = null,

    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

)
@HiltViewModel
class AuthForgotPasswordViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    private var authRepository: AuthRepository,
) : ViewModel() {


    var uiState by mutableStateOf(AuthForgotPasswordUiState())
        private set

    var forgotPasswordFormState = mutableStateOf(AuthForgotPasswordFormState())

    var resetPasswordFormState = mutableStateOf(AuthResetPasswordFormState())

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
            NavDirectionsAuth.Login.route,
            popUpToRoute = NavDirectionsApp.Auth.route,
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


    private fun observeFormChanges() {
        viewModelScope.launch {

            snapshotFlow { forgotPasswordFormState.value }
                .map { state ->

                    val isValid =
                        state.isValid()
//                    val valid =
//                        state.email.isNotBlank() && TdInputValidators.isValidEmail(state.email) && state.username.isNotBlank() && state.password.isNotBlank()
//                    val usernameError =
//                        if (state.username.isNotBlank()) null else "Invalid format"


//                    val valid =
//                        state.email.isNotBlank() && TdInputValidators.isValidEmail(state.email) && state.password.isNotBlank()
//                    val emailError =
//                        if (state.email.isBlank() || TdInputValidators.isValidEmail(state.email)) null else "Invalid email format"
                    state.copy(
                        isEnabled = isValid,
//                        emailError = emailError
//                        usernameError = usernameError
                    )
                }
                .distinctUntilChanged()
                .collect { newState ->
                    forgotPasswordFormState.value = newState
                }
        }

        viewModelScope.launch {
            snapshotFlow { resetPasswordFormState.value }
                .map { state ->
                    val isValid =
                        state.isValid()
                    state.copy(
                        isEnabled = isValid ,
                    )


                }
                .distinctUntilChanged()
                .collect { newState ->
                    resetPasswordFormState.value = newState
                }
        }
    }

    fun loadStates() {
        uiState = uiState.copy(tenant = authRepository.mTenant)
    }

    fun onBackPress() {
        appNavigator.tryNavigateBack<Any>()
    }

    fun bSubmitForgotPassword() {

        submitForgotPassword()
    }

    fun bCancelResetPassword() {
        viewModelScope.launch {


            uiState = uiState.copy(isResetPasswordActive = false)
            resetPasswordFormState.value = resetPasswordFormState.value.copy(otpCode = "")

        }
    }

//    fun bOtpDoneIfSubmit() {
//
//        if(resetPasswordFormState.)
//
//        submitResetPassword()
//    }

    fun bSubmitResetPassword() {

        submitResetPassword()
    }

    fun bResendCode(){

        viewModelScope.launch {

            val username = forgotPasswordFormState.value.username
            uiState = uiState.copy(isInProgress = true)
            resendCode(username)
            uiState = uiState.copy(isInProgress = false)

        }
    }

    private fun activateOtpVerify() {


        uiState = uiState.copy(isResetPasswordActive = true)
    }

    private fun submitForgotPassword() {

        viewModelScope.launch {


            uiState = uiState.copy(isInProgress = true)

            var isSubmitted = forgotPassword(forgotPasswordFormState.value.username)

            uiState = uiState.copy(isInProgress = false)
            if (isSubmitted) {

//                    navigateToSignup()
//                navigateToHome()
                activateOtpVerify()

            }


        }
    }

    private fun submitResetPassword() {
        viewModelScope.launch {


            uiState = uiState.copy(isInProgress = true)

            val isSubmitted = resetPassword(resetPasswordFormState.value.toDto(forgotPasswordFormState.value.username))

            uiState = uiState.copy(isInProgress = false)
            if (isSubmitted) {

//                    navigateToSignup()
                navigateToHome()
//                activateOtpVerify()

            }


        }
    }




    /* ******************************************************
    *                                               Domain
    */

    private suspend fun forgotPassword(username: String): Boolean {
        var result = authRepository.forgotPassword(username)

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

    private suspend fun resetPassword(dto: ResetPasswordDto): Boolean {
        var result = authRepository.resetPassword(dto)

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
        var result = authRepository.forgotPasswordResendCode(username)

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