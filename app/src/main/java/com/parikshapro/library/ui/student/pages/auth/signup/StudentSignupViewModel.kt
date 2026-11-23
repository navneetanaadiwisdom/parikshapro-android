package com.parikshapro.library.ui.student.pages.auth.signup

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
import com.parikshapro.library.types.users.AuthGoogleUserRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.pages.auth.common.forms.AuthOtpVerifyFormState
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentAuth
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentDashboard
import com.parikshapro.library.ui.student.pages.auth.signup.forms.StudentSignupFormState
import com.parikshapro.library.ui.utilities.validators.TdInputValidators
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 20-06-2026
 */

data class StudentSignupUiState(
    val state: Int = 0,
    val isOtpVerifyActive: Boolean = false,
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class StudentSignupViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    private var authRepository: AuthRepository,
) : ViewModel() {

    var uiState by mutableStateOf(StudentSignupUiState())
        private set

    var signupEditFormState = mutableStateOf(StudentSignupFormState())
    var otpVerifyFormState = mutableStateOf(AuthOtpVerifyFormState())

    init {
        observeFormChanges()
    }

    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { signupEditFormState.value }
                .map { state ->
                    val isValid = state.isValid()
                    val emailError =
                        if (state.email.isBlank() || TdInputValidators.isValidEmail(state.email)) null else "Invalid email format"
                    state.copy(
                        isEnabled = isValid,
                        emailError = emailError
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
                    val isValid = state.isValid()
                    state.copy(
                        isEnabled = isValid,
                    )
                }
                .distinctUntilChanged()
                .collect { newState ->
                    otpVerifyFormState.value = newState
                }
        }
    }

    fun onBackPress() {
        appNavigator.tryNavigateBack<Any>()
    }

    fun navigateToLogin() {
        appNavigator.tryNavigateToInApp(
            NavDirectionsStudentAuth.Login.route,
            popUpToRoute = NavDirectionsStudentAuth.Signup.route,
            inclusive = true
        )
    }

    fun bSubmitSignup() {
        submitSignup()
    }

    fun bCancelOtp() {
        uiState = uiState.copy(isOtpVerifyActive = false)
        otpVerifyFormState.value = otpVerifyFormState.value.copy(otpCode = "")
    }

    fun bSubmitOtp() {
        submitOtp()
    }

    fun bResendCode() {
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
            val isSubmitted = signup(signupEditFormState.value.toDto())
            uiState = uiState.copy(isInProgress = false)
            if (isSubmitted) {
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
                navigateToHome()
            }
        }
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
            val isSubmitted =
                login(username = googleUser.email, password = googleUser.email, signInType)
            uiState = uiState.copy(isInProgress = false)
            if (isSubmitted) {
                navigateToHome()
            }
        }
    }

    fun getGoogleSignInIntent() = authRepository.getGoogleLegacySignInIntent()

    suspend fun handleGoogleSignInResult(data: Intent?) {
        val idToken = authRepository.handleGoogleLegacySignInResult(data)
        if (!idToken.isNullOrEmpty()) {
            loginWithGoogleIdToken(
                idToken,
                signInType = DataConstants.Authorization.SIGN_IN_TYPE_GOOGLE_LEGACY
            )
        }
    }

    suspend fun launchCredentialManager(context: Activity): GoogleCredentialSignInResult {
        return authRepository.launchGoogleCredentialManager(context)
    }

    private suspend fun googleLogin(idToken: String): AuthGoogleUserRM? {
        val result = authRepository.googleLogin(idToken, role = DataConstants.Auth.ROLE_STUDENT)
        if (result is DomainResult.Success) return result.value
        if (result is DomainResult.Failure) {
            result.throwable?.message?.let { triggerEventSnackbar(it) }
        }
        return null
    }

    private suspend fun login(
        username: String, password: String,
        signInType: Int = DataConstants.Authorization.SIGN_IN_TYPE_DEFAULT
    ): Boolean {
        val result = authRepository.login(
            username,
            password,
            signInType,
            role = DataConstants.Auth.ROLE_STUDENT
        )
        if (result is DomainResult.Success) return true
        if (result is DomainResult.Failure) {
            result.throwable?.message?.let { triggerEventSnackbar(it) }
        }
        return false
    }

    private suspend fun signup(dto: UserSignupDto): Boolean {
        val result = authRepository.signup(dto, role = DataConstants.Auth.ROLE_STUDENT)
        if (result is DomainResult.Success && result.value) return true
        if (result is DomainResult.Failure) {
            result.throwable?.message?.let { triggerEventSnackbar(it) }
        }
        return false
    }

    private suspend fun verifyOtp(otpCode: String): Boolean {
        val result = authRepository.signupUserActivateAndLogin(otpCode = otpCode, role = DataConstants.Auth.ROLE_STUDENT)
        if (result is DomainResult.Success) return true
        if (result is DomainResult.Failure) {
            result.throwable?.message?.let { triggerEventSnackbar(it) }
        }
        return false
    }

    private suspend fun resendCode(username: String): Boolean {
        val result = authRepository.signupResendCode(username, role = DataConstants.Auth.ROLE_STUDENT)
        if (result is DomainResult.Success) return true
        if (result is DomainResult.Failure) {
            result.throwable?.message?.let { triggerEventSnackbar(it) }
        }
        return false
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }
}
