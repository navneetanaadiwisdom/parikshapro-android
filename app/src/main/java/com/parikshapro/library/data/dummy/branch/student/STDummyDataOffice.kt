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
        id = 665,
        shiftName = "Morning",
        startTime = "06:00",
        endTime = "01:00",
        amountPerMonth = 600.0,
        isActive = true
    )

    val SHIFT_EVENING = ShiftRM(
        id = 319,
        shiftName = "Evening",
        startTime = "13:00",
        endTime = "18:00",
        amountPerMonth = 600.0,
        isActive = true
    )

    val SHIFT_NIGHT = ShiftRM(
        id = 389,
        shiftName = "Night",
        startTime = "18:00",
        endTime = "22:00",
        amountPerMonth = 450.0,
        isActive = true
    )

    val ST_SHIFT_MORNING = STAllocatedShiftRM(
        id = 665,
        shiftName = "Morning",
        startTime = "06:00",
        endTime = "01:00",
        amountPerMonth = 600.0
    )

    val ST_SHIFT_EVENING = STAllocatedShiftRM(
        id = 319,
        shiftName = "Evening",
        startTime = "13:00",
        endTime = "18:00",
        amountPerMonth = 600.0
    )

    val ST_SHIFT_NIGHT = STAllocatedShiftRM(
        id = 389,
        shiftName = "Night",
        startTime = "18:00",
        endTime = "22:00",
        amountPerMonth = 450.0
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
        shifts = listOf(SHIFT_MORNING, SHIFT_EVENING, SHIFT_NIGHT),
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

    val ST_OFFICE_96 = STAllocatedOfficeRM(
        id = 96,
        name = "Dummy Office 96",
        address = "Street 1, City Centre",
        shifts = listOf(ST_SHIFT_MORNING, ST_SHIFT_EVENING, ST_SHIFT_NIGHT)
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
