package com.parikshapro.library.data.remote.api.parts.expenses.dto

import com.squareup.moshi.JsonClass

/**
 * Created by Niraj on 20/04/2026
 */
@JsonClass(generateAdapter = true)
data class ExpenseEditDto(
    val id: Int? = null,
    val officeId: Int?,
    val expensesFor: String?,
    val amount: Int?,
    val expenseDate: String?,
    val month: Int? = null,
    val year: Int? = null,
    val totalTransactionAmount: Int? = null
)
