package com.parikshapro.library.types.filters

import java.util.Date


/**
 * Created by Niraj on 19-08-2025
 */
data class FilterDateRange(
    val dateFor: Int? = null,
    val dateOperation: Int? = null,
    val dateMonth: Int? = null,
    val dateYear: Int? = null,
    val dateFrom: Date? = null,
    val dateTo: Date? = null,
) {

    companion object {

        const val DATE_FOR_PAYMENT = 1


        val DATE_FOR_LABELS = mapOf(
            DATE_FOR_PAYMENT to "Payment"
        )

        const val DATE_OPERATOR_RANGE = 1
        const val DATE_OPERATOR_THIS_WEEK = 2
        const val DATE_OPERATOR_THIS_MONTH = 3
        const val DATE_OPERATOR_THIS_YEAR = 4
        const val DATE_OPERATOR_BY_MONTH = 5
        const val DATE_OPERATOR_BY_YEAR = 6

        val DATE_OPERATOR_LABELS = mapOf(
            DATE_OPERATOR_RANGE to "By Date Range",
            DATE_OPERATOR_THIS_WEEK to "This Week",
            DATE_OPERATOR_THIS_MONTH to "This Month",
            DATE_OPERATOR_THIS_YEAR to "This Year",
            DATE_OPERATOR_BY_MONTH to "By Month",
            DATE_OPERATOR_BY_YEAR to "By Year",
        )
    }

    fun clear(): FilterDateRange {
        return copy(
            dateFor = null, dateOperation = null,
            dateMonth = null,
            dateYear = null,
            dateFrom = null,
            dateTo = null
        )
    }
}