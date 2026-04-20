package com.parikshapro.library.data.remote.api.parts.expenses.dto

import com.parikshapro.library.types.expenses.ExpenseRM
import com.squareup.moshi.JsonClass

/**
 * Created by Niraj on 20/04/2026
 */
@JsonClass(generateAdapter = true)
data class ExpenseGetAllDto(
    val totalCount: Int,
    val data: List<ExpenseRM>
)
