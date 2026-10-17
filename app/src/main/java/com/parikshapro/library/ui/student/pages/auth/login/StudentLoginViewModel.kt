package com.parikshapro.library.ui.student.pages.auth.login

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
import com.parikshapro.library.providers.google.GoogleCredentialSignInResult
import com.parikshapro.library.types.users.AuthGoogleUserRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentAuth
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentDashboard
import com.parikshapro.library.ui.student.pages.auth.login.forms.StudentLoginFormState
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

data class StudentLoginUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class StudentLoginViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    private var authRepository: AuthRepository,
) : ViewModel() {

    var uiState by mutableStateOf(StudentLoginUiState())
        private set

    var loginEditFormState = mutableStateOf(StudentLoginFormState())

    init {
        uiState = uiState.copy(state = 1)
        observeFormChanges()
    }

    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { loginEditFormState.value }
                .map { state ->
                    val valid = state.isValid()
                    state.copy(
                        isEnabled = valid
                    )
                }
                .distinctUntilChanged()
                .collect { newState ->
                    loginEditFormState.value = newState
                }
        }
    }

    fun onBackPress() {
        appNavigator.tryNavigateBack<Any>()
    }

    fun navigateToSignup() {
        appNavigator.tryNavigateToInApp(
            NavDirectionsStudentAuth.Signup.route,
            popUpToRoute = NavDirectionsStudentAuth.Login.route,
            inclusive = true
        )
    }

    fun navigateToForgotPassword() {
        appNavigator.tryNavigateToInApp(NavDirectionsStudentAuth.ForgotPassword.route)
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
            val isSubmitted = login(username, password)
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
            val isSubmitted = login(username = googleUser.email, password = googleUser.email, signInType)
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
        } else {
            Timber.d("Google sign-in failed")
        }
    }

    suspend fun launchCredentialManager(context: Activity): GoogleCredentialSignInResult {
        return authRepository.launchGoogleCredentialManager(context)
    }

    /* *************************************************************************************
    *                                               Domain
    */

    private suspend fun googleLogin(idToken: String): AuthGoogleUserRM? {
        val result = authRepository.googleLogin(idToken, role = DataConstants.Auth.ROLE_STUDENT)
        if (result is DomainResult.Success) {
            return result.value
        } else if (result is DomainResult.Failure) {
            result.throwable?.message?.let { triggerEventSnackbar(it) }
        }
        return null
    }

    private suspend fun login(
        username: String, password: String,
        signInType: Int = DataConstants.Authorization.SIGN_IN_TYPE_DEFAULT
    ): Boolean {
        val result = authRepository.login(username, password, signInType, role = DataConstants.Auth.ROLE_STUDENT)
        if (result is DomainResult.Success) {
            return true
        } else if (result is DomainResult.Failure) {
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
