package com.parikshapro.library.data.dummy.branch.student

import com.parikshapro.library.types.branch.student.STAllocatedOfficeRM
import com.parikshapro.library.types.branch.student.STAllocatedShiftRM
import com.parikshapro.library.types.branch.student.STPendingLockerRequestRM
import com.parikshapro.library.types.branch.student.STPendingSeatRequestRM
import com.parikshapro.library.types.branch.student.STStudentLockerAllocationRM
import com.parikshapro.library.types.branch.student.STStudentSeatAllocationRM
import com.parikshapro.library.types.branch.student.STTenantRM

/**
 * Created by AI Agent on 23-08-2026
 */
object STDummyDataTenant {

    val SHIFT_MORNING = STAllocatedShiftRM(
        id = 665,
        shiftName = "Morning",
        startTime = "06:00",
        endTime = "01:00",
        amountPerMonth = 600.0
    )

    val SHIFT_EVENING = STAllocatedShiftRM(
        id = 319,
        shiftName = "Evening",
        startTime = "13:00",
        endTime = "18:00",
        amountPerMonth = 600.0
    )

    val SHIFT_NIGHT = STAllocatedShiftRM(
        id = 389,
        shiftName = "Night",
        startTime = "18:00",
        endTime = "22:00",
        amountPerMonth = 450.0
    )

    val OFFICE_DEMO = STAllocatedOfficeRM(
        id = 96,
        name = "Demo Library",
        address = "Street 1, City Centre",
        shifts = listOf(SHIFT_MORNING, SHIFT_EVENING, SHIFT_NIGHT)
    )

    val OFFICE_CHANDA = STAllocatedOfficeRM(
        id = 275,
        name = "Chanda Library",
        address = "2nd Floor Dr Nashib Lal Complex Ramjaipal Road",
        shifts = listOf(
            STAllocatedShiftRM(481, "Shift 1", "06:01", "12:01", 500.0),
            STAllocatedShiftRM(482, "Shift 2", "12:05", "18:05", 600.0)
        )
    )

    val BASIC = STTenantRM(
        tenantId = "priya",
        organizationName = "Demo Library",
        emailId = "chanda@example.com",
        contact = "8587059090",
        whatsAppContact = "8587059090",
        address = null
    )

    val ALLOCATED = STTenantRM(
        tenantId = "demolib",
        organizationName = "Demo Library",
        emailId = "demo.library@example.com",
        contact = "5555555555",
        whatsAppContact = "5555555555",
        address = "Dwaraka, sect 23",
        seatAllocation = STStudentSeatAllocationRM(
            seatAllocationId = 2074,
            studentId = 2619,
            seatNumber = 23,
            validTo = "2025-09-29T18:30:00.000+0000",
            validFrom = "2025-09-01T18:30:00.000+0000",
            office = OFFICE_DEMO
        ),
        lockerAllocation = STStudentLockerAllocationRM(
            lockerAllocationId = 184,
            studentId = 2619,
            lockerNumber = 18,
            validTo = "2025-09-28T00:00:00.000+0000",
            validFrom = "2025-09-01T00:00:00.000+0000",
            office = OFFICE_DEMO.copy(shifts = null)
        )
    )

    val PENDING_JOIN = STTenantRM(
        tenantId = "pplpatna",
        organizationName = "ParikshaPro",
        emailId = "parikshaprolibrary@gmail.com",
        contact = "8252552819",
        whatsAppContact = "8252552819",
        address = "2nd Floor Dr Nashib Lal Complex Ramjaipal Road",
        pendingJoinRequest = true
    )

    val PENDING_SEAT = BASIC.copy(
        tenantId = "priya_seat",
        pendingSeatRequest = STPendingSeatRequestRM(
            id = 1,
            requestType = "BOOKING",
            status = "PENDING",
            requestedSeatNumber = 50,
            office = OFFICE_CHANDA
        )
    )

    val PENDING_LOCKER = BASIC.copy(
        tenantId = "priya_locker",
        pendingLockerRequest = STPendingLockerRequestRM(
            id = 1,
            requestType = "BOOKING",
            status = "PENDING",
            requestedLockerNumber = 50,
            office = OFFICE_CHANDA.copy(shifts = null)
        )
    )

    val FULL = ALLOCATED.copy(
        tenantId = "full_demo",
        pendingSeatRequest = STPendingSeatRequestRM(
            id = 2,
            requestType = "CHANGE",
            status = "PENDING",
            requestedSeatNumber = 25,
            office = OFFICE_DEMO
        ),
        pendingLockerRequest = STPendingLockerRequestRM(
            id = 2,
            requestType = "CHANGE",
            status = "PENDING",
            requestedLockerNumber = 20,
            office = OFFICE_DEMO.copy(shifts = null)
        )
    )

    val SEARCH_RESULT = STTenantRM(
        tenantId = "lib123",
        organizationName = "Common Library",
        emailId = "support@parikshapro.com",
        contact = "+91-8581,816,866",
        whatsAppContact = "+91-8581,816,866",
        address = "Shop No.3, Ali Sermik Nagar, Kurla,",
        city = "Mumbai",
        state = "Maharashtra",
        zipcode = "400070",
        country = "India",
        logoPath = "https://example.com/logo.png", // Placeholder
        isActive = true
    )

    val TENANTS = listOf(BASIC, ALLOCATED, PENDING_JOIN, PENDING_SEAT, PENDING_LOCKER, FULL, SEARCH_RESULT)
}