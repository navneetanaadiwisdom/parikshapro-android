package com.parikshapro.library.ui.owner.pages.auth.password.changev2

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.users.UsersRepository
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.pages.auth.password.change.forms.AuthChangePasswordFormState
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 04-03-2025
 */

data class AuthChangePasswordV2UiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val showOtpDialog: Boolean = false,
    val otpCode: String = "",
    val isOtpVerifying: Boolean = false,
    val isOtpRequesting: Boolean = false
)

@HiltViewModel
class AuthChangePasswordV2ViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    val usersRepository: UsersRepository,
    private val preferenceStorage: PreferenceStorage
) : ViewModel() {

    var uiState by mutableStateOf(AuthChangePasswordV2UiState())
        private set

    var changePasswordFormState = mutableStateOf(AuthChangePasswordFormState())

    init {
        observeFormChanges()
    }

    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { changePasswordFormState.value }
                .map { state ->
                    state.copy(isEnabled = state.isValid())
                }
                .distinctUntilChanged()
                .collect { newState ->
                    changePasswordFormState.value = newState
                }
        }
    }

    fun onBackPress() {
        appNavigator.tryNavigateBack<Any>()
    }

    fun bSubmit() {
        requestOtp()
    }

    private fun requestOtp() {
        viewModelScope.launch {
            val username = preferenceStorage.ownerUsername.first()
            if (username == null) {
                triggerEventSnackbar("Username not found")
                return@launch
            }

            uiState = uiState.copy(isInProgress = true, isOtpRequesting = true)
            val result = usersRepository.sendOtpForPasswordChange(
                username,
                changePasswordFormState.value.passwordOld
            )
            uiState = uiState.copy(isInProgress = false, isOtpRequesting = false)

            if (result is DomainResult.Success && result.value) {
                uiState = uiState.copy(showOtpDialog = true)
            } else if (result is DomainResult.Failure) {
                triggerEventSnackbar(result.throwable?.message ?: "Failed to request OTP")
            }
        }
    }

    fun onOtpCodeChange(otp: String) {
        uiState = uiState.copy(otpCode = otp)
    }

    fun dismissOtpDialog() {
        uiState = uiState.copy(showOtpDialog = false, otpCode = "")
    }

    fun verifyOtpAndSubmit() {
        submitChangePassword()
    }

    private fun submitChangePassword() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true, isOtpVerifying = true)
            val dto = changePasswordFormState.value.toDto()
            val result = usersRepository.changePassword(dto)
            uiState = uiState.copy(isInProgress = false, isOtpVerifying = false)

            if (result is DomainResult.Success && result.value) {
                uiState = uiState.copy(showOtpDialog = false)
                appNavigator.tryNavigateBack<Any>()
            } else if (result is DomainResult.Failure) {
                triggerEventSnackbar(result.throwable?.message ?: "Failed to change password")
            }
        }
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }
}
