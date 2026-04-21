package com.parikshapro.library.ui.pages.expenses.edit.forms

import com.parikshapro.library.data.remote.api.parts.expenses.dto.ExpenseEditDto
import com.parikshapro.library.types.expenses.ExpenseRM
import com.parikshapro.library.utils.isEqualTo
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.toIsoStringOrNull
import java.util.Date
import timber.log.Timber

/**
 * Created by Niraj on 21/04/2026
 */
data class ExpenseFormState(
    val expensesFor: String = "",
    val amount: String = "",
    val expenseDate: Date? = null,
    val officeId: Int? = null,
    val isEnabled: Boolean = false,
    val amountError: String? = null,
    val expensesForError: String? = null
) {
    fun isValid(): Boolean {
        return expensesFor.isNotBlank() && 
               amount.isNotBlank() && 
               amount.toIntOrNull() != null && 
               amount.toInt() > 0 &&
               expenseDate != null
    }

    fun isModified(expense: ExpenseRM?): Boolean {
        return expense?.let {
            expensesFor != (it.expensesFor ?: "") ||
            amount.toIntOrNull() != it.amount ||
            expenseDate?.toIsoStringOrNull() != it.expenseDate ||
            officeId != it.officeId
        } ?: true
    }

    fun bind(expense: ExpenseRM): ExpenseFormState {
        return copy(
            expensesFor = expense.expensesFor ?: "",
            amount = expense.amount.toString(),
            expenseDate = expense.expenseDate.fromIsoToDateOrNull(),
            officeId = expense.officeId
        )
    }

    fun toDto(): ExpenseEditDto {
        return ExpenseEditDto(
            expensesFor = expensesFor.trim(),
            amount = amount.toIntOrNull(),
            expenseDate = expenseDate?.toIsoStringOrNull(),
            officeId = officeId
        )
    }
}
