package com.parikshapro.library.ui.pages.auth.password.change

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.remote.api.parts.auth.dto.ChangePasswordDto
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserSignupDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.domain.parts.users.UsersRepository
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.auth.NavDirectionsAuth
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.nav.dashboard.NavDirectionsDashboard
import com.parikshapro.library.ui.pages.auth.common.forms.AuthOtpVerifyFormState
import com.parikshapro.library.ui.pages.auth.password.change.form.AuthChangePasswordFormState
import com.parikshapro.library.ui.pages.auth.signup.form.AuthSignupFormState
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

data class AuthChangePasswordUiState(
    val state: Int = 0,
//    val tenant: TenantRM? = null,
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

)


@HiltViewModel
class AuthChangePasswordViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
//    private var authRepository: AuthRepository,
    val usersRepository: UsersRepository,
) : ViewModel() {


    var uiState by mutableStateOf(AuthChangePasswordUiState())
        private set

    var changePasswordFormState = mutableStateOf(AuthChangePasswordFormState())


    init {
        Timber.tag("gjkf").d("init DetailViewModel $uiState")
        uiState = uiState.copy(state = 1)
        Timber.d("init DetailViewModel  : : $uiState")
        observeFormChanges()


//        loadGamer()
    }



    private fun navigateBack() {

        appNavigator.tryNavigateBack<Any>(
//            result = getResultArgs(),
//            resultKey = StudentEditResultArg.RESULT_KEY
        )
    }


    private fun observeFormChanges() {
        viewModelScope.launch {

            snapshotFlow { changePasswordFormState.value }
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
                    changePasswordFormState.value = newState
                }
        }


    }

    fun loadStates() {
//        uiState = uiState.copy(tenant = authRepository.mTenant)
    }

    fun onBackPress() {
        appNavigator.tryNavigateBack<Any>()
    }

    fun bSubmit() {

        submit()
    }


    private fun submit() {

        viewModelScope.launch {


            uiState = uiState.copy(isInProgress = true)

            var isSubmitted = changePassword(changePasswordFormState.value.toDto())

            uiState = uiState.copy(isInProgress = false)
            if (isSubmitted) {

                navigateBack()

//                    navigateToSignup()
//                navigateToHome()
//                activateOtpVerify()

            }


        }
    }



    /* ******************************************************
    *                                               Domain
    */

    private suspend fun changePassword(dto: ChangePasswordDto): Boolean {
        var result = usersRepository.changePassword(dto)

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

   /* private suspend fun verifyOtp(otpCode: String): Boolean {
        var result = authRepository.userActivateAndLogin(otpCode)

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
    }*/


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