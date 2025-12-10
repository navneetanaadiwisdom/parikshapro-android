package com.parikshapro.library.data.remote.api.parts.subscription_pay.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 08-12-2025
 */
@JsonClass(generateAdapter = true)
data class SubscriptionPayCreateOrderReqDto(var amount: Int)

/**
"description": "string",
"durationInDays": 0,
"planType": "FREE",
"price": 0,
"subscriptionId": 0
 */
