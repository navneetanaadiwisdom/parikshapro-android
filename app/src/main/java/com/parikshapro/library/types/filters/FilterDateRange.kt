package com.parikshapro.library.types.filters

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone


/**
 * Created by Niraj on 19-08-2025
 */
data class FilterDateRange(
    val dateFor: Int? = null,
    val dateOperation: Int? = null,
    val dateMonth: Int? = null, // start with 1
    val dateYear: Int? = null,
    val dateFrom: Date? = null,
    val dateTo: Date? = null,
) {

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is FilterDateRange) return false

        return dateFor == other.dateFor &&
                dateOperation == other.dateOperation &&
                dateMonth == other.dateMonth &&
                dateYear == other.dateYear &&
                normalize(dateFrom) == normalize(other.dateFrom) &&
                normalize(dateTo) == normalize(other.dateTo)
    }

    override fun hashCode(): Int {
        var result = dateFor ?: 0
        result = 31 * result + (dateOperation ?: 0)
        result = 31 * result + (dateMonth ?: 0)
        result = 31 * result + (dateYear ?: 0)
        result = 31 * result + (normalize(dateFrom)?.hashCode() ?: 0)
        result = 31 * result + (normalize(dateTo)?.hashCode() ?: 0)
        return result
    }

    fun hasValue(): Boolean {

        return getDateFrom() != null || getDateTo() != null
    }

    private fun normalize(date: Date?): Long? {
        return date?.time  // compare by UTC epoch millis
    }

    fun setDateOperator(operation: Int?): FilterDateRange {
        if (operation == dateOperation) {
            return this
        }

        return copy(
            dateOperation = operation,
            dateMonth = null,
            dateYear = null,
            dateFrom = null,
            dateTo = null
        )
    }

    fun setDateFor(purpose: Int?): FilterDateRange {
        if (purpose == dateFor) {
            return this
        }

        return copy(
            dateFor = purpose,
            dateOperation = null,
            dateMonth = null,
            dateYear = null,
            dateFrom = null,
            dateTo = null
        )
    }

    fun setDateYear(year: Int?): FilterDateRange {
        if (year == dateYear) {
            return this
        }

        return copy(
            dateYear = year
        )
    }

    fun setDateMonth(month: Int?): FilterDateRange {
        if (month == dateMonth) {
            return this
        }

        return copy(
            dateMonth = month
        )
    }

    fun setDate(start: Date, end: Date): FilterDateRange {
        return copy(
            dateFrom = start, dateTo = end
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

    fun getMonth(): Int? {
        if (dateOperation == DATE_OPERATOR_THIS_MONTH) {
            val cal = Calendar.getInstance()

            return  cal.get(Calendar.MONTH) +1
        }

        if (dateOperation == DATE_OPERATOR_BY_MONTH) {

            return  dateMonth
        }
        return null

    }

    fun getYear(): Int? {
        if (dateOperation == DATE_OPERATOR_THIS_YEAR) {
            val cal = Calendar.getInstance()

            return  cal.get(Calendar.YEAR)
        }

        if (dateOperation == DATE_OPERATOR_BY_YEAR) {

            return  dateYear
        }
        return null

    }

    fun getDateFrom(): String? {
        if (dateFor == null) {
            return null
        }
        if (dateOperation == null) {
            return null
        }

        val cal = Calendar.getInstance()

        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        if (dateOperation == DATE_OPERATOR_THIS_WEEK) {
            // return state date of week
            cal.set(Calendar.DAY_OF_WEEK, cal.firstDayOfWeek)
            return formatUtc(cal.time)
        }
        if (dateOperation == DATE_OPERATOR_THIS_MONTH) {
            // return start date of month
            cal.set(Calendar.DAY_OF_MONTH, 1)
            return formatUtc(cal.time)
        }


        if (dateOperation == DATE_OPERATOR_THIS_YEAR) {
            // return start date of year
            cal.set(Calendar.DAY_OF_YEAR, 1)
            return formatUtc(cal.time)
        }


        if (dateOperation == DATE_OPERATOR_BY_MONTH && dateMonth!=null) {
            // return start date of month dateMonth
            cal.set(Calendar.MONTH, dateMonth-1)
            cal.set(Calendar.DAY_OF_MONTH, 1)
            return formatUtc(cal.time)
        }

        if (dateOperation == DATE_OPERATOR_BY_YEAR && dateYear!=null) {
            // return start date of year dateYear

            cal.set(Calendar.YEAR, dateYear)
            cal.set(Calendar.DAY_OF_YEAR, 1)
            return formatUtc(cal.time)
        }


        if (dateOperation == DATE_OPERATOR_RANGE) {
            // return date of dateFrom
            return dateFrom?.let { formatUtc(it) }
        }
        return null

    }


    fun getDateTo(): String? {
        if (dateFor == null) {
            return null
        }
        if (dateOperation == null) {
            return null
        }
        if (dateOperation == DATE_OPERATOR_THIS_WEEK || dateOperation == DATE_OPERATOR_THIS_MONTH || dateOperation == DATE_OPERATOR_THIS_YEAR) {
            return null
        }

        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 23)
        cal.set(Calendar.MINUTE, 59)
        cal.set(Calendar.SECOND, 59)
        cal.set(Calendar.MILLISECOND, 999)
        if (dateOperation == DATE_OPERATOR_BY_MONTH && dateMonth!=null) {
            // return end date of month dateMonth
            cal.set(Calendar.MONTH, dateMonth - 1)
            val lastDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
            cal.set(Calendar.DAY_OF_MONTH, lastDay)
            return formatUtc(cal.time)
        }

        if (dateOperation == DATE_OPERATOR_BY_YEAR && dateYear!=null) {
            // return end date of year dateYear
            cal.set(Calendar.YEAR, dateYear)
            cal.set(Calendar.MONTH, Calendar.DECEMBER)
            cal.set(Calendar.DAY_OF_MONTH, 31)
            return formatUtc(cal.time)
        }


        if (dateOperation == DATE_OPERATOR_RANGE) {
            // return date of dateTo
            return dateTo?.let { formatUtc(it) }
        }

        return null

    }




    companion object {

      /*  const val DATE_FOR_PAYMENT = 1


        val DATE_FOR_LABELS = mapOf(
            DATE_FOR_PAYMENT to "Payment"
        )*/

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

        private fun formatUtc(date: Date): String {
            val sdf = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
            sdf.timeZone = TimeZone.getTimeZone("UTC")
            return sdf.format(date)
        }
    }
}