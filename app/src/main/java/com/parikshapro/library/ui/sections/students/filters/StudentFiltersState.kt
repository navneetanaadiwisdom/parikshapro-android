package com.parikshapro.library.ui.sections.students.filters

import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM


/**
 * Created by Niraj on 17-08-2025
 */
data class StudentFilters(
    val office: OfficeRM? = null,
    val selectedShifts: List<ShiftRM> = emptyList(),
) {
    fun isSame(filters: StudentFilters): Boolean {
        val sameOffice = this.office?.id == filters.office?.id

        val thisShiftIds = this.selectedShifts.map { it.id }.sorted()
        val otherShiftIds = filters.selectedShifts.map { it.id }.sorted()
        val sameShifts = thisShiftIds == otherShiftIds

        return sameOffice && sameShifts
    }

    fun getShiftIds(): String? {
        if(selectedShifts.isEmpty()){
            return null
        }
       return  selectedShifts.map { it.id }.joinToString(",")
    }
}