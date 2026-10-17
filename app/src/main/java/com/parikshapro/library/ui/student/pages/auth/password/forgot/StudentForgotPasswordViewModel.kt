package com.parikshapro.library.ui.student.pages.auth.password.forgot

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.remote.api.parts.auth.dto.ResetPasswordDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentAuth
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentDashboard
import com.parikshapro.library.ui.student.pages.auth.password.forgot.forms.StudentForgotPasswordFormState
import com.parikshapro.library.ui.student.pages.auth.password.forgot.forms.StudentResetPasswordFormState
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
 * Created by Niraj on 20-06-2026
 */
data class StudentForgotPasswordUiState(
    val state: Int = 0,
    val isResetPasswordActive: Boolean = false,
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class StudentForgotPasswordViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    private var authRepository: AuthRepository,
) : ViewModel() {

    var uiState by mutableStateOf(StudentForgotPasswordUiState())
        private set

    var forgotPasswordFormState = mutableStateOf(StudentForgotPasswordFormState())

    var resetPasswordFormState = mutableStateOf(StudentResetPasswordFormState())

    init {
        Timber.tag("gjkf").d("init DetailViewModel $uiState")
        uiState = uiState.copy(state = 1)
        Timber.d("init DetailViewModel  : : $uiState")
        observeFormChanges()
    }

    fun navigateToLogin() {
        appNavigator.tryNavigateToInApp(
            NavDirectionsStudentAuth.Login.route,
            popUpToRoute = NavDirectionsStudentAuth.ForgotPassword.route,
            inclusive = true
        )
    }

    private fun navigateToHome() {
        appNavigator.tryNavigateToOtherApp(
            route = null,
            startRoute = NavDirectionsStudentDashboard.Home.route,
            appRoute = UiConstants.AppRoute.STUDENT_DASHBOARD,
            popUpToRoute = NavDirectionsApp.Launcher.route,
            inclusive = true,
        )
    }

    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { forgotPasswordFormState.value }
                .map { state ->
                    val isValid = state.isValid()
                    state.copy(
                        isEnabled = isValid,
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
                    val isValid = state.isValid()
                    state.copy(
                        isEnabled = isValid,
                    )
                }
                .distinctUntilChanged()
                .collect { newState ->
                    resetPasswordFormState.value = newState
                }
        }
    }

    fun loadStates() {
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

    fun bSubmitResetPassword() {
        submitResetPassword()
    }

    fun bResendCode() {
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
            val isSubmitted = forgotPassword(forgotPasswordFormState.value.username)
            uiState = uiState.copy(isInProgress = false)
            if (isSubmitted) {
                activateOtpVerify()
            }
        }
    }

    private fun submitResetPassword() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val isSubmitted = resetPassword(
                resetPasswordFormState.value.toDto(forgotPasswordFormState.value.username)
            )
            uiState = uiState.copy(isInProgress = false)
            if (isSubmitted) {
                navigateToHome()
            }
        }
    }

    /* ******************************************************
    *                                               Domain
    */

    private suspend fun forgotPassword(username: String): Boolean {
        val result = authRepository.forgotPasswordStudent(username)

        if (result is DomainResult.Success && result.value) {
            return true
        } else {
            if (result is DomainResult.Failure) {
                result.throwable?.printStackTrace()
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return false
    }

    private suspend fun resetPassword(dto: ResetPasswordDto): Boolean {
        val result = authRepository.resetPasswordStudent(dto)

        if (result is DomainResult.Success) {
            return true
        } else {
            if (result is DomainResult.Failure) {
                result.throwable?.printStackTrace()
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return false
    }

    private suspend fun resendCode(username: String): Boolean {
        val result = authRepository.forgotPasswordResendCodeStudent(username)

        if (result is DomainResult.Success) {
            triggerEventSnackbar("Verification code resent successfully")
            return true
        } else {
            if (result is DomainResult.Failure) {
                result.throwable?.printStackTrace()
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
