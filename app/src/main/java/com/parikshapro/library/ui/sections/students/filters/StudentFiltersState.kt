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
}