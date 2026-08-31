package com.parikshapro.library.types.branch.student

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 01-09-2026
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class STLockerRequestRM(
    val id: Int? = null,
    val tenantId: String? = null,
    val studentId: Int? = null,
    val requestType: String? = null, // ['BOOKING', 'CHANGE', 'REMOVE', 'CANCEL']
    val status: String? = null, // ['PENDING', 'APPROVED', 'REJECTED', 'CANCELLED']
    val currentLockerNumber: Int? = null,
    val currentOfficeId: Int? = null,
    val lockerAllocationId: Int? = null,
    val requestedLockerNumber: Int? = null,
    val requestedOfficeId: Int? = null,
    val validFrom: String? = null,
    val validTo: String? = null,
    val createdDate: String? = null,
    val updatedDate: String? = null
) : Parcelable
