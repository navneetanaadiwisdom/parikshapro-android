package com.parikshapro.library.types.locker

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 8/07/2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class LockerAllocationRM(
    val lockerAllocationId: Int,
    val studentId: Int,
    val officeId: Int,
    val lockerNumber: Int,
    val validTo: String?,     // Use `LocalDateTime?` if you're using time API
    val validFrom: String?,
    val isActive: Boolean
) : Parcelable