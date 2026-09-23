package com.parikshapro.library.types.branch.owner

import android.os.Parcelable
import com.parikshapro.library.types.students.StudentRM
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
    /**
     * @see com.parikshapro.library.data.DataConstants.SeatAllocationRequest for types: [com.parikshapro.library.data.DataConstants.SeatAllocationRequest.TYPE_BOOKING], [com.parikshapro.library.data.DataConstants.SeatAllocationRequest.TYPE_CHANGE], etc.
     */
    val requestType: String? = null,
    /**
     * @see com.parikshapro.library.data.DataConstants.SeatAllocationRequest for statuses: [com.parikshapro.library.data.DataConstants.SeatAllocationRequest.STATUS_PENDING], [com.parikshapro.library.data.DataConstants.SeatAllocationRequest.STATUS_APPROVED], etc.
     */
    val status: String? = null,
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
) : Parcelable {

    fun getRequestedShiftIds(): List<Int> {
        return requestedShiftId?.split(",")?.mapNotNull { id ->
            id.toIntOrNull()
        } ?: emptyList()
    }

    fun getCurrentShiftIds(): List<Int> {
        return currentShiftId?.split(",")?.mapNotNull { id ->
            id.toIntOrNull()
        } ?: emptyList()
    }


}