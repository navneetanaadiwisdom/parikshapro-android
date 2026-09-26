package com.parikshapro.library.data.remote.api.branch.student.payments.dto

import com.squareup.moshi.JsonClass

/**
 * Created by Niraj Agent on 26-09-2026
 */
@JsonClass(generateAdapter = true)
data class STPaymentRequestEdit(
    val tenantId: String? = null,
    val studentId: Int? = null,
    val seatAllocationId: Int? = null,
    val lockerAllocationId: Int? = null,
    val officeId: Int? = null,
    val seatNumber: Int? = null,
    val lockerNumber: Int? = null,
    val shiftId: String? = null,
    val validTo: String? = null,
    val validFrom: String? = null,
    val transactionId: String? = null,
    val transactionAmount: Double? = null,
    val paymentMode: String? = null,
    val paymentDate: String? = null,
    val paymentType: String? = null,
    val screenshotPath: String? = null,
    val status: String? = null
)
