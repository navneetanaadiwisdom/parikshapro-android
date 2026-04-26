package com.parikshapro.library.ui.sections.expenses.types.selector

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.remote.api.parts.expenses.dto.ExpenseTypeEditDto
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.expenses.ExpensesRepository
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ExpenseTypeSelectorUiState(
    val isInProgress: Boolean = false,
    val isEditing: Boolean = false,
    val editingType: ExpenseTypeRM? = null,
    val editingTypeName: String = "",
    val selectedType: ExpenseTypeRM? = null,
    val expenseTypes: List<ExpenseTypeRM> = emptyList(),
    val eventCompleted: StateEventWithContent<ExpenseTypeRM?> = consumed(),
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class ExpenseTypeSelectorViewModel @Inject constructor(
    private val expensesRepository: ExpensesRepository
) : ViewModel() {

    var uiState by mutableStateOf(ExpenseTypeSelectorUiState())
        private set

    fun init(selectedType: ExpenseTypeRM? = null) {
        uiState = uiState.copy(selectedType = selectedType)
        loadExpenseTypes()
    }

    private fun loadExpenseTypes() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            when (val result = expensesRepository.getExpenseTypes()) {
                is DomainResult.Success -> {
                    uiState = uiState.copy(expenseTypes = result.value)
                }
                is DomainResult.Failure -> {
                    uiState = uiState.copy(eventSnackbar = triggered(result.throwable?.message ?: "Failed to load expense types"))
                }
            }
            uiState = uiState.copy(isInProgress = false)
        }
    }

    fun onSelected(type: ExpenseTypeRM?) {
        uiState = uiState.copy(
            selectedType = type,
            eventCompleted = triggered(type)
        )
    }

    fun onAddClick() {
        uiState = uiState.copy(isEditing = true, editingType = null, editingTypeName = "")
    }

    fun onEditClick(type: ExpenseTypeRM) {
        uiState = uiState.copy(isEditing = true, editingType = type, editingTypeName = type.expenseType ?: "")
    }

    fun onEditingTypeNameChange(name: String) {
        uiState = uiState.copy(editingTypeName = name)
    }

    fun onCancelEdit() {
        uiState = uiState.copy(isEditing = false, editingType = null, editingTypeName = "")
    }

    fun onSaveType() {
        if (uiState.editingTypeName.isBlank()) return

        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val dto = ExpenseTypeEditDto(
                expenseType = uiState.editingTypeName,
                id = uiState.editingType?.id
            )
            val result = if (uiState.editingType == null) {
                expensesRepository.createExpenseType(dto)
            } else {
                expensesRepository.updateExpenseType(uiState.editingType!!.id, dto)
            }

            when (result) {
                is DomainResult.Success -> {
                    val updatedType = result.value
                    if (uiState.selectedType?.id == updatedType.id || uiState.editingType == null) {
                        uiState = uiState.copy(
                            selectedType = updatedType,
                            eventCompleted = triggered(updatedType)
                        )
                    }
                    uiState = uiState.copy(isEditing = false, editingType = null, editingTypeName = "")
                    loadExpenseTypes()
                }
                is DomainResult.Failure -> {
                    uiState = uiState.copy(eventSnackbar = triggered(result.throwable?.message ?: "Failed to save expense type"))
                }
            }
            uiState = uiState.copy(isInProgress = false)
        }
    }

    fun onDeleteExpenseType(type: ExpenseTypeRM) {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            when (val result = expensesRepository.deleteExpenseType(type.id.toLong())) {
                is DomainResult.Success -> {
                    if (uiState.selectedType?.id == type.id) {
                        uiState = uiState.copy(selectedType = null)
                    }
                    loadExpenseTypes()
                }
                is DomainResult.Failure -> {
                    uiState = uiState.copy(eventSnackbar = triggered(result.throwable?.message ?: "Failed to delete expense type"))
                }
            }
            uiState = uiState.copy(isInProgress = false)
        }
    }

    fun onConsumedEventCompleted() {
        uiState = uiState.copy(eventCompleted = consumed())
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
