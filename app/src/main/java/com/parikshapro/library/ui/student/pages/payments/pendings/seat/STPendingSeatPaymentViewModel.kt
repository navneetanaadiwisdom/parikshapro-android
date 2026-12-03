package com.parikshapro.library.ui.student.pages.payments.pendings.seat

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.payments.STStudentPaymentsRepository
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentApp
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 08-09-2026
 */
data class STPendingSeatPaymentUiState(
    val isInProgress: Boolean = false,
    val pendingPayments: List<STStudentPendingPaymentRM> = emptyList(),
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class STPendingSeatPaymentViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val paymentsRepository: STStudentPaymentsRepository
) : ViewModel() {

    var uiState by mutableStateOf(STPendingSeatPaymentUiState())
        private set

    init {
        loadPendingPayments()
    }

    fun loadPendingPayments() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val result = paymentsRepository.getPendingSeatPayments()
            uiState = when (result) {
                is DomainResult.Success -> {
                    uiState.copy(
                        isInProgress = false,
                        pendingPayments = result.value
                    )
                }
                is DomainResult.Failure -> {
                    uiState.copy(
                        isInProgress = false,
                        eventSnackbar = triggered(result.throwable?.message ?: "Failed to load payments")
                    )
                }
            }
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Unit>()
    }

    fun onPaymentClick(payment: STStudentPendingPaymentRM) {
        val route = NavDirectionsStudentApp.PendingPaymentPayout.createRoute(
            tenantId = payment.tenantId ?: "",
            seatId = payment.seatAllocationId,
            paymentRequestId = payment.paymentRequestId,
            kind = "SEAT",
            pendingPayment = payment,
        )
        appNavigator.tryNavigateToInApp(route)
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
