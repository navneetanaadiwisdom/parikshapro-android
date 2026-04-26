package com.parikshapro.library.ui.sections.expenses.types.selector.parts

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.di.entries.ExpensesRepositoryEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import dagger.hilt.android.EntryPointAccessors
import kotlinx.coroutines.launch

/**
 * Created by Niraj on 20/04/2026
 */
data class ExpenseItemTypeController(
    val tryCheckDelete: () -> Unit = {},
    val confirmDelete: () -> Unit = {},
    val cancel: () -> Unit = {},
    val isChecking: State<Boolean>,
    val forDeleteDialog: State<Boolean>,
    val cantDeleteDialog: State<Boolean>
)

@Composable
fun rememberExpenseItemTypeController(
    type: ExpenseTypeRM,
    onDelete: (ExpenseTypeRM) -> Unit
): ExpenseItemTypeController {
    val scope = rememberCoroutineScope()
    val forDeleteDialog = remember { mutableStateOf(false) }
    val cantDeleteDialog = remember { mutableStateOf(false) }
    val isChecking = remember { mutableStateOf(false) }
    val isInPreview = LocalInspectionMode.current

    if (isInPreview) {
        return remember(type.id) {
            ExpenseItemTypeController(
                isChecking = isChecking,
                forDeleteDialog = forDeleteDialog,
                cantDeleteDialog = cantDeleteDialog
            )
        }
    }

    val context = LocalContext.current.applicationContext
    val expensesRepository = remember {
        EntryPointAccessors.fromApplication(
            context,
            ExpensesRepositoryEntryPoint::class.java
        ).expensesRepository()
    }

    fun tryDelete() {
        scope.launch {
            val typeName = type.expenseType ?: return@launch
            isChecking.value = true
            
            val checkResult = expensesRepository.checkExpense(typeName)
            isChecking.value = false

            if (checkResult is DomainResult.Success) {
                if (checkResult.value) {
                    cantDeleteDialog.value = true
                } else {
                    forDeleteDialog.value = true
                }
            }
        }
    }

    fun confirmDelete() {
        scope.launch {
            forDeleteDialog.value = false
            cantDeleteDialog.value = false
            onDelete(type)
        }
    }

    fun cancel() {
        scope.launch {
            forDeleteDialog.value = false
            cantDeleteDialog.value = false
        }
    }

    return remember(type.id) {
        ExpenseItemTypeController(
            tryCheckDelete = ::tryDelete,
            confirmDelete = ::confirmDelete,
            cancel = ::cancel,
            isChecking = isChecking,
            forDeleteDialog = forDeleteDialog,
            cantDeleteDialog = cantDeleteDialog
        )
    }
}
