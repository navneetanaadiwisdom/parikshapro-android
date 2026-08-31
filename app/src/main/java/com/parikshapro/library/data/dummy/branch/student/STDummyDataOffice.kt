package com.parikshapro.library.data.dummy.branch.student

import com.parikshapro.library.types.branch.student.STAllocatedOfficeRM
import com.parikshapro.library.types.branch.student.STAllocatedShiftRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM

/**
 * Created by Niraj Agent on 27-08-2026
 */
object STDummyDataOffice {

    val SHIFT_MORNING = ShiftRM(
        id = 204,
        shiftName = "Morning",
        startTime = "06:53",
        endTime = "10:53",
        amountPerMonth = 400.0,
        isActive = true
    )

    val SHIFT_EVENING = ShiftRM(
        id = 205,
        shiftName = "Evening",
        startTime = "23:25",
        endTime = "17:25",
        amountPerMonth = 400.0,
        isActive = true
    )

    val SHIFT_NIGHT = ShiftRM(
        id = 336,
        shiftName = "Night",
        startTime = "15:51",
        endTime = "20:52",
        amountPerMonth = 400.0,
        isActive = true
    )

    val ST_SHIFT_MORNING = STAllocatedShiftRM(
        id = 204,
        shiftName = "Morning",
        startTime = "06:53",
        endTime = "10:53",
        amountPerMonth = 400.0
    )

    val ST_SHIFT_EVENING = STAllocatedShiftRM(
        id = 205,
        shiftName = "Evening",
        startTime = "23:25",
        endTime = "17:25",
        amountPerMonth = 400.0
    )

    val ST_SHIFT_NIGHT = STAllocatedShiftRM(
        id = 336,
        shiftName = "Night",
        startTime = "15:51",
        endTime = "20:52",
        amountPerMonth = 400.0
    )

    val OFFICE_92 = OfficeRM(
        id = 92,
        name = "Paheli Library",
        address = "Street 1, City Centre",
        city = "Patna",
        state = "Bihar",
        country = "India",
        zipcode = "800001",
        officeManager = "Manager Name",
        totalSeat = 100,
        totalLocker = 50,
        shiftIds = listOf(204, 205, 336),
        shifts = listOf(SHIFT_MORNING, SHIFT_EVENING, SHIFT_NIGHT),
        registrationFee = 500.0,
        lockerFee = 200.0,
        isActive = true
    )

    val OFFICE_96 = OfficeRM(
        id = 96,
        name = "Dummy Office 96",
        address = "Street 1, City Centre",
        city = "Patna",
        state = "Bihar",
        country = "India",
        zipcode = "800001",
        officeManager = "Manager Name",
        totalSeat = 100,
        totalLocker = 50,
        shiftIds = listOf(665, 319, 389),
        shifts = listOf(
            ShiftRM(665, "Morning", "06:00", "01:00", 600.0, true),
            ShiftRM(319, "Evening", "13:00", "18:00", 600.0, true),
            ShiftRM(389, "Night", "18:00", "22:00", 450.0, true)
        ),
        registrationFee = 500.0,
        lockerFee = 200.0,
        isActive = true
    )

    val OFFICE_275 = OfficeRM(
        id = 275,
        name = "Chanda Library",
        address = "2nd Floor Dr Nashib Lal Complex Ramjaipal Road",
        city = "Patna",
        state = "Bihar",
        country = "India",
        zipcode = "800008",
        officeManager = "Manager Chanda",
        totalSeat = 80,
        totalLocker = 40,
        shiftIds = listOf(481, 482),
        shifts = listOf(
            ShiftRM(481, "Shift 1", "06:01", "12:01", 500.0, true),
            ShiftRM(482, "Shift 2", "12:05", "18:05", 600.0, true)
        ),
        registrationFee = 400.0,
        lockerFee = 150.0,
        isActive = true
    )

    val ST_OFFICE_92 = STAllocatedOfficeRM(
        id = 92,
        name = "Paheli Library",
        address = "Street 1, City Centre",
        shifts = listOf(ST_SHIFT_MORNING, ST_SHIFT_EVENING, ST_SHIFT_NIGHT)
    )

    val ST_OFFICE_96 = STAllocatedOfficeRM(
        id = 96,
        name = "Dummy Office 96",
        address = "Street 1, City Centre",
        shifts = listOf(
            STAllocatedShiftRM(665, "Morning", "06:00", "01:00", 600.0),
            STAllocatedShiftRM(319, "Evening", "13:00", "18:00", 600.0),
            STAllocatedShiftRM(389, "Night", "18:00", "22:00", 450.0)
        )
    )

    val ST_OFFICE_275 = STAllocatedOfficeRM(
        id = 275,
        name = "Chanda Library",
        address = "2nd Floor Dr Nashib Lal Complex Ramjaipal Road",
        shifts = listOf(
            STAllocatedShiftRM(481, "Shift 1", "06:01", "12:01", 500.0),
            STAllocatedShiftRM(482, "Shift 2", "12:05", "18:05", 600.0)
        )
    )
}
