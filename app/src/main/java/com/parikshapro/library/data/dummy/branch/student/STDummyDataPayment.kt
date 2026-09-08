package com.parikshapro.library.data.dummy.branch.student

import com.parikshapro.library.types.branch.student.STStudentPendingSeatPaymentRM

/**
 * Created by Niraj Agent on 08-09-2026
 */
object STDummyDataPayment {

    val PENDING_PAYMENT_1 = STStudentPendingSeatPaymentRM(
        officeName = "Common Library",
        seatNumber = 2,
        validTo = "2026-10-11T00:00:00.000+0000",
        payableAmount = 1000.0,
        officeId = 1
    )

    val PENDING_PAYMENT_2 = STStudentPendingSeatPaymentRM(
        officeName = "Arv Library",
        seatNumber = 2,
        validTo = "2026-10-11T00:00:00.000+0000",
        payableAmount = 500.0,
        officeId = 2
    )

    val PENDING_PAYMENT_3 = STStudentPendingSeatPaymentRM(
        officeName = "Gyan Library",
        seatNumber = 12,
        validTo = "2026-11-08T00:00:00.000+0000",
        payableAmount = 1000.0,
        officeId = 3
    )

    val PENDING_SEAT_PAYMENTS_LIST = listOf(PENDING_PAYMENT_1, PENDING_PAYMENT_2, PENDING_PAYMENT_3)
}
