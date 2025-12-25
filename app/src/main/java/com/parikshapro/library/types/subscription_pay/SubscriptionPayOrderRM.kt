package com.parikshapro.library.types.subscription_pay

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 10-12-2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class SubscriptionPayOrderRM(
    var orderId: String,
    var merchantOrderId: String,
    var state: String,
    var token: String,
    var expireAt: Long
) : Parcelable {
}