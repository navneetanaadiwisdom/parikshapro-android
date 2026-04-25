package com.parikshapro.library.ui.pages.expenses.list.filters

import com.parikshapro.library.types.filters.FilterDateRange
import com.parikshapro.library.types.offices.OfficeRM

/**
 * Created by Niraj on 25/04/2026
 */
data class ExpenseFilters(
    val office: OfficeRM? = null,
    val dateRange: FilterDateRange = FilterDateRange(dateFor = DATE_FOR_EXPENSE),
    val searchQuery: String = ""
) {
    fun isSame(filters: ExpenseFilters): Boolean {
        return this.office?.id == filters.office?.id &&
                dateRange == filters.dateRange &&
                searchQuery == filters.searchQuery
    }

    companion object {
        const val DATE_FOR_EXPENSE = 1

        val DATE_FOR_LABELS = mapOf(
            DATE_FOR_EXPENSE to "Expense"
        )
    }
}
