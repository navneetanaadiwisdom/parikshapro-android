package com.parikshapro.library.ui.owner.pages.payments.requests

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.payments.OWPaymentRequestRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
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
data class OWPaymentRequestsUiState(
    val isLoading: Boolean = false,
    val requests: List<OWPaymentRequestRM> = emptyList(),
    val kind: String? = null,
    val officeId: Int? = null,
    val title: String = "Payment Requests",
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class OWPaymentRequestsViewModel @Inject constructor(
    private val repository: OWPaymentRequestRepository,
    private val sharedOwnerRepository: SharedOwnerRepository,
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    var uiState by mutableStateOf(OWPaymentRequestsUiState(
        kind = savedStateHandle.getNonBlankOrNullString("kind"),
        title = when(savedStateHandle.getNonBlankOrNullString("kind")) {
            DataConstants.PaymentRequest.KIND_SEAT -> "Seat Payment Requests"
            DataConstants.PaymentRequest.KIND_LOCKER -> "Locker Payment Requests"
            else -> "Payment Requests"
        }
    ))
        private set

    init {
        loadRequests()
        viewModelScope.launch {
            sharedOwnerRepository.selectedOfficeFlow.collect { office ->
                val nextOfficeId = office?.id
                if (nextOfficeId != uiState.officeId) {
                    uiState = uiState.copy(officeId = nextOfficeId)
                    loadRequests()
                }
            }
        }
    }

    fun loadRequests() {
        val officeId = uiState.officeId
        val kind = uiState.kind
        uiState = uiState.copy(isLoading = true)
        viewModelScope.launch {
            val result = repository.getPendingRequests(kind = kind, officeId = officeId)
            if (officeId != uiState.officeId) {
                return@launch
            }
            if (result is DomainResult.Success) {
                uiState = uiState.copy(
                    isLoading = false,
                    requests = result.value
                )
            } else if (result is DomainResult.Failure) {
                uiState = uiState.copy(
                    isLoading = false,
                    eventSnackbar = triggered(result.throwable?.message ?: "Failed to load requests")
                )
            }
        }
    }

    fun reloadRequests() {
        uiState = uiState.copy(isUpdated = true)
        loadRequests()
    }

    fun navigateToDetail(request: OWPaymentRequestRM) {
        val id = request.id ?: return
        val kind = request.kind
        appNavigator.tryNavigateToInApp("${NavDirectionsOwnerApp.OWPaymentRequestDetail.route}$id?kind=$kind")
    }

    fun navigateBack() {
        val resultArgs = OWPaymentRequestsResultArg(
            resultArg = if (uiState.isUpdated) UiConstants.NavigationResultArgs.resultSuccess
            else UiConstants.NavigationResultArgs.resultCanceled
        )
        appNavigator.tryNavigateBack(
            result = resultArgs,
            resultKey = OWPaymentRequestsResultArg.RESULT_KEY
        )
    }

    fun onConsumedSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
