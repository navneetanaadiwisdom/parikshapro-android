package com.parikshapro.library.ui.pages.dashboard.payments

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import com.parikshapro.library.types.allocations.PaymentHistoryRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.sections.payments.filters.PaymentFilters
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named


/**
 * Created by Niraj on 02-08-2025
 */

data class PaymentsUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,

    val filters: PaymentFilters = PaymentFilters(),
    val searchQuery: String = "",
//    val search: String = "",
    val isEnabled: Boolean = true,

    val totalTransactionAmount: Int? = null,
//    val selectedOffice: OfficeRM? = null,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventCompleted: StateEventWithContent<Boolean> = consumed(),
)

@HiltViewModel
class PaymentsViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    val paymentsRepository: PaymentsRepository,

    @ApplicationContext var context: Context,
) : ViewModel() {

    var uiState by mutableStateOf(PaymentsUiState())
        private set

    private val _pagingDataState: MutableStateFlow<PagingData<PaymentRM>> =
        MutableStateFlow(value = PagingData.empty())
    val pagingDataState: MutableStateFlow<PagingData<PaymentRM>> get() = _pagingDataState

    private var recentJob: Job? = null


//    private val refreshTrigger = MutableStateFlow(Unit)

    init {

        Timber.d("init: ..........")

        loadPager()

    }


    fun clearStates() {
        uiState = PaymentsUiState()
//        loadGamer()
    }

    fun loadStates() {
        viewModelScope.launch {
            // loadOffice()
            loadPager()
        }
    }

    fun navigateToReceipt(payment: PaymentRM) {
        /*
        TODO implement in future
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsApp.PaymentReceipt.route}${payment.studentId}/${payment.paymentId}",
            popUpToRoute = null,
            inclusive = false
        )*/
    }

    fun navigateToEdit(payment: PaymentRM) {
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsApp.PaymentEdit.route}${payment.paymentId}?studentId=${payment.studentId}",
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun onSearchQueryChanged(searchQuery: String) {
        uiState = uiState.copy(searchQuery = searchQuery)
        loadPager() // refresh list
    }

    fun onFiltersChanged(filters: PaymentFilters) {
//        viewModelScope.launch {

        if (!uiState.filters.isSame(filters)) {
            uiState = uiState.copy(
                filters = filters
            )
            loadStates()
        }

    }


    /* ********************************************************************
     *                              Domain
     */

    private fun loadPager() {
//        var officeId = uiState.selectedOffice?.id?:return;
        recentJob?.cancel()
        recentJob = viewModelScope.launch {
//            Timber.d("SearchFriendsViewModel ${uiState.search}")
            val month = uiState.filters.dateRange.getMonth()
            val year = uiState.filters.dateRange.getYear()
            val result = paymentsRepository.searchAllPager(
                uiState.searchQuery.ifBlank { null },
                officeId = uiState.filters.office?.id,
                month = month,
                shiftIds = uiState.filters.getShiftIds(),

                year = year?.toString(),
                startDate = if (month == null && year == null) uiState.filters.dateRange.getDateFrom() else null,
                endDate = if (month == null && year == null) uiState.filters.dateRange.getDateTo() else null
            ) {
                uiState = uiState.copy(totalTransactionAmount = it)
            }
            result.cachedIn(viewModelScope).collect {
                _pagingDataState.value = it
            }
        }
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