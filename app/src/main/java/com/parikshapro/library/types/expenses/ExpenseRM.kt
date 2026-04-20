package com.parikshapro.library.types.expenses

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj on 20/04/2026
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class ExpenseRM(
    val id: Int,
    val officeId: Int,
    val expensesFor: String?,
    val amount: Int,
    val expenseDate: String?,
    val year: Int?,
    val month: Int?,
    val totalTransactionAmount: Int?
) : Parcelable
