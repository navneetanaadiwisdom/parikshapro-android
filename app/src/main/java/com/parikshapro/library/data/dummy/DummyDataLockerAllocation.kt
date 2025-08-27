package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.seats.SeatAllocationRM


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
}