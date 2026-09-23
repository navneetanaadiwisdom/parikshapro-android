package com.parikshapro.library.types.branch.owner

import android.os.Parcelable
import com.parikshapro.library.types.students.StudentRM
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
     * @see com.parikshapro.library.data.DataConstants.LockerAllocationRequest for types: [com.parikshapro.library.data.DataConstants.LockerAllocationRequest.TYPE_BOOKING], [com.parikshapro.library.data.DataConstants.LockerAllocationRequest.TYPE_CHANGE], etc.
     */
    val requestType: String? = null,
    /**
     * @see com.parikshapro.library.data.DataConstants.LockerAllocationRequest for statuses: [com.parikshapro.library.data.DataConstants.LockerAllocationRequest.STATUS_PENDING], [com.parikshapro.library.data.DataConstants.LockerAllocationRequest.STATUS_APPROVED], etc.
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