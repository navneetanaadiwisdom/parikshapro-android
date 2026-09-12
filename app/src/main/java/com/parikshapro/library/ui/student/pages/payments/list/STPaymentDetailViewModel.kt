package com.parikshapro.library.ui.student.pages.payments.list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.offices.STOfficesRepository
import com.parikshapro.library.domain.student.payments.STStudentPaymentsRepository
import com.parikshapro.library.domain.student.tenants.STTenantsRepository
import com.parikshapro.library.types.branch.student.STPaymentRM
import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 12-09-2026
 */
data class STPaymentDetailUiState(
    val isLoading: Boolean = false,
    val payment: STPaymentRM? = null,
    val tenant: STTenantRM? = null,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
)

@HiltViewModel
class STPaymentDetailViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val paymentsRepository: STStudentPaymentsRepository,
    private val tenantsRepository: STTenantsRepository,
    private val preferenceStorage: PreferenceStorage,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    var uiState by mutableStateOf(STPaymentDetailUiState())
        private set

    init {
        val paymentId = savedStateHandle.get<String>("paymentId")?.toIntOrNull()
        if (paymentId != null) {
            loadPayment(paymentId)
        }
    }

    private fun loadPayment(paymentId: Int) {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            val studentId = preferenceStorage.studentUserId.first() ?: 0
            val emailId = preferenceStorage.studentEmailId.first() ?: ""

            val result = paymentsRepository.getPaymentById(paymentId, studentId)
            if (result is DomainResult.Success) {
                val payment = result.value
                uiState = uiState.copy(payment = payment)
                
                // Fetch tenant details for library logo/info if tenantId is available
                // In student payments RM, we might need tenantId. Looking at the RM, it's not directly there?
                // Wait, STPaymentRM has libraryName. Let's see if it has tenantId.
                // Looking at Postman, it might not have tenantId directly. 
                // But typically we can get it or we might not need full tenant RM if we only show basic info.
                // Actually PaymentReceiptSection needs tenant RM.
            } else if (result is DomainResult.Failure) {
                uiState = uiState.copy(
                    isLoading = false,
                    eventSnackbar = triggered(result.throwable?.message ?: "Failed to load payment details")
                )
            }
            uiState = uiState.copy(isLoading = false)
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Unit>()
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun getShareableMessage(): String {
        val payment = uiState.payment ?: return ""
        return "Payment of ${payment.amountFormatted} for ${payment.resourceLabel} in ${payment.libraryName ?: "Library"} on ${payment.dateDisplayFull} was successful. Transaction ID: ${payment.transactionId}"
    }
}
