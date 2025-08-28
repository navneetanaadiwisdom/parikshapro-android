package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.ui.pages.allocations.locker.edit.forms.LockerAllocationFormState
import com.parikshapro.library.ui.pages.allocations.seats.edit.forms.SeatAllocationFormState
import java.util.Date


/**
 * Created by Niraj on 27-08-2025
 */
object DummyDataLockerAllocation {

    val ALLOCATION = LockerAllocationRM(
        lockerAllocationId = 90,
        studentId = 962,
        officeId = 92,
        lockerNumber = 1,
        validTo = null,
        validFrom = null,
        isActive = true
    )

    val ALLOCATIONS = listOf(
        LockerAllocationRM(
            lockerAllocationId = 90,
            studentId = 962,
            officeId = 92,
            lockerNumber = 1,
            validTo = null,
            validFrom = null,
            isActive = true
        ),
        LockerAllocationRM(
            lockerAllocationId = 142,
            studentId = 1307,
            officeId = 92,
            lockerNumber = 6,
            validTo = "2025-09-16T18:30:00.000+0000",
            validFrom = "2025-08-26T18:30:00.000+0000",
            isActive = true
        )
    )

    val FORM_EDIT = LockerAllocationFormState(
//        office = DummyDataOffice.OFFICE,
        studentId = DummyDataStudent.STUDENT.id,
        officeId = DummyDataOffice.OFFICE.id,
        lockerNumber = 4,
        validFrom = Date(1717170600000),   // 2025-05-31T18:30:00.000+0000
        validTo = Date(1722297000000),     // 2025-06-29T18:30:00.000+0000
        isEnabled = true,
        submissionSuccess = false
    )
}