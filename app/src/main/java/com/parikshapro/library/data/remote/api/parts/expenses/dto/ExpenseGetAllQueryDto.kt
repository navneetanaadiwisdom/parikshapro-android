package com.parikshapro.library.data.remote.api.parts.expenses.dto

import com.squareup.moshi.JsonClass

/**
 * Created by Niraj on 20/04/2026
 */
@JsonClass(generateAdapter = true)
data class ExpenseGetAllQueryDto(
    val startDate: String? = null,
    val endDate: String? = null,
    val month: Int? = null,
    val year: Int? = null,
    val officeId: Int? = null,
    val text: String? = null,
    val pageIndex: Int = 0,
    val size: Int = 10
)
