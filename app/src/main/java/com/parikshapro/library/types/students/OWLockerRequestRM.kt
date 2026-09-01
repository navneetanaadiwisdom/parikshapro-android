package com.parikshapro.library.types.students

import android.os.Parcelable
import com.parikshapro.library.data.DataConstants
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 01-09-2026
 *
 * Represents a student's locker allocation request (BOOKING, CHANGE, REMOVE) from the admin perspective.
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class OWLockerRequestRM(
    val id: Int? = null,
    val tenantId: String? = null,
    val studentId: Int? = null,
    /**
     * @see DataConstants.LockerAllocationRequest for types: [DataConstants.LockerAllocationRequest.TYPE_BOOKING], [DataConstants.LockerAllocationRequest.TYPE_CHANGE], etc.
     */
    val requestType: String? = null,
    /**
     * @see DataConstants.LockerAllocationRequest for statuses: [DataConstants.LockerAllocationRequest.STATUS_PENDING], [DataConstants.LockerAllocationRequest.STATUS_APPROVED], etc.
     */
    val status: String? = null,
    val currentLockerNumber: Int? = null,
    val currentOfficeId: Int? = null,
    val lockerAllocationId: Int? = null,
    val requestedLockerNumber: Int? = null,
    val requestedOfficeId: Int? = null,
    val validFrom: String? = null,
    val validTo: String? = null,
    val createdDate: String? = null,
    val updatedDate: String? = null,
    val student: StudentRM? = null // For UI enrichment
) : Parcelable
