package com.parikshapro.library.data.remote.api.branch.student.payments.dto

import com.parikshapro.library.types.branch.student.STLastPaymentRM
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import com.squareup.moshi.JsonClass

/**
 * DTO for GET v1/student/pending/payment/locker
 */
@JsonClass(generateAdapter = true)
data class STPendingLockerPaymentDto(
    val officeName: String? = null,
    val officeId: Int? = null,
    val payableAmount: Double? = null,
    val lockerNumber: Int? = null,
    val validFrom: String? = null,
    val validTo: String? = null,
    val tenantId: String? = null,
    val paymentType: String? = null,
    val lockerAllocationId: Int? = null,
    val paymentRequestId: Int? = null,
    val lastPayment: STLastPaymentRM? = null
) {
    fun toRM(): STStudentPendingPaymentRM = STStudentPendingPaymentRM(
        officeName = officeName,
        officeId = officeId,
        payableAmount = payableAmount,
        lockerNumber = lockerNumber,
        validFrom = validFrom,
        validTo = validTo,
        tenantId = tenantId,
        lastPayment = lastPayment,
        paymentType = paymentType,
        lockerAllocationId = lockerAllocationId,
        paymentRequestId = paymentRequestId
    )
}
