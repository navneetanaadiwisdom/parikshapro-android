package com.parikshapro.library.data.remote.api.parts.subscriptions.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 10-12-2025
 */
@JsonClass(generateAdapter = true)
data class ClientPaymentReqDto(
    val amount: Int,
    val libraryPaymentStatus: String,
    val transactionId: String?,
    val orderId: String,
    val libraryPaymentMethod: String,
    val clientSubscriptionId: Int,
    val tenantId: String
)