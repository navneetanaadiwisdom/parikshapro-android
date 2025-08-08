package com.parikshapro.library.types.offices

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 26-07-2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
class OfficePaymentSettingRM(
    val id: Int,
//    val paymentId: Int?,
    val paymentType: String?,
    val amount: Double?
    ) : Parcelable {

    /*
    {
    "id": 176,
    "officeId": 92,
    "paymentType": "REGISTRATION_FEE",
    "amount": 300.00
}
    * */
}