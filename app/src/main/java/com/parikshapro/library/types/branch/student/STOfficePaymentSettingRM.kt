package com.parikshapro.library.types.branch.student

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 09-09-2026
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class STOfficePaymentSettingRM(
    val id: Int? = null,
    val officeId: Int? = null,
    val paymentType: String? = null,
    val amount: Double? = null,
    val seatAllocationId: Int? = null,
    val lockerAllocationId: Int? = null
) : Parcelable
