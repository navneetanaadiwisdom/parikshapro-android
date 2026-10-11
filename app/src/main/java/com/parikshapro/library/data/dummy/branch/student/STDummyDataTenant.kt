package com.parikshapro.library.data.dummy.branch.student

import com.parikshapro.library.types.branch.student.STPendingLockerRequestRM
import com.parikshapro.library.types.branch.student.STPendingSeatRequestRM
import com.parikshapro.library.types.branch.student.STTenantRM

/**
 * Created by Niraj Agent on 23-08-2026
 */
object STDummyDataTenant {

    val BASIC = STTenantRM(
        tenantId = "priya",
        organizationName = "Priya Library",
        emailId = "priya@example.com",
        contact = "8587059090",
        whatsAppContact = "8587059090",
        address = "Patna City",
        city = "Patna",
        state = "Bihar",
        zipcode = "800008",
        country = "India",
        isActive = true
    )

    val ALLOCATED = STTenantRM(
        tenantId = "demolib",
        organizationName = "Dummy Demo Library",
        emailId = "demo.library@example.com",
        contact = "5555555555",
        whatsAppContact = "5555555555",
        address = "Street 1, City Centre",
        city = "Patna",
        state = "Bihar",
        zipcode = "800001",
        country = "India",
        isActive = true,
        seatAllocation = STDummyDataAllocation.ST_SEAT_2074,
        lockerAllocation = STDummyDataAllocation.ST_LOCKER_184
    )

    val PENDING_JOIN = STTenantRM(
        tenantId = "pplpatna",
        organizationName = "ParikshaPro",
        emailId = "parikshaprolibrary@gmail.com",
        contact = "8252552819",
        whatsAppContact = "8252552819",
        address = "2nd Floor Dr Nashib Lal Complex Ramjaipal Road",
        city = "Patna",
        state = "Bihar",
        zipcode = "800008",
        country = "India",
        isActive = true,
        pendingJoinRequest = true
    )

    val PENDING_SEAT = BASIC.copy(
        tenantId = "priya_seat",
        organizationName = "Priya Seat Library",
        pendingSeatRequest = STPendingSeatRequestRM(
            id = 1,
            requestType = "BOOKING",
            status = "PENDING",
            requestedSeatNumber = 50,
            office = STDummyDataOffice.ST_OFFICE_275
        )
    )

    val PENDING_LOCKER = BASIC.copy(
        tenantId = "priya_locker",
        organizationName = "Priya Locker Library",
        pendingLockerRequest = STPendingLockerRequestRM(
            id = 1,
            requestType = "BOOKING",
            status = "PENDING",
            requestedLockerNumber = 50,
            office = STDummyDataOffice.ST_OFFICE_275.copy(shifts = null)
        )
    )

    val FULL = ALLOCATED.copy(
        tenantId = "full_demo",
        organizationName = "Full Demo Library",
        pendingSeatRequest = STPendingSeatRequestRM(
            id = 2,
            requestType = "CHANGE",
            status = "PENDING",
            requestedSeatNumber = 25,
            office = STDummyDataOffice.ST_OFFICE_96
        ),
        pendingLockerRequest = STPendingLockerRequestRM(
            id = 2,
            requestType = "CHANGE",
            status = "PENDING",
            requestedLockerNumber = 20,
            office = STDummyDataOffice.ST_OFFICE_96.copy(shifts = null)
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

    val PENDING_PAYMENT = SEARCH_RESULT.copy(
        tenantId = "common_lib",
        organizationName = "Common Library",
        amountDue = 1000.0,
        pendingPayment = true
    )

    val TENANTS = listOf(BASIC, ALLOCATED,SEARCH_RESULT, PENDING_JOIN, PENDING_PAYMENT, PENDING_SEAT, PENDING_LOCKER, FULL)
}
