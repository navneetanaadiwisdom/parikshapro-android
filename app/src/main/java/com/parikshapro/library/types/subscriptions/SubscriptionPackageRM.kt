package com.parikshapro.library.types.subscriptions

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 05-09-2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class SubscriptionPackageRM(
    val subscriptionId: Int,
    val planType: String,
    val price: Double?,
    val durationInDays: Int,
    val description: String?=null,
) : Parcelable {

    /*
    * "subscriptionId": 1,
    "planType": "FREE",
    "description": "FREE PLAN",
    "price": 0.00,
    "durationInDays": 90*/
}