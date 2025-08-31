package com.parikshapro.library.data.remote.api.parts.payments.dto


/**
 * Created by Niraj on 26-07-2025
 */
data class PaymentEditDto(
    val studentId: Int,
    val officeId: Int,
    val shiftId: String?,
    val seatNumber: Int? = null,
    val lockerNumber: Int? = null,
    val transactionId: String? = null,
    val transactionAmount: Double?,
    val paymentMode: String,
    val paymentDate: String?, // ISO 8601 string (e.g. 2025-07-26T10:30:00Z)
    val validFrom: String?,
    val validTo: String?,
    val paymentType: String
) {
}