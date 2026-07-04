package com.parikshapro.library.ui.student.pages.dashboard.spaces

/**
 * Created by Niraj on 20-06-2026
 */

data class StudentSpaceLibraryRM(
    val id: Int,
    val name: String,
    val imageUrl: String? = null
)

data class StudentSpaceSeatAllocationRM(
    val officeName: String,
    val seatNumber: String,
    val shifts: List<String>,
    val pendingChange: StudentSpacePendingSeatChangeRM? = null
)

data class StudentSpacePendingSeatChangeRM(
    val seatNumber: String,
    val shifts: List<String>
)

data class StudentSpaceLockerAllocationRM(
    val officeName: String,
    val lockerNumber: String,
    val pendingChange: StudentSpacePendingLockerChangeRM? = null
)

data class StudentSpacePendingLockerChangeRM(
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
            officeName = "Common Library",
            seatNumber = "2",
            shifts = listOf("Morning", "Evening")
        ),
        lockerAllocation = StudentSpaceLockerAllocationRM(
            officeName = "Ext2 Library",
            lockerNumber = "13"
        )
    ),
    StudentSpaceRM(
        library = StudentSpaceLibraryRM(3, "Allen Libraries"),
        seatAllocation = StudentSpaceSeatAllocationRM(
            officeName = "Andh Library",
            seatNumber = "7",
            shifts = listOf("Morning", "Evening"),
            pendingChange = StudentSpacePendingSeatChangeRM(
                seatNumber = "21",
                shifts = listOf("Morning", "Evening")
            )
        ),
        lockerAllocation = StudentSpaceLockerAllocationRM(
            officeName = "Andh Library",
            lockerNumber = "17",
            pendingChange = StudentSpacePendingLockerChangeRM(
                lockerNumber = "53"
            )
        )
    )
)
