package com.parikshapro.library.ui.pages.payments.edit.forms

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.payments.dto.PaymentEditDto
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.toIsoStringOrNull
import java.time.LocalDate
import java.util.Date


/**
 * Created by Niraj on 26-07-2025
 */
data class PaymentFormState(
    val studentId: Int? = null,
    val officeId: Int? = null,
    val shiftId: String? = null,
    val seatNumber: Int? = null,
    val lockerNumber: Int? = null,

    val transactionAmount: Double? = null,
    val paymentMode: String = DataConstants.Payment.MODE_CASH,
    val paymentDate: Date? = null,
    val validFrom: Date? = null,
    val validTo: Date? = null,
    val paymentType: String = DataConstants.Payment.TYPE_MONTHLY_FEE,

    val initialPaymentId: Int? = null,
    val initialStudentId: Int? =  null,

    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false,
) {


    fun isValid(): Boolean {
        return studentId != null &&
                officeId != null &&
                shiftId != null &&
                transactionAmount != null &&
                paymentDate != null &&
                validFrom != null &&
                validTo != null &&
                paymentType.isNotBlank()
    }

    fun isModified(payment: PaymentRM?): Boolean {
        return payment?.let {
            studentId != initialStudentId ||
            studentId != it.studentId ||
                    officeId != it.officeId ||
                    shiftId != it.shiftId ||
                    seatNumber != it.seatNumber ||
                    lockerNumber != it.lockerNumber ||
                    transactionAmount != it.transactionAmount ||
                    paymentMode != it.paymentMode ||
                    it.paymentDate.fromIsoToDateOrNull()?.time != paymentDate?.time ||
                    it.validFrom.fromIsoToDateOrNull()?.time != validFrom?.time ||
                    it.validTo.fromIsoToDateOrNull()?.time != validTo?.time ||
                    paymentType != it.paymentType
        } ?: true
    }

    fun bind(payment: PaymentRM): PaymentFormState {
        return copy(
            studentId = payment.studentId,
            officeId = payment.officeId,
            shiftId = payment.shiftId,
            seatNumber = payment.seatNumber,
            lockerNumber = payment.lockerNumber,
            transactionAmount = payment.transactionAmount,
            paymentMode = payment.paymentMode,
            paymentDate = payment.paymentDate.fromIsoToDateOrNull(),
            validFrom = payment.validFrom.fromIsoToDateOrNull(),
            validTo = payment.validTo.fromIsoToDateOrNull(),
            paymentType = payment.paymentType,
            initialPaymentId = payment.paymentId
        )
    }

    fun toDto(): PaymentEditDto {
        return PaymentEditDto(
            studentId = studentId!!,
            officeId = officeId!!,
            shiftId = shiftId!!,
            seatNumber = seatNumber,
            lockerNumber = lockerNumber,
            transactionAmount = transactionAmount?:0.0,
            paymentMode = paymentMode,
            paymentDate = paymentDate?.toIsoStringOrNull(),
            validFrom = validFrom?.toIsoStringOrNull(),
            validTo = validTo?.toIsoStringOrNull(),
            paymentType = paymentType
        )
    }
}