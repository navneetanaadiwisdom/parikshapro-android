package com.parikshapro.library.types.subscriptions

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 10-12-2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class ClientPaymentRM(

    val clientPaymentId: Int,
    val razorpayOrderId: String?,
    val razorpayPaymentId: String?,
    val razorpaySignature: String?,
    val clientId: Int,
    val clientSubscriptionId: Int,
    val amount: Int,
    val paymentDate: String,          // ISO string, keep as String or parse to Date if needed
    val libraryPaymentStatus: String,
    val libraryPaymentMethod: String,
    val receipt: String?,
    val tenantId: String,
    val orderId: String,
    val transactionId: String

) : Parcelable {

}