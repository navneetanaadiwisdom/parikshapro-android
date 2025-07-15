package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.students.StudentRM


/**
 * Created by Niraj on 10/07/2025
 */
object DummyDataPayment {

    val PAYMENT = PaymentRM(
        paymentId = 2140,
        transactionId = "pp_cash_a9d95489-c409-4494-a3e9-a2488451151e",
        transactionAmount = 400,
        paymentMode = "CASH",
        paymentDate = "2025-07-09T18:30:00.000+0000",
        studentId = 962,
        officeId = 92,
        shiftId = null,
        seatNumber = null,
        lockerNumber = null,
        validTo = "2025-06-29T18:30:00.000+0000",
        validFrom = "2025-05-31T18:30:00.000+0000",
        updatedDate = "2025-07-10T14:37:11.683+0000",
        createdDate = "2025-07-10T14:37:11.683+0000",
        isActive = true,
        year = 2025,
        month = 7,
        totalTransactionAmount = null,
        paymentType = "MONTHLY_FEE",
        studentName = "sd"
    )
}