package com.parikshapro.library.data.remote.api.branch.student.payments.dto

import com.parikshapro.library.types.branch.student.STLastPaymentRM
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import com.squareup.moshi.JsonClass

/**
 * DTO for GET v1/student/pending/payment/seat
 */
@JsonClass(generateAdapter = true)
data class STPendingSeatPaymentDto(
    val officeName: String? = null,
    val officeId: Int? = null,
    val shiftIds: String? = null,
    val shiftName: String? = null,
    val payableAmount: Double? = null,
    val seatNumber: Int? = null,
    val validFrom: String? = null,
    val validTo: String? = null,
    val tenantId: String? = null,
    val paymentType: String? = null,
    val seatAllocationId: Int? = null,
    val paymentRequestId: Int? = null,
    val lastPayment: STLastPaymentRM? = null
) {
    fun toRM(): STStudentPendingPaymentRM = STStudentPendingPaymentRM(
        officeName = officeName,
        officeId = officeId,
        shiftIds = shiftIds,
        shiftName = shiftName,
        payableAmount = payableAmount,
        seatNumber = seatNumber,
        validFrom = validFrom,
        validTo = validTo,
        tenantId = tenantId,
        lastPayment = lastPayment,
        paymentType = paymentType,
        seatAllocationId = seatAllocationId,
        paymentRequestId = paymentRequestId
    )
}
