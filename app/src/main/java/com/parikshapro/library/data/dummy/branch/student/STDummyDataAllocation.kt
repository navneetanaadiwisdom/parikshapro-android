package com.parikshapro.library.data.dummy.branch.student

import com.parikshapro.library.types.branch.student.STStudentLockerAllocationRM
import com.parikshapro.library.types.branch.student.STStudentSeatAllocationRM
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.seats.SeatAllocationRM

/**
 * Created by Niraj Agent on 27-08-2026
 */
object STDummyDataAllocation {

    val SEAT_2074 = SeatAllocationRM(
        seatAllocationId = 2074,
        studentId = 2619,
        officeId = 96,
        shiftId = "665,319,389",
        seatNumber = 23,
        validFrom = "2025-09-01T18:30:00.000+0000",
        validTo = "2025-09-29T18:30:00.000+0000",
        isActive = true,
        autoDeallocation = false
    )

    val ST_SEAT_2074 = STStudentSeatAllocationRM(
        seatAllocationId = 2074,
        studentId = 2619,
        seatNumber = 23,
        validFrom = "2025-09-01T18:30:00.000+0000",
        validTo = "2025-09-29T18:30:00.000+0000",
        office = STDummyDataOffice.ST_OFFICE_96
    )

    val LOCKER_184 = LockerAllocationRM(
        lockerAllocationId = 184,
        studentId = 2619,
        officeId = 96,
        lockerNumber = 18,
        validFrom = "2025-09-01T00:00:00.000+0000",
        validTo = "2025-09-28T00:00:00.000+0000",
        isActive = true
    )

    val ST_LOCKER_184 = STStudentLockerAllocationRM(
        lockerAllocationId = 184,
        studentId = 2619,
        lockerNumber = 18,
        validFrom = "2025-09-01T00:00:00.000+0000",
        validTo = "2025-09-28T00:00:00.000+0000",
        office = STDummyDataOffice.ST_OFFICE_96.copy(shifts = null)
    )
}
