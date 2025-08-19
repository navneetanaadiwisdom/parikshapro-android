package com.parikshapro.library.ui.sections.students.filters

import androidx.compose.ui.graphics.PathOperation
import com.parikshapro.library.data.DataConstants.Payment.TYPE_LOCKER_FEE
import com.parikshapro.library.data.DataConstants.Payment.TYPE_MONTHLY_FEE
import com.parikshapro.library.data.DataConstants.Payment.TYPE_REGISTRATION_FEE
import com.parikshapro.library.types.filters.FilterDateRange
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import java.util.Date


/**
 * Created by Niraj on 17-08-2025
 */
data class StudentFilters(
    val office: OfficeRM? = null,
    val selectedShifts: List<ShiftRM> = emptyList(),
    val dateRange: FilterDateRange = FilterDateRange(),



    ) {





    fun isSame(filters: StudentFilters): Boolean {
        val sameOffice = this.office?.id == filters.office?.id

        val thisShiftIds = this.selectedShifts.map { it.id }.sorted()
        val otherShiftIds = filters.selectedShifts.map { it.id }.sorted()
        val sameShifts = thisShiftIds == otherShiftIds

        return sameOffice && sameShifts
    }


    fun getShiftIds(): String? {
        if (selectedShifts.isEmpty()) {
            return null
        }
        return selectedShifts.map { it.id }.joinToString(",")
    }

}