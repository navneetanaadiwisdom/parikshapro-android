package com.parikshapro.library.data.remote.api.parts.subscription_pay.dto

import com.parikshapro.library.types.subscription_pay.SubscriptionPayOrderRM
import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 10-12-2025
 */
@JsonClass(generateAdapter = true)
data class SubscriptionPayCreateOrderDto(
    var orderResponse: SubscriptionPayOrderRM
) {
}