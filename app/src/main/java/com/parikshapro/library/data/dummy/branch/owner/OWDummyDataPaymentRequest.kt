package com.parikshapro.library.data.dummy.branch.owner

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM

/**
 * Created by Niraj Agent on 21-09-2026
 */
object OWDummyDataPaymentRequest {

    val PAYMENT_REQUESTS = listOf(
        OWPaymentRequestRM(
            kind = DataConstants.PaymentRequest.KIND_SEAT,
            id = 1,
            studentId = 1459,
            paymentType = "MONTHLY_FEE",
            status = "PENDING",
            transactionAmount = 500.0,
            paymentMode = "UPI",
            paymentDate = "2026-11-08T10:00:00.000+0000",
            validFrom = "2026-11-01T00:00:00.000+0000",
            validTo = "2026-11-30T23:59:59.000+0000",
            seatNumber = 7,
            shiftId = "Morning, Evening",
            student = DummyDataStudent.STUDENT.copy(
                id = 1459,
                firstName = "Sonu",
                lastName = "Nigam",
                emailId = "nigam@gmail.com",
                contact = "8581-816-866"
            )
        ),
        OWPaymentRequestRM(
            kind = DataConstants.PaymentRequest.KIND_SEAT,
            id = 2,
            studentId = 1460,
            paymentType = "MONTHLY_FEE",
            status = "PENDING",
            transactionAmount = 500.0,
            paymentMode = "UPI",
            paymentDate = "2026-11-08T11:00:00.000+0000",
            validFrom = "2026-11-01T00:00:00.000+0000",
            validTo = "2026-11-30T23:59:59.000+0000",
            seatNumber = 7,
            shiftId = "Morning, Evening",
            student = DummyDataStudent.STUDENT.copy(
                id = 1460,
                firstName = "Jitendra",
                lastName = "",
                emailId = "nigam@gmail.com",
                contact = "8581-816-866"
            )
        )
    )
}
