package com.parikshapro.library.data.dummy.branch.student

import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM

/**
 * Created by Niraj Agent on 08-09-2026
 */
object STDummyDataPayment {

    val PENDING_PAYMENT_1 = STStudentPendingPaymentRM(
        officeName = "Common Library",
        seatNumber = 2,
        validTo = "2026-10-11T00:00:00.000+0000",
        payableAmount = 1000.0,
        officeId = 1,
        seatAllocationId = 2074,
        tenantId = "demolib"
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
        validTo = "2026-10-11T00:00:00.000+0000",
        payableAmount = 1000.0,
        officeId = 1,
        lockerAllocationId = 184,
        tenantId = "demolib"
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
