package com.parikshapro.library.types.students

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 28-08-2026
 *
 * Represents a student's seat allocation request (BOOKING, CHANGE, REMOVE) from the admin perspective.
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class OWSeatRequestRM(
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
    val updatedDate: String? = null,
    val student: StudentRM? = null // For UI enrichment
) : Parcelable
