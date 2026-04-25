package com.parikshapro.library.ui.pages.expenses.list

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.parikshapro.library.data.remote.api.parts.expenses.ExpensesApi
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.expenses.ExpensesRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.types.expenses.ExpenseRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.expenses.args.ExpenseEditResultArg
import com.parikshapro.library.ui.pages.expenses.list.filters.ExpenseFilters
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
 * Created by Niraj on 20/04/2026
 */

data class ExpensesUiState(
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val filters: ExpenseFilters = ExpenseFilters(),
    val totalAmount: Double = 0.0,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
)

@HiltViewModel
class ExpensesViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    val sharedRepository: SharedRepository,
    val expensesRepository: ExpensesRepository,
    val expensesApi: ExpensesApi,
    @ApplicationContext var context: Context,
) : ViewModel() {

    var uiState by mutableStateOf(ExpensesUiState())
        private set

    private val _pagingDataState: MutableStateFlow<PagingData<ExpenseRM>> =
        MutableStateFlow(value = PagingData.empty())
    val pagingDataState: MutableStateFlow<PagingData<ExpenseRM>> get() = _pagingDataState

    private var recentJob: Job? = null

    init {
//        viewModelScope.launch {
//            sharedRepository.selectedOfficeFlow.collect { result ->
//                uiState = uiState.copy(filters = uiState.filters.copy(office = result))
//
//            }
//        }

        loadPager()
    }

    fun loadPager() {
        val officeId = uiState.filters.office?.id //?: return
        recentJob?.cancel()
        recentJob = viewModelScope.launch {
            expensesRepository.searchPager(
                officeId = officeId,
                startDate = uiState.filters.dateRange.getDateFrom(),
                endDate = uiState.filters.dateRange.getDateTo(),
                month = uiState.filters.dateRange.getMonth(),
                year = uiState.filters.dateRange.getYear(),
                text = uiState.filters.searchQuery,
                onTotalAmountExtracted = { total ->
                    uiState = uiState.copy(totalAmount = total?.toDouble() ?: 0.0)
                }
            ).cachedIn(viewModelScope).collect {
                _pagingDataState.value = it
            }
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Any>(
            result = getResultArgs(),
            resultKey = ExpenseEditResultArg.RESULT_KEY
        )
    }

    private fun getResultArgs(): ExpenseEditResultArg? {
        return if (uiState.isUpdated) {
            ExpenseEditResultArg(resultArg = UiConstants.NavigationResultArgs.resultSuccess)
        } else {
            null
        }
    }

    fun navigateToEdit(expense: ExpenseRM?) {
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsApp.ExpenseEdit.route}${expense?.id ?: ""}",
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun delete(expense: ExpenseRM) {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val result = expensesRepository.deleteExpense(expense.id.toLong())
            uiState = uiState.copy(isInProgress = false)
            if (result is DomainResult.Success && result.value) {
                uiState = uiState.copy(isUpdated = true)
                loadPager()
            } else if (result is DomainResult.Failure) {
                triggerEventSnackbar(result.throwable?.message ?: "Failed to delete expense")
            }
        }
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }

    fun updateFilters(filters: ExpenseFilters) {
        val oldFilters = uiState.filters

        Timber.d("Expense updateFilters 1:, ${filters}")
        Timber.d("Expense updateFilters 2:, ${oldFilters}")
        uiState = uiState.copy(filters = filters)
        if (!oldFilters.isSame(filters)) {


            Timber.d("Expense updateFilters 3: ")
            loadPager()
        }
    }
}
