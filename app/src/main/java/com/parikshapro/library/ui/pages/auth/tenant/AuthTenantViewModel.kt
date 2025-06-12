package com.parikshapro.library.ui.pages.auth.tenant

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.auth.tenant.form.AuthTenantFormState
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
 * Created by Niraj on 10/06/2025
 */

data class AuthTenantUiState(
    val state: Int = 0,

    val imagePick: Boolean = false,
    val isPicking: Boolean = false,
    val isInProgress: Boolean = false,
    val isOnboarding: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

)

@HiltViewModel
class AuthTenantViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
) : ViewModel() {


    var uiState by mutableStateOf(AuthTenantUiState())
        private set

    var profileEditFormState = mutableStateOf(AuthTenantFormState())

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
            snapshotFlow { profileEditFormState.value }
                .map { state ->
                    val valid = state.tenantId.isNotBlank() // && state.name.isNotBlank()
                    state.copy(isEnabled = valid)
                }
                .distinctUntilChanged()
                .collect { newState ->
                    profileEditFormState.value = newState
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