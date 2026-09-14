package com.parikshapro.library.ui.student.pages.dashboard.payments

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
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
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj Agent on 12-09-2026
 */
data class StudentPaymentsUiState(
    val isInProgress: Boolean = false,
//    val payments: List<STPaymentRM> = emptyList(), // Removed as we use PagingData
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

    private val _pagingDataState: MutableStateFlow<PagingData<STPaymentRM>> =
        MutableStateFlow(value = PagingData.empty())
    val pagingDataState: MutableStateFlow<PagingData<STPaymentRM>> get() = _pagingDataState

    private var recentJob: Job? = null

    init {
        loadPager()
    }

    fun loadPager() {
        recentJob?.cancel()
        recentJob = viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val studentId = preferenceStorage.studentUserId.first() ?: 0
            
            val month = uiState.filters.dateRange.getMonth()
            val year = uiState.filters.dateRange.getYear()
            
            val result = paymentsRepository.getPaymentsPager(
                studentId = studentId,
                text = uiState.searchQuery.ifBlank { null },
                tenantId = uiState.filters.library?.tenantId,
                month = month,
                year = year?.toString(),
                startDate = if (month == null && year == null) uiState.filters.dateRange.getDateFrom() else null,
                endDate = if (month == null && year == null) uiState.filters.dateRange.getDateTo() else null,
                onTotalAmountExtracted = { total ->
                    uiState = uiState.copy(totalAmount = total)
                }
            )
            
            uiState = uiState.copy(isInProgress = false)
            
            result.cachedIn(viewModelScope).collect {
                _pagingDataState.value = it
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        uiState = uiState.copy(searchQuery = query)
        loadPager()
    }

    fun onFiltersChanged(filters: STPaymentFilters) {
        uiState = uiState.copy(filters = filters)
        loadPager()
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
