package com.parikshapro.library.data.dummy.branch.owner

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestRM
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM

/**
 * Created by Niraj Agent on 29-08-2026
 */
object OWDummyDataSeatAllocation {

    val ALLOCATIONS = listOf(
        SeatAllocationRM(
            seatAllocationId = 1,
            studentId = 1459,
            officeId = 92,
            shiftId = "204,205",
            seatNumber = 1,
            validFrom = "2026-08-01T00:00:00.000+0000",
            validTo = "2026-08-31T23:59:59.000+0000",
            isActive = true,
            autoDeallocation = false
        ),
        SeatAllocationRM(
            seatAllocationId = 2,
            studentId = 1461,
            officeId = 92,
            shiftId = "204",
            seatNumber = 2,
            validFrom = "2026-08-15T00:00:00.000+0000",
            validTo = null,
            isActive = true,
            autoDeallocation = true
        ),
        SeatAllocationRM(
            seatAllocationId = 3,
            studentId = 1460,
            officeId = 92,
            shiftId = "205",
            seatNumber = 3,
            validFrom = "2026-08-10T00:00:00.000+0000",
            validTo = "2026-09-10T23:59:59.000+0000",
            isActive = true,
            autoDeallocation = false
        ),
        SeatAllocationRM(
            seatAllocationId = 4,
            studentId = 962,
            officeId = 96,
            shiftId = "665",
            seatNumber = 15,
            validFrom = "2026-08-20T00:00:00.000+0000",
            validTo = null,
            isActive = true,
            autoDeallocation = false
        )
    )

    val JOIN_REQUESTS = listOf(
        OWJoinLibraryRequestRM(
            id = 1,
            userId = 1459,
            tenantId = "priya",
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            student = DummyDataStudent.STUDENT.copy(
                id = 1459,
                firstName = "Sonu",
                lastName = "Nigam",
                emailId = "nigam@gmail.com",
                contact = "8581816866"
            )
        ),
        OWJoinLibraryRequestRM(
            id = 2,
            userId = 1460,
            tenantId = "priya",
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            student = DummyDataStudent.STUDENT.copy(
                id = 1460,
                firstName = "Jitendra",
                lastName = "",
                emailId = "nigam@gmail.com",
                contact = "8581816866"
            )
        ),
        OWJoinLibraryRequestRM(
            id = 3,
            userId = 1461,
            tenantId = "priya",
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            student = DummyDataStudent.STUDENT.copy(
                id = 1461,
                firstName = "Rama",
                lastName = "Gopi",
                emailId = "rama@gmail.com",
                contact = "9281816866"
            )
        ),
        OWJoinLibraryRequestRM(
            id = 4,
            userId = 1462,
            tenantId = "priya",
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            student = DummyDataStudent.STUDENT.copy(
                id = 1462,
                firstName = "Ramesh",
                lastName = "",
                emailId = "rameshg@gmail.com",
                contact = "7681816866"
            )
        )
    )

    val SEAT_REQUESTS = listOf(
        OWSeatRequestRM(
            id = 1,
            tenantId = "priya",
            studentId = 1462,
            requestType = DataConstants.SeatAllocationRequest.TYPE_BOOKING,
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            requestedSeatNumber = 10,
            requestedShiftId = "665",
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
        OWSeatRequestRM(
            id = 2,
            tenantId = "priya",
            studentId = 1459,
            requestType = DataConstants.SeatAllocationRequest.TYPE_CHANGE,
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            seatAllocationId = 1,
            currentSeatNumber = 1,
            currentShiftId = "204,205",
            currentOfficeId = 92,
            requestedSeatNumber = 5,
            requestedShiftId = "204",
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
        OWSeatRequestRM(
            id = 3,
            tenantId = "priya",
            studentId = 1460,
            requestType = DataConstants.SeatAllocationRequest.TYPE_REMOVE,
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            seatAllocationId = 3,
            currentSeatNumber = 3,
            currentShiftId = "205",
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

    val SEAT_REQUESTS_FOR_PREVIEW = listOf(
        OWSeatRequestRM(
            id = 1,
            tenantId = "priya",
            studentId = 1459,
            requestType = DataConstants.SeatAllocationRequest.TYPE_BOOKING,
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            requestedSeatNumber = 5,

            requestedShiftId = "204",
            requestedOfficeId = 92,

            currentSeatNumber = 1,
            currentShiftId = "205",
            currentOfficeId = 92,
            createdDate = "2026-08-28T10:00:00.000+0000",
            student = DummyDataStudent.STUDENT.copy(
                id = 1459,
                firstName = "Sonu",
                lastName = "Nigam",
                emailId = "nigam@gmail.com",
                contact = "8581816866"
            )
        )
    )
}
