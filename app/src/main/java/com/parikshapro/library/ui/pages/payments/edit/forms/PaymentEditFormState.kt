package com.parikshapro.library.ui.pages.payments.edit.forms

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.payments.dto.PaymentEditDto
import com.parikshapro.library.types.offices.OfficePaymentSettingRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.toIsoStringOrNull
import timber.log.Timber
import java.util.Date
import java.util.UUID


/**
 * Created by Niraj on 26-07-2025
 */
data class PaymentEditFormState(
    val studentId: Int? = null,
    val officeId: Int? = null,
    val shiftId: String? = null,
    val seatNumber: Int? = null,
    val lockerNumber: Int? = null,

    val selectedShiftIds: List<Int> = emptyList(),
    val transactionAmount: Double? = null,
    val transactionId: String? = null,
    val paymentMode: String = DataConstants.Payment.MODE_CASH,
    val paymentDate: Date? = null,
    val validFrom: Date? = null,
    val validTo: Date? = null,
    val paymentType: String = DataConstants.Payment.TYPE_MONTHLY_FEE,
    val office: OfficeRM? = null,

    val paymentTypeSettings: Map<String, OfficePaymentSettingRM> = mapOf(),

    val initialPaymentId: Int? = null,
    val initialStudentId: Int? = null,

    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false,
) {


    fun isValid(): Boolean {
        val isMonthlyFee = paymentType == DataConstants.Payment.TYPE_MONTHLY_FEE
        val isLockerFee = paymentType == DataConstants.Payment.TYPE_LOCKER_FEE
        val isRegFee = paymentType == DataConstants.Payment.TYPE_REGISTRATION_FEE

        val hasShifts = selectedShiftIds.isNotEmpty() || !shiftId.isNullOrBlank()
        val hasLocker = lockerNumber != null

        val isEdit = initialPaymentId != null
        val allocValid = (isMonthlyFee && hasShifts) || (isLockerFee && hasLocker) || isRegFee || isEdit

        Timber.d("#paymentEdit isValid: alloc: $allocValid (type=$paymentType, hasShifts=$hasShifts, hasLocker=$hasLocker, isReg=$isRegFee, isEdit=$isEdit)")

        Timber.d("#paymentEdit isValid: transactionAmount: ${transactionAmount != null}")
        Timber.d(
            "#paymentEdit isValid: transaction: ${
                ((transactionId != null && paymentMode == DataConstants.Payment.MODE_UPI) || paymentMode == DataConstants.Payment.MODE_CASH)
            }"
        )
        Timber.d("#paymentEdit isValid: paymentDate: ${paymentDate != null}")
        Timber.d(
            "#paymentEdit isValid: Valid: ${
                (paymentType != DataConstants.Payment.TYPE_REGISTRATION_FEE && (validFrom != null &&
                        validTo != null))
            }"
        )
        Timber.d("#paymentEdit isValid: paymentType: ${paymentType.isNotBlank()}")

        val hasTransaction = ((transactionId != null && paymentMode == DataConstants.Payment.MODE_UPI) || paymentMode == DataConstants.Payment.MODE_CASH)
        val hasPeriod = (paymentType == DataConstants.Payment.TYPE_REGISTRATION_FEE || (validFrom != null && validTo != null))

        return studentId != null &&
                officeId != null &&
                allocValid &&
                transactionAmount != null &&
                hasTransaction &&
                paymentDate != null &&
                hasPeriod &&
                paymentType.isNotBlank()
    }

    fun isModified(payment: PaymentRM?): Boolean {
        var ismodified =  payment?.let {
            studentId != it.studentId ||
                    officeId != it.officeId ||
                    shiftId != it.shiftId ||
                    seatNumber != it.seatNumber ||
                    lockerNumber != it.lockerNumber ||
                    transactionAmount != it.transactionAmount ||
                    transactionId != it.transactionId ||
                    paymentMode != it.paymentMode ||
                    it.paymentDate.fromIsoToDateOrNull()?.time != paymentDate?.time ||
                    it.validFrom.fromIsoToDateOrNull()?.time != validFrom?.time ||
                    it.validTo.fromIsoToDateOrNull()?.time != validTo?.time ||
                    paymentType != it.paymentType
        } ?: true
        Timber.d("#paymentEdit isModified, ${ismodified}")

        return ismodified
    }

    fun bind(payment: PaymentRM): PaymentEditFormState {
        Timber.d("#paymentEdit bind: ${payment.paymentId}, ${payment.transactionAmount}")

        return copy(
            studentId = payment.studentId,
            officeId = payment.officeId,
            shiftId = payment.shiftId,
            selectedShiftIds = payment.getShiftIds(),
            seatNumber = payment.seatNumber,
            lockerNumber = payment.lockerNumber,
            transactionAmount = payment.transactionAmount,
            transactionId = payment.transactionId,
            paymentMode = payment.paymentMode,
            paymentDate = payment.paymentDate.fromIsoToDateOrNull(),
            validFrom = payment.validFrom.fromIsoToDateOrNull(),
            validTo = payment.validTo.fromIsoToDateOrNull(),
            paymentType = payment.paymentType,
            initialPaymentId = payment.paymentId
        )
    }

    fun bindStudent(student: StudentRM): PaymentEditFormState {
        return copy(
            studentId = student.id,
//            officeId = student.officeId,
            shiftId = student.seatAllocation?.shiftId,
            selectedShiftIds = student.seatAllocation?.getShiftIds() ?: emptyList(),
            seatNumber = student.seatAllocation?.seatNumber,
            lockerNumber = student.lockerAllocation?.lockerNumber,
//            transactionAmount = transactionAmount.transactionAmount,
//            paymentMode = payment.paymentMode,
//            paymentDate = payment.paymentDate.fromIsoToDateOrNull(),
//            validFrom = payment.validFrom.fromIsoToDateOrNull(),
//            validTo = payment.validTo.fromIsoToDateOrNull(),
//            paymentType = payment.paymentType,
//            initialPaymentId = payment.paymentId
        ).updateAmountForPaymentTypeInternal(
            paymentType
        )
    }

    fun bindOffice(office: OfficeRM?): PaymentEditFormState {

        val result = copy(
            office = office,
            officeId = office?.id
        )
        Timber.d("#101 bindOffice: ${result}")
        return result

    }

    fun toDto(): PaymentEditDto {
        return PaymentEditDto(
            studentId = studentId!!,
            officeId = officeId!!,
            shiftId = shiftId,
            seatNumber = seatNumber,
            lockerNumber = lockerNumber,
            transactionAmount = transactionAmount ?: 0.0,
            transactionId = if (paymentMode == DataConstants.Payment.MODE_UPI) transactionId else if (paymentMode == DataConstants.Payment.MODE_CASH) "pp_cash_${UUID.randomUUID()}" else null,
            paymentMode = paymentMode,
            paymentDate = paymentDate?.toIsoStringOrNull(),
            validFrom = validFrom?.toIsoStringOrNull(),
            validTo = validTo?.toIsoStringOrNull(),
            paymentType = paymentType
        )
    }

    fun addPaymentSetting(setting: OfficePaymentSettingRM): PaymentEditFormState {
        val updated =
            copy(paymentTypeSettings = paymentTypeSettings + (setting.paymentType!! to setting))

        if (paymentType == setting.paymentType) {
            return updated.updateAmountForPaymentTypeInternal(paymentType)
        }
        return updated

    }


    fun bindSettings(paymentTypeSettings: Map<String, OfficePaymentSettingRM>): PaymentEditFormState {
        return copy(paymentTypeSettings = paymentTypeSettings).updateAmountForPaymentTypeInternal(
            paymentType
        )
    }


    fun updateAmountForPaymentType(paymentType: String): PaymentEditFormState {
        return updateAmountForPaymentTypeInternal(paymentType)
    }

    private fun updateAmountForPaymentTypeInternal(paymentType: String): PaymentEditFormState {
        Timber.d("#101 updateAmountForPaymentTypeInternal 1: ${paymentType}")
        if (paymentType == DataConstants.Payment.TYPE_MONTHLY_FEE) {
            if (office == null) return this
            val result = copy(
                transactionAmount = selectedShiftIds.sumOf { sId ->
                    office.shifts?.firstOrNull { it.id == sId }?.amountPerMonth ?: 0.0
                })

            Timber.d("#101 updateAmountForPaymentTypeInternal 2: ${result.transactionAmount} ${office}")
            return result
        }
        val setting = paymentTypeSettings[paymentType]
        if (setting != null) {
            return copy(transactionAmount = setting.amount)
        }
        return this
    }
}
