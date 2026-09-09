package com.parikshapro.library.data.remote.api.branch.student.payments.dto

import com.squareup.moshi.JsonClass

/**
 * Created by Niraj Agent on 09-09-2026
 */
@JsonClass(generateAdapter = true)
data class STPaymentRequest(
    val tenantId: String?,
    val studentId: Int?,
    val seatAllocationId: Int? = null,
    val lockerAllocationId: Int? = null,
    val officeId: Int?,
    val seatNumber: Int? = null,
    val lockerNumber: Int? = null,
    val shiftId: String? = null,
    val validTo: String?,
    val validFrom: String?,
    val transactionId: String?,
    val transactionAmount: Double?,
    val paymentMode: String?,
    val paymentDate: String?,
    val paymentType: String?,
    val screenshotPath: String?
)
