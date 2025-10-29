package com.parikshapro.library.ui.sections.students.filters

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.types.filters.FilterDateRange
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM


/**
 * Created by Niraj on 17-08-2025
 */
data class StudentFilters(
    val office: OfficeRM? = null,
    val selectedShifts: List<ShiftRM> = emptyList(),
    val dateRange: FilterDateRange = FilterDateRange(),
    val status: String = DataConstants.Student.STATUS_ACTIVE,
    val seatNumber: Int? = null,
    val lockerNumber: Int? = null,
) {


    fun isSame(filters: StudentFilters): Boolean {
        val sameStatus = this.status == filters.status
        val sameOffice = this.office?.id == filters.office?.id

        val thisShiftIds = this.selectedShifts.map { it.id }.sorted()
        val otherShiftIds = filters.selectedShifts.map { it.id }.sorted()
        val sameShifts = thisShiftIds == otherShiftIds
        val sameSeat = this.seatNumber == filters.seatNumber
        val sameLocker = this.lockerNumber == filters.lockerNumber

        val sameDate = dateRange == filters.dateRange

        return sameStatus && sameOffice && sameShifts && sameSeat && sameLocker && sameDate
    }


    fun getShiftIds(): String? {
        if (selectedShifts.isEmpty()) {
            return null
        }
        return selectedShifts.map { it.id }.joinToString(",")
    }


    companion object {

        const val DATE_FOR_REGISTRATION = 1


        val DATE_FOR_LABELS = mapOf(
            DATE_FOR_REGISTRATION to "Registration"
        )
    }


}