package com.parikshapro.library.ui.pages.auth.login

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.nav.base.AppNavigator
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
                    val valid = state.email.isNotBlank() && TdInputValidators.isValidEmail(state.email)  && state.password.isNotBlank()
                    val emailError = if(state.email.isBlank() || TdInputValidators.isValidEmail(state.email))  null else "Invalid email format"
                    state.copy(isEnabled = valid,
                        emailError = emailError)
                }
                .distinctUntilChanged()
                .collect { newState ->
                    loginEditFormState.value = newState
                }
        }
    }

    fun onBackPress() {
        appNavigator.tryNavigateBack()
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