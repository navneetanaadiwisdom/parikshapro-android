package com.parikshapro.library.ui.pages.expenses.args

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj on 20/04/2026
 */
@Parcelize
data class ExpenseEditResultArg(
    val resultArg: Int = -1,
) : Parcelable {
    companion object {
        const val RESULT_KEY = "expense_edit_result_key"
    }
}
