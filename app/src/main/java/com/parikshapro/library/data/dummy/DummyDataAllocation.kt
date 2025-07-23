package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.datetime.DateTimeEntity
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.ui.pages.allocations.seats.edit.forms.SeatAllocationFormState
import com.parikshapro.library.ui.pages.shifts.edit.forms.ShiftFormState


/**
 * Created by Niraj on 19-07-2025
 */
object DummyDataAllocation {

    val ALLOCATION = SeatAllocationRM(
        seatAllocationId = 753,
        studentId = 962,
        officeId = 92,
        shiftId = "204",
        seatNumber = 4,
        validTo = null,
        validFrom = null,
        isActive = true
    )

    val FORM_EDIT = SeatAllocationFormState(
//        office = DummyDataOffice.OFFICE,
        studentId = DummyDataStudent.STUDENT.id,
        officeId = DummyDataOffice.OFFICE.id,
        selectedShiftIds = listOf(204),
        seatNumber = 4,
        isEnabled = true,
        submissionSuccess = false
    )
}