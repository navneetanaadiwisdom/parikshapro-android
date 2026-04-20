package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.expenses.ExpenseRM
import com.parikshapro.library.types.expenses.ExpenseTypeRM

/**
 * Created by Niraj on 20/04/2026
 */
object DummyDataExpense {

    val EXPENSE_LIST = listOf(
        ExpenseRM(
            id = 222,
            officeId = 92,
            expensesFor = "Elec1",
            amount = 222,
            expenseDate = "2026-04-19T18:30:00.000+0000",
            year = 2026,
            month = 4,
            totalTransactionAmount = 422
        ),
        ExpenseRM(
            id = 215,
            officeId = 92,
            expensesFor = "Rent",
            amount = 200,
            expenseDate = "2026-04-08T18:30:00.000+0000",
            year = 2026,
            month = 4,
            totalTransactionAmount = 422
        )
    )

    val EXPENSE_TYPE_LIST = listOf(
        ExpenseTypeRM(
            id = 116,
            expenseType = "Rent"
        ),
        ExpenseTypeRM(
            id = 117,
            expenseType = "Elec1"
        )
    )
}
