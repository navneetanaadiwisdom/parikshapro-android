package com.parikshapro.library.ui.pages.expenses.edit

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.expenses.ExpensesRepository
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.types.expenses.ExpenseRM
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.expenses.args.ExpenseEditResultArg
import com.parikshapro.library.ui.pages.expenses.edit.forms.ExpenseFormState
import com.parikshapro.library.utils.UtilDate.parseIsoDate
import com.parikshapro.library.utils.getNonBlankOrNullString
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.util.Date
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 21/04/2026
 */

data class ExpenseEditUiState(
    val expenseId: Int? = null,
    val expense: ExpenseRM? = null,
    val office: OfficeRM? = null,
//    val expenseTypes: List<ExpenseTypeRM> = emptyList(),
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class ExpenseEditViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
    private val expensesRepository: ExpensesRepository,
    private val officesRepository: OfficesRepository,
    private val sharedRepository: SharedRepository,
) : ViewModel() {

    var uiState by mutableStateOf(
        ExpenseEditUiState(
            expenseId = savedStateHandle.getNonBlankOrNullString("id")?.toIntOrNull()
        )
    )
        private set

    var formState by mutableStateOf(ExpenseFormState())
        private set

    init {
        val officeId = savedStateHandle.getNonBlankOrNullString("officeId")?.toIntOrNull()

        viewModelScope.launch {
            if (officeId != null) {
                loadOffice(officeId)
            }

//            else {
//
//                sharedRepository.selectedOfficeFlow.collect { office ->
//                    uiState = uiState.copy(office = office)
//                    formState = formState.copy(officeId = office?.id)
//                }
//            }
        }
        
        loadInitialData()
        observeFormChanges()
    }


    private fun loadInitialData() {
        uiState.expenseId?.let { loadExpense(it) }
    }



    private fun bindForm(expense: ExpenseRM) {
        formState = formState.bind(expense)
    }

    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { formState }
                .map { state ->
                    state.copy(isEnabled = state.isValid() && state.isModified(uiState.expense))
                }
                .distinctUntilChanged()
                .collect { newState ->
                    formState = newState
                }
        }
    }

    fun onExpenseForChange(value: String) {
        formState = formState.copy(expensesFor = value)
    }

    fun onAmountChange(value: String) {
        formState = formState.copy(amount = value)
    }

    fun onDateChange(value: Date?) {
        formState = formState.copy(expenseDate = value)
    }

    fun onOfficeChanged(office: OfficeRM?) {
        formState = formState.copy(officeId = office?.id)
    }

    private suspend fun loadOffice(officeId: Int) {
        val result = officesRepository.byId(officeId)
        if (result is DomainResult.Success) {
            uiState = uiState.copy(office = result.value)
            formState = formState.copy(officeId = result.value.id)
        }
    }

    fun submit() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val dto = formState.toDto()
            val result = if (uiState.expenseId != null) {
                expensesRepository.updateExpense(uiState.expenseId!!, dto)
            } else {
                expensesRepository.createExpense(dto)
            }

            when (result) {
                is DomainResult.Success -> {
                    uiState = uiState.copy(isUpdated = true)
                    navigateBack()
                }
                is DomainResult.Failure -> {
                    triggerEventSnackbar(result.throwable?.message ?: "Operation failed")
                }
            }
            uiState = uiState.copy(isInProgress = false)
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = ExpenseEditResultArg(
                resultArg = if (uiState.isUpdated) UiConstants.NavigationResultArgs.resultSuccess 
                            else UiConstants.NavigationResultArgs.resultCanceled
            ),
            resultKey = ExpenseEditResultArg.RESULT_KEY
        )
    }

    /* ********************************************************************
  *                              Domain
  */



    private fun loadExpense(expenseId: Int) {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val result = expensesRepository.byId(expenseId)
            if (result is DomainResult.Success) {
                val expense = result.value
                uiState = uiState.copy(expense = expense)
                bindForm(expense)
            } else if (result is DomainResult.Failure) {
                triggerEventSnackbar(result.throwable?.message ?: "Failed to load expense")
            }
            uiState = uiState.copy(isInProgress = false)
        }
    }

    /* ********************************************************************
  *
  */
    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    private fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }
}
