package com.parikshapro.library.types.branch.student

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 27-08-2026
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class STSeatRequestRM(
    val id: Int? = null,
    val tenantId: String? = null,
    val studentId: Int? = null,
    val requestType: String? = null, // ['BOOKING', 'CHANGE', 'REMOVE', 'CANCEL']
    val status: String? = null, // ['PENDING', 'APPROVED', 'REJECTED', 'CANCELLED']
    val currentSeatNumber: Int? = null,
    val currentShiftId: String? = null,
    val currentOfficeId: Int? = null,
    val seatAllocationId: Int? = null,
    val requestedSeatNumber: Int? = null,
    val requestedShiftId: String? = null,
    val requestedOfficeId: Int? = null,
    val validFrom: String? = null,
    val validTo: String? = null,
    val createdDate: String? = null,
    val updatedDate: String? = null
) : Parcelable
