package com.parikshapro.library.data.dummy

import com.parikshapro.library.data.remote.api.parts.payments.dto.PaymentEditDto
import com.parikshapro.library.types.allocations.PaymentHistoryRM
import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.pages.payments.create.forms.PaymentCreateFormState
import com.parikshapro.library.ui.pages.payments.edit.forms.PaymentEditFormState
import java.util.Date


/**
 * Created by Niraj on 10/07/2025
 */
object DummyDataPayment {

    val PAYMENT = PaymentRM(
        paymentId = 2140,
        transactionId = "pp_cash_a9d95489-c409-4494-a3e9-a2488451151e",
        transactionAmount = 400.0,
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

    val FORM_EDIT = PaymentCreateFormState(
        studentId = 962,
        officeId = 92,
        shiftId = null,
        seatNumber = null,
        lockerNumber = null,
        transactionAmount = 400.0,
        paymentMode = "UPI",
        paymentDate = Date(1720559400000), // 2025-07-09T18:30:00.000+0000
        validFrom = Date(1717170600000),   // 2025-05-31T18:30:00.000+0000
        validTo = Date(1722297000000),     // 2025-06-29T18:30:00.000+0000
        paymentType = "MONTHLY_FEE",
        initialPaymentId = 2140,
        isEnabled = true,
        submissionSuccess = false
    )

    val FORM_EDIT_STATE = PaymentEditFormState(
        studentId = 962,
        officeId = 92,
        shiftId = null,
        seatNumber = null,
        lockerNumber = null,
        transactionAmount = 400.0,
        paymentMode = "UPI",
        paymentDate = Date(1720559400000), // 2025-07-09T18:30:00.000+0000
        validFrom = Date(1717170600000),   // 2025-05-31T18:30:00.000+0000
        validTo = Date(1722297000000),     // 2025-06-29T18:30:00.000+0000
        paymentType = "MONTHLY_FEE",
        initialPaymentId = 2140,
        isEnabled = true,
        submissionSuccess = false
    )


//        PaymentEditDto(
////        paymentId = 2140,
//        transactionAmount = 400,
//        paymentMode = "CASH",
//        paymentDate = "2025-07-09T18:30:00.000+0000",
//        studentId = 962,
//        officeId = 92,
//        shiftId = null,
//        seatNumber = null,
//        lockerNumber = null,
//        validFrom = "2025-05-31T18:30:00.000+0000",
//        validTo = "2025-06-29T18:30:00.000+0000",
//        paymentType = "MONTHLY_FEE"
//    )

    val PENDING_PAYMENT = StudentPendingPaymentRM(
        id = 962,
        firstName = "An",
        middleName = null,
        lastName = "",
        emailId = "an@dk.co",
        gender = "MALE",
        whatsAppContact = null,
        address = "",
        city = "",
        state = "Lakshadweep",
        country = "India",
        zipcode = "",
        studentName = "An ",
        contact = "8393989487",
        officeName = "dsds",
        officeId = 92,
        shiftIds = "205",
        shiftName = "ewd",
        transactionAmount = 400.0,
        seatNumber = 6,
        lockerNumber = null,
        validFrom = "2025-05-31T18:30:00.000+0000",
        validTo = "2025-06-29T18:30:00.000+0000",
        paymentId = 2140,
        amountDue = 400.0,
        paymentMode = "CASH",
        transactionId = "pp_cash_a9d95489-c409-4494-a3e9-a2488451151e",
        paymentDate = "2025-07-09T18:30:00.000+0000",
        createdDate = "2025-07-10T14:37:11.683+0000",
        updatedDate = "2025-07-10T14:37:11.683+0000",
        paymentType = "MONTHLY_FEE",
        bloodGroup = "A+",
        guardianName = "jsk",
        guardianEmergencyContact = "8393989487",
        registrationDate = "2025-06-02T18:30:00.000+0000",
        exam = "BA",
        educationalQualification = "Baceg",
        relation = "f"
    )

    val PENDING_LOCKER_PAYMENT = StudentPendingPaymentRM(
        id = 962,
        firstName = "An",
        middleName = null,
        lastName = "",
        emailId = "an@dk.co",
        gender = "MALE",
        whatsAppContact = null,
        address = "",
        city = "",
        state = "Lakshadweep",
        country = "India",
        zipcode = "",
        studentName = "An ",
        contact = "8393989487",
        officeName = "dsds",
        officeId = 92,
        shiftIds = null,
        shiftName = null,
        transactionAmount = 400.0,
        seatNumber = null,
        lockerNumber = 6,
        validFrom = "2025-05-31T18:30:00.000+0000",
        validTo = "2025-06-29T18:30:00.000+0000",
        paymentId = 2140,
        amountDue = 400.0,
        paymentMode = "CASH",
        transactionId = "pp_cash_a9d95489-c409-4494-a3e9-a2488451151e",
        paymentDate = "2025-07-09T18:30:00.000+0000",
        createdDate = "2025-07-10T14:37:11.683+0000",
        updatedDate = "2025-07-10T14:37:11.683+0000",
        paymentType = "MONTHLY_FEE",
        bloodGroup = "A+",
        guardianName = "jsk",
        guardianEmergencyContact = "8393989487",
        registrationDate = "2025-06-02T18:30:00.000+0000",
        exam = "BA",
        educationalQualification = "Baceg",
        relation = "f"
    )

    val PAYMENT_HISTORY = PaymentHistoryRM(
        id = 1,
        officeId = 10,
        shiftId = "dsdse, tyte",
        seatNumber = 1,
        lockerNumber = null,
        studentId = 100,
        paymentId = 200,
        allocationDate = "2025-08-01",
        transactionId = "pp_cash_b7dac487-ad53-4195-b87a-d33768e0d3fa",
        transactionAmount = 800.0,
        paymentMode = "CASH",
        paymentDate = "Aug 25, 2025",
        validTo = "Aug 26, 2025",
        validFrom = "Aug 3, 2025",
        createdDate = null,
        updatedDate = null,
        paymentType = "ONE_TIME"
    )

}