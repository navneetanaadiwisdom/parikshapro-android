package com.parikshapro.library.data.dummy.branch.owner

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM

/**
 * Created by Niraj Agent on 01-09-2026
 */
object OWDummyDataLockerAllocation {

    val ALLOCATIONS = listOf(
        LockerAllocationRM(
            lockerAllocationId = 1,
            studentId = 1459,
            officeId = 92,
            lockerNumber = 1,
            validFrom = "2026-08-01T00:00:00.000+0000",
            validTo = "2026-08-31T23:59:59.000+0000",
            isActive = true
        ),
        LockerAllocationRM(
            lockerAllocationId = 3,
            studentId = 1460,
            officeId = 92,
            lockerNumber = 3,
            validFrom = "2026-08-01T00:00:00.000+0000",
            validTo = "2026-08-31T23:59:59.000+0000",
            isActive = true
        )
    )

    val LOCKER_REQUESTS = listOf(
        OWLockerRequestRM(
            id = 1,
            tenantId = "priya",
            studentId = 1462,
            requestType = DataConstants.SeatAllocationRequest.TYPE_BOOKING,
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            requestedLockerNumber = 10,
            requestedOfficeId = 96,
            createdDate = "2026-08-28T10:00:00.000+0000",
            student = DummyDataStudent.STUDENT.copy(
                id = 1462,
                firstName = "Ramesh",
                lastName = "",
                emailId = "rameshg@gmail.com",
                contact = "7681816866"
            )
        ),
        OWLockerRequestRM(
            id = 2,
            tenantId = "priya",
            studentId = 1459,
            requestType = DataConstants.SeatAllocationRequest.TYPE_CHANGE,
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            lockerAllocationId = 1,
            currentLockerNumber = 1,
            currentOfficeId = 92,
            requestedLockerNumber = 5,
            requestedOfficeId = 92,
            createdDate = "2026-08-28T11:00:00.000+0000",
            student = DummyDataStudent.STUDENT.copy(
                id = 1459,
                firstName = "Sonu",
                lastName = "Nigam",
                emailId = "nigam@gmail.com",
                contact = "8581816866"
            )
        ),
        OWLockerRequestRM(
            id = 3,
            tenantId = "priya",
            studentId = 1460,
            requestType = DataConstants.SeatAllocationRequest.TYPE_REMOVE,
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            lockerAllocationId = 3,
            currentLockerNumber = 3,
            currentOfficeId = 92,
            createdDate = "2026-08-28T12:00:00.000+0000",
            student = DummyDataStudent.STUDENT.copy(
                id = 1460,
                firstName = "Jitendra",
                lastName = "",
                emailId = "nigam@gmail.com",
                contact = "8581816866"
            )
        )
    )
}
