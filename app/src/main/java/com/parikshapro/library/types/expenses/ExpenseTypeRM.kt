package com.parikshapro.library.types.expenses

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj on 20/04/2026
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class ExpenseTypeRM(
    val id: Int,
    val expenseType: String?
) : Parcelable
