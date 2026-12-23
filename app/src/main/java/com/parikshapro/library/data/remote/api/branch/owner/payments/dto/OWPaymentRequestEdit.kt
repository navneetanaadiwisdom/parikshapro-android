package com.parikshapro.library.data.remote.api.branch.owner.payments.dto

import com.squareup.moshi.JsonClass

/**
 * Created by Niraj Agent on 26-09-2026
 */
@JsonClass(generateAdapter = true)
data class OWPaymentRequestEdit(
    val tenantId: String? = null,
    val studentId: Int? = null,
    val officeId: Int? = null,
    val transactionId: String? = null,
    val transactionAmount: Double? = null,
    val paymentMode: String? = null,
    val paymentDate: String? = null,
    val paymentType: String? = null,
    val screenshotPath: String? = null,
    val validFrom: String? = null,
    val validTo: String? = null
)
