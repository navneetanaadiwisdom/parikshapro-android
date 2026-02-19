package com.parikshapro.library.data.remote.api.parts.subscription_pay.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 08-12-2025
 */
@JsonClass(generateAdapter = true)
data class SubscriptionPayCreateOrderReqDto(var amount: Int, var userId: Int, var subscriptionId: Int, var tenantId: String)
/**
 * {
 *   "amount": 1000,
 *   "userId": 132,
 *   "subscriptionId": 2,
 *   "tenantId": "demolib"
 * }
 *
 */
/**
"description": "string",
"durationInDays": 0,
"planType": "FREE",
"price": 0,
"subscriptionId": 0
 */
