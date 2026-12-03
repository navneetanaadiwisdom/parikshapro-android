package com.parikshapro.library.data.dummy.branch.student

import com.parikshapro.library.types.branch.student.STPaymentRM
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM

/**
 * Created by Niraj Agent on 08-09-2026
 */
object STDummyDataPayment {

    val ST_PAYMENT_1 = STPaymentRM(
        paymentId = 101,
        transactionId = "txn_seat_101",
        transactionAmount = 1000.0,
        paymentMode = "CASH",
        paymentDate = "2025-11-08T00:00:00.000+0000",
        studentId = 82,
        officeId = 1,
        shiftId = "2",
        seatNumber = 12,
        lockerNumber = null,
        validFrom = "2025-11-08T00:00:00.000+0000",
        validTo = "2025-12-08T00:00:00.000+0000",
        updatedDate = "2025-11-08T10:00:00.000+0000",
        createdDate = "2025-11-08T10:00:00.000+0000",
        isActive = true,
        year = 2025,
        month = 11,
        totalTransactionAmount = 10500.0,
        paymentType = "MONTHLY_FEE",
        studentName = "Ank Student",
        libraryName = "Gyanar Library",
        tenantId = "demolib",
        autoDeallocation = false,
        screenshotPath = null
    )

    val ST_PAYMENT_2 = STPaymentRM(
        paymentId = 104,
        transactionId = "txn_locker_104",
        transactionAmount = 500.0,
        paymentMode = "UPI",
        paymentDate = "2025-10-07T00:00:00.000+0000",
        studentId = 82,
        officeId = 1,
        shiftId = null,
        seatNumber = null,
        lockerNumber = 4,
        validFrom = "2025-10-07T00:00:00.000+0000",
        validTo = "2025-11-07T00:00:00.000+0000",
        updatedDate = "2025-10-07T10:00:00.000+0000",
        createdDate = "2025-10-07T10:00:00.000+0000",
        isActive = true,
        year = 2025,
        month = 10,
        totalTransactionAmount = 10500.0,
        paymentType = "LOCKER_FEE",
        studentName = "Ank Student",
        libraryName = "Gyanar Library",
        tenantId = "demolib",
        autoDeallocation = false,
        screenshotPath = null
    )

    val ST_PAYMENTS_LIST = listOf(ST_PAYMENT_1, ST_PAYMENT_2)

    val PENDING_PAYMENT_1 = STStudentPendingPaymentRM(
        officeName = "Common Library",
        seatNumber = 2,
        validFrom = "2026-09-11T00:00:00.000+0000",
        validTo = "2026-10-11T00:00:00.000+0000",
        payableAmount = 1000.0,
        officeId = 1,
        seatAllocationId = 2074,
        tenantId = "demolib",
        paymentType = "MONTHLY_FEE",
        paymentRequestId = 44
    )

    val PENDING_PAYMENT_2 = STStudentPendingPaymentRM(
        officeName = "Arv Library",
        seatNumber = 2,
        validTo = "2026-10-11T00:00:00.000+0000",
        payableAmount = 500.0,
        officeId = 2,
        seatAllocationId = 102,
        tenantId = "demolib"
    )

    val PENDING_PAYMENT_3 = STStudentPendingPaymentRM(
        officeName = "Gyan Library",
        seatNumber = 12,
        validTo = "2026-11-08T00:00:00.000+0000",
        payableAmount = 1000.0,
        officeId = 3,
        seatAllocationId = 103,
        tenantId = "demolib"
    )

    val PENDING_LOCKER_PAYMENT_1 = STStudentPendingPaymentRM(
        officeName = "Common Library",
        lockerNumber = 2,
        validFrom = "2026-09-11T00:00:00.000+0000",
        validTo = "2026-10-11T00:00:00.000+0000",
        payableAmount = 1000.0,
        officeId = 1,
        lockerAllocationId = 184,
        tenantId = "demolib",
        paymentType = "LOCKER_FEE",
        paymentRequestId = 15
    )

    val PENDING_LOCKER_PAYMENT_2 = STStudentPendingPaymentRM(
        officeName = "Arv Library",
        lockerNumber = 2,
        validTo = "2026-10-11T00:00:00.000+0000",
        payableAmount = 500.0,
        officeId = 2,
        lockerAllocationId = 202,
        tenantId = "demolib"
    )

    val PENDING_SEAT_PAYMENTS_LIST = listOf(PENDING_PAYMENT_1, PENDING_PAYMENT_2, PENDING_PAYMENT_3)

    val PENDING_LOCKER_PAYMENTS_LIST = listOf(PENDING_LOCKER_PAYMENT_1, PENDING_LOCKER_PAYMENT_2)
}
