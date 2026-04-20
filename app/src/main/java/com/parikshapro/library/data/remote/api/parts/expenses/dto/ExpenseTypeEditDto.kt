package com.parikshapro.library.data.remote.api.parts.expenses.dto

import com.squareup.moshi.JsonClass

/**
 * Created by Niraj on 20/04/2026
 */
@JsonClass(generateAdapter = true)
data class ExpenseTypeEditDto(
    val expenseType: String?,
    val id: Int?
)
