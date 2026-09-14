package com.parikshapro.library.ui.student.pages.dashboard.payments

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.payments.STStudentPaymentsRepository
import com.parikshapro.library.types.branch.student.STPaymentRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.student.nav.NavDirectionsStudentApp
import com.parikshapro.library.ui.student.pages.dashboard.payments.parts.STPaymentFilters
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
data class StudentPaymentsUiState(
    val isInProgress: Boolean = false,
    val payments: List<STPaymentRM> = emptyList(),
    val totalAmount: Double = 0.0,
    val searchQuery: String = "",
    val filters: STPaymentFilters = STPaymentFilters(),
    val eventSnackbar: StateEventWithContent<String> = consumed(),
)

@HiltViewModel
class STPaymentsViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    private val paymentsRepository: STStudentPaymentsRepository,
    private val preferenceStorage: PreferenceStorage
) : ViewModel() {

    var uiState by mutableStateOf(StudentPaymentsUiState())
        private set

    init {
        loadPayments()
    }

    fun loadPayments(query: String? = null) {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val studentId = preferenceStorage.studentUserId.first() ?: 0
            
            // Build filter text if needed or handle filters separately
            // For now, combining query and potentially other filters into a single text search if API is limited
            // Or if API supports library filter, we should use it. 
            // Postman only shows 'text' query.
            
            val result = paymentsRepository.getPayments(studentId, query)
            uiState = when (result) {
                is DomainResult.Success -> {
                    uiState.copy(
                        isInProgress = false,
                        payments = result.value.data,
                        totalAmount = result.value.total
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

    fun onSearchQueryChanged(query: String) {
        uiState = uiState.copy(searchQuery = query)
        loadPayments(query.ifBlank { null })
    }

    fun onFiltersChanged(filters: STPaymentFilters) {
        uiState = uiState.copy(filters = filters)
        // Combine filters with search query if needed
        loadPayments(uiState.searchQuery.ifBlank { null })
    }

    fun onPaymentClick(payment: STPaymentRM) {
        appNavigator.tryNavigateToInApp(
            NavDirectionsStudentApp.PaymentDetail.route.replace("{paymentId}", payment.paymentId.toString())
        )
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
