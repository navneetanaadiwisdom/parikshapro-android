package com.parikshapro.library.types.subscription_pay

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 10-12-2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class SubscriptionPayPaymentPartRM(
    val transactionId: String,
    val paymentMode: String,
    val timestamp: Long,
    val currency: String,
    val amount: Int,
    val payableCurrency: String,
    val payableAmount: Int,
    val feeCurrency: String,
    val feeAmount: Int,
    val state: String,
    val errorCode: String?,
    val detailedErrorCode: String?
) : Parcelable {

}