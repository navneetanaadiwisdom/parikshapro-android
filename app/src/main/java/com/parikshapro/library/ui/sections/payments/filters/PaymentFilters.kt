package com.parikshapro.library.ui.sections.payments.filters

import com.parikshapro.library.types.filters.FilterDateRange
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.sections.students.filters.StudentFilters


/**
 * Created by Niraj on 20-08-2025
 */
data class PaymentFilters (
    val office: OfficeRM? = null,
    val selectedShifts: List<ShiftRM> = emptyList(),
    val dateRange: FilterDateRange = FilterDateRange(),



    ) {





    fun isSame(filters: StudentFilters): Boolean {
        val sameOffice = this.office?.id == filters.office?.id

        val thisShiftIds = this.selectedShifts.map { it.id }.sorted()
        val otherShiftIds = filters.selectedShifts.map { it.id }.sorted()
        val sameShifts = thisShiftIds == otherShiftIds

        val sameDate = dateRange == filters.dateRange


        return sameOffice && sameShifts && sameDate
    }


    fun getShiftIds(): String? {
        if (selectedShifts.isEmpty()) {
            return null
        }
        return selectedShifts.map { it.id }.joinToString(",")
    }


    companion object {

        const val DATE_FOR_PAYMENT = 1


        val DATE_FOR_LABELS = mapOf(
            DATE_FOR_PAYMENT to "Payment"
        )
    }
}