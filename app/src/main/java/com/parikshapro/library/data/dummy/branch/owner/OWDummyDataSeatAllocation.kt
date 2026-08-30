package com.parikshapro.library.data.dummy.branch.owner

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.students.OWJoinLibraryRequestRM
import com.parikshapro.library.types.students.OWSeatRequestRM

/**
 * Created by Niraj Agent on 29-08-2026
 */
object OWDummyDataSeatAllocation {

    val JOIN_REQUESTS = listOf(
        OWJoinLibraryRequestRM(
            id = 1,
            userId = 1459,
            tenantId = "priya",
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            student = DummyDataStudent.STUDENT.copy(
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
            studentId = 962,
            requestType = DataConstants.SeatAllocationRequest.TYPE_BOOKING,
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            requestedSeatNumber = 50,
            requestedShiftId = "665",
            requestedOfficeId = 96,
            createdDate = "2026-08-28T10:00:00.000+0000",
            student = DummyDataStudent.STUDENT.copy(
                firstName = "Sonu",
                lastName = "Nigam",
                emailId = "nigam@gmail.com",
                contact = "8581816866"
            )
        ),
        OWSeatRequestRM(
            id = 2,
            tenantId = "priya",
            studentId = 962,
            requestType = DataConstants.SeatAllocationRequest.TYPE_CHANGE,
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            currentSeatNumber = 4,
            currentShiftId = "204",
            currentOfficeId = 92,
            requestedSeatNumber = 10,
            requestedShiftId = "205",
            requestedOfficeId = 92,
            createdDate = "2026-08-28T11:00:00.000+0000",
            student = DummyDataStudent.STUDENT.copy(
                firstName = "Jitendra",
                lastName = "",
                emailId = "nigam@gmail.com",
                contact = "8581816866"
            )
        ),
        OWSeatRequestRM(
            id = 3,
            tenantId = "priya",
            studentId = 962,
            requestType = DataConstants.SeatAllocationRequest.TYPE_REMOVE,
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            currentSeatNumber = 23,
            currentShiftId = "319",
            currentOfficeId = 96,
            createdDate = "2026-08-28T12:00:00.000+0000",
            student = DummyDataStudent.STUDENT.copy(
                firstName = "Ankit",
                lastName = "Singh",
                emailId = "ankit.singh@example.com",
                contact = "9876543210"
            )
        )
    )

    val SEAT_REQUESTS_FOR_PREVIEW = listOf(
        OWSeatRequestRM(
            id = 1,
            tenantId = "priya",
            studentId = 962,
            requestType = DataConstants.SeatAllocationRequest.TYPE_BOOKING,
            status = DataConstants.SeatAllocationRequest.STATUS_PENDING,
            requestedSeatNumber = 5,

            requestedShiftId = "204",
            requestedOfficeId = 92,

            currentSeatNumber = 2,
            currentShiftId = "205",
            currentOfficeId = 92,
            createdDate = "2026-08-28T10:00:00.000+0000",
            student = DummyDataStudent.STUDENT.copy(
                firstName = "Sonu",
                lastName = "Nigam",
                emailId = "nigam@gmail.com",
                contact = "8581816866"
            )
        )
    )
}
