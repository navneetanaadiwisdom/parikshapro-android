package com.parikshapro.library.ui.pages.allocations.seats.edit.forms

import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.students.StudentRM


/**
 * Created by Niraj on 22-07-2025
 */
data class SeatAllocationFormState(
    val student: StudentRM? = null,
    val office: OfficeRM? = null,
    val officeId: Int? = null,
    val selectedShiftIds: List<Int> = emptyList(),
    val seatNumber: Int? = null,

    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {
}