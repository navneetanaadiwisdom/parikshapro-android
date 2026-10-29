package com.parikshapro.library.ui.student.pages.auth.password.change

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.users.STUsersRepository
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.student.pages.auth.password.change.forms.StudentChangePasswordFormState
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
 * Created by Niraj on 17-10-2026
 */

data class StudentChangePasswordUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class StudentChangePasswordViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    private val usersRepository: STUsersRepository,
) : ViewModel() {

    var uiState by mutableStateOf(StudentChangePasswordUiState())
        private set

    var changePasswordFormState = mutableStateOf(StudentChangePasswordFormState())

    init {
        Timber.d("init StudentChangePasswordViewModel $uiState")
        uiState = uiState.copy(state = 1)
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

    fun loadStates() {
        // Reserved for any state loading if needed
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
            val isSubmitted = changePassword(
                oldPassword = changePasswordFormState.value.passwordOld,
                newPassword = changePasswordFormState.value.passwordNew
            )
            uiState = uiState.copy(isInProgress = false)
            if (isSubmitted) {
                appNavigator.tryNavigateBack<Any>()
            }
        }
    }

    /* ******************************************************
     *                                               Domain
     */

    private suspend fun changePassword(oldPassword: String, newPassword: String): Boolean {
        val result = usersRepository.changePassword(oldPassword, newPassword)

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

    /* ******************************************************
     *
     */

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }
}
