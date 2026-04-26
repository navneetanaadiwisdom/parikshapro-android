package com.parikshapro.library.ui.pages.expenses.list.parts

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.parikshapro.library.types.expenses.ExpenseRM

/**
 * Created by Niraj on 20/04/2026
 */
class ExpenseItemController(
    val forDeleteDialog: MutableState<Boolean>,
    private val onDelete: () -> Unit
) {
    fun tryCheckDelete() {
        forDeleteDialog.value = true
    }

    fun confirmDelete() {
        forDeleteDialog.value = false
        onDelete()
    }

    fun cancel() {
        forDeleteDialog.value = false
    }
}

@Composable
fun rememberExpenseItemController(
    expense: ExpenseRM,
    onDelete: () -> Unit
): ExpenseItemController {
    val forDeleteDialog = remember { mutableStateOf(false) }

    return remember(expense.id) {
        ExpenseItemController(
            forDeleteDialog = forDeleteDialog,
            onDelete = onDelete
        )
    }
}
