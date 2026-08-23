package com.parikshapro.library.ui.student.pages.dashboard.spaces

import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.seats.SeatAllocationRM

/**
 * Created by Niraj on 20-06-2026
 */

data class StudentSpaceLibraryRM(
    val id: Int,
    val name: String,
    val imageUrl: String? = null
)

data class StudentSpaceSeatAllocationRM(
    val allocation: SeatAllocationRM?,
    val pendingChange: StudentSpacePendingSeatChangeRM? = null,
    val isPendingRemove: Boolean = false
)

data class StudentSpacePendingSeatChangeRM(
    val officeName: String,
    val seatNumber: String,
    val shifts: List<String>
)

data class StudentSpaceLockerAllocationRM(
    val allocation: LockerAllocationRM?,
    val pendingChange: StudentSpacePendingLockerChangeRM? = null,
    val isPendingRemove: Boolean = false
)

data class StudentSpacePendingLockerChangeRM(
    val officeName: String,
    val lockerNumber: String
)

data class StudentSpaceRM(
    val library: StudentSpaceLibraryRM,
    val isPendingJoin: Boolean = false,
    val seatAllocation: StudentSpaceSeatAllocationRM? = null,
    val lockerAllocation: StudentSpaceLockerAllocationRM? = null
)

val dummySpaces = listOf(
    StudentSpaceRM(
        library = StudentSpaceLibraryRM(1, "Akash Libraries"),
        isPendingJoin = true
    ),
    StudentSpaceRM(
        library = StudentSpaceLibraryRM(2, "Akash Libraries"),
        seatAllocation = StudentSpaceSeatAllocationRM(
            allocation = SeatAllocationRM(
                seatAllocationId = 1,
                studentId = 1,
                officeId = 1,
                shiftId = "1,2",
                seatNumber = 2,
                validTo = null,
                validFrom = null,
                isActive = true,
                autoDeallocation = false
            )
        ),
        lockerAllocation = StudentSpaceLockerAllocationRM(
            allocation = LockerAllocationRM(
                lockerAllocationId = 1,
                studentId = 1,
                officeId = 1,
                lockerNumber = 13,
                validTo = null,
                validFrom = null,
                isActive = true
            )
        )
    ),
    StudentSpaceRM(
        library = StudentSpaceLibraryRM(3, "Allen Libraries"),
        seatAllocation = StudentSpaceSeatAllocationRM(
            allocation = SeatAllocationRM(
                seatAllocationId = 2,
                studentId = 1,
                officeId = 2,
                shiftId = "1,2",
                seatNumber = 7,
                validTo = null,
                validFrom = null,
                isActive = true,
                autoDeallocation = false
            ),
            pendingChange = StudentSpacePendingSeatChangeRM(
                officeName = "Ext2 Library",
                seatNumber = "21",
                shifts = listOf("Morning", "Evening")
            )
        ),
        lockerAllocation = StudentSpaceLockerAllocationRM(
            allocation = LockerAllocationRM(
                lockerAllocationId = 2,
                studentId = 1,
                officeId = 2,
                lockerNumber = 17,
                validTo = null,
                validFrom = null,
                isActive = true
            ),
            pendingChange = StudentSpacePendingLockerChangeRM(
                officeName = "Common Library",
                lockerNumber = "51"
            )
        )
    ),
    StudentSpaceRM(
        library = StudentSpaceLibraryRM(4, "Allen Libraries"),
        seatAllocation = StudentSpaceSeatAllocationRM(
            allocation = SeatAllocationRM(
                seatAllocationId = 3,
                studentId = 1,
                officeId = 2,
                shiftId = "1,2",
                seatNumber = 7,
                validTo = null,
                validFrom = null,
                isActive = true,
                autoDeallocation = false
            ),
            isPendingRemove = true
        ),
        lockerAllocation = StudentSpaceLockerAllocationRM(
            allocation = LockerAllocationRM(
                lockerAllocationId = 3,
                studentId = 1,
                officeId = 2,
                lockerNumber = 17,
                validTo = null,
                validFrom = null,
                isActive = true
            ),
            isPendingRemove = true
        )
    )
)
