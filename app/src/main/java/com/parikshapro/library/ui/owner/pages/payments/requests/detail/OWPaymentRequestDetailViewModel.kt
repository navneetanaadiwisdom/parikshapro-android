package com.parikshapro.library.ui.owner.pages.payments.requests.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.payments.OWPaymentRequestRepository
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.utils.getNonBlankOrNullString
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 21-09-2026
 */
data class OWPaymentRequestDetailUiState(
    val isLoading: Boolean = false,
    val request: OWPaymentRequestRM? = null,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class OWPaymentRequestDetailViewModel @Inject constructor(
    private val repository: OWPaymentRequestRepository,
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    var uiState by mutableStateOf(OWPaymentRequestDetailUiState())
        private set

    init {
        val id = savedStateHandle.getNonBlankOrNullString("id")?.toIntOrNull()
        val kind = savedStateHandle.getNonBlankOrNullString("kind")
        if (id != null) {
            fetchRequest(id, kind)
        }
    }

    private fun fetchRequest(id: Int, kind: String?) {
        uiState = uiState.copy(isLoading = true)
        viewModelScope.launch {
            val result = repository.getRequestById(id, kind)
            if (result is DomainResult.Success) {
                uiState = uiState.copy(
                    isLoading = false,
                    request = result.value
                )
            } else if (result is DomainResult.Failure) {
                uiState = uiState.copy(
                    isLoading = false,
                    eventSnackbar = triggered(result.throwable?.message ?: "Failed to fetch request")
                )
            }
        }
    }

    fun approveRequest() {
        val id = uiState.request?.id ?: return
        uiState = uiState.copy(isLoading = true)
        viewModelScope.launch {
            val result = repository.approveRequest(id, uiState.request?.kind)
            if (result is DomainResult.Success) {
                uiState = uiState.copy(
                    isLoading = false,
                    isUpdated = true,
                    eventSnackbar = triggered("Request approved successfully")
                )
                navigateBack()
            } else if (result is DomainResult.Failure) {
                uiState = uiState.copy(
                    isLoading = false,
                    eventSnackbar = triggered(result.throwable?.message ?: "Approval failed")
                )
            }
        }
    }

    fun rejectRequest() {
        val id = uiState.request?.id ?: return
        uiState = uiState.copy(isLoading = true)
        viewModelScope.launch {
            val result = repository.rejectRequest(id, uiState.request?.kind)
            if (result is DomainResult.Success) {
                uiState = uiState.copy(
                    isLoading = false,
                    isUpdated = true,
                    eventSnackbar = triggered("Request rejected")
                )
                navigateBack()
            } else if (result is DomainResult.Failure) {
                uiState = uiState.copy(
                    isLoading = false,
                    eventSnackbar = triggered(result.throwable?.message ?: "Rejection failed")
                )
            }
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Unit>()
    }

    fun onConsumedSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
