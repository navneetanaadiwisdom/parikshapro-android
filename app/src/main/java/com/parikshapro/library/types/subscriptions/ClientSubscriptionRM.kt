package com.parikshapro.library.types.subscriptions

import android.os.Parcelable
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize
import java.util.Date


/**
 * Created by Niraj on 05-09-2025
 */

@Parcelize
@JsonClass(generateAdapter = true)
class ClientSubscriptionRM (
    val clientId: Int,
    val clientSubscriptionId: Int,
    val endDate: String,
    val startDate: String,
    val subscriptionDto: SubscriptionPackageRM? = null,
    val subscriptionId: Int,
    val tenantId: String
) : Parcelable {
    fun getEndDateValue(): Date? {

        return endDate.fromIsoToDateOrNull()
    }
    fun isActive(): Boolean {
        val end = getEndDateValue() ?: return false
        return end.after(Date())   // true if endDate > now
    }
}