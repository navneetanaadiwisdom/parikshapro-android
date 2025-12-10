package com.parikshapro.library.types.subscription_pay

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 10-12-2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class SubscriptionPayPaymentRM(

    val orderId: String,
    val state: String,
    val currency: String,
    val amount: Int,
    val payableCurrency: String,
    val payableAmount: Int,
    val feeCurrency: String,
    val feeAmount: Int,
    val expireAt: Long,
    val paymentDetails: List<SubscriptionPayPaymentPartRM>?
) : Parcelable {
    fun getTransactionId(): String? {

        return paymentDetails?.firstOrNull()?.transactionId
    }

    fun getPaymentMethod(): String? {
        return paymentDetails?.firstOrNull()?.paymentMode
    }

}
