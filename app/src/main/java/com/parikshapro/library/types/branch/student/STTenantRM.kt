package com.parikshapro.library.types.branch.student

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 23-08-2026
 */

@Parcelize
@JsonClass(generateAdapter = true)
data class STTenantRM(
    val tenantId: String?,
    val organizationName: String?,
    val emailId: String?,
    val contact: String?,
    val whatsAppContact: String?,
    val address: String?,
    val city: String? = null,
    val state: String? = null,
    val zipcode: String? = null,
    val country: String? = null,
    val logoPath: String? = null,
    val isActive: Boolean? = null,
    val qrCodePath: String? = null,
    val seatAllocation: STStudentSeatAllocationRM? = null,
    val lockerAllocation: STStudentLockerAllocationRM? = null,
    val pendingJoinRequest: Boolean? = null,
    val pendingSeatRequest: STPendingSeatRequestRM? = null,
    val pendingLockerRequest: STPendingLockerRequestRM? = null,
    val amountDue: Double? = null,
    val pendingPayment: Boolean? = null,
    val studentId: Int? = null,
    val joinLibraryId: Int? = null,
    val id: Int? = null
) : Parcelable {
    val isPendingPayment: Boolean
        get() = pendingPayment == true || (amountDue ?: 0.0) > 0.0
}

@Parcelize
@JsonClass(generateAdapter = true)
data class STStudentSeatAllocationRM(
    val seatAllocationId: Int?,
    val studentId: Int?,
    val seatNumber: Int?,
    val validFrom: String?,
    val validTo: String?,
    val office: STAllocatedOfficeRM? = null
) : Parcelable

@Parcelize
@JsonClass(generateAdapter = true)
data class STStudentLockerAllocationRM(
    val lockerAllocationId: Int?,
    val studentId: Int?,
    val lockerNumber: Int?,
    val validFrom: String?,
    val validTo: String?,
    val office: STAllocatedOfficeRM? = null
) : Parcelable

@Parcelize
@JsonClass(generateAdapter = true)
data class STAllocatedOfficeRM(
    val id: Int?,
    val name: String?,
    val address: String?,
    val shifts: List<STAllocatedShiftRM>? = null
) : Parcelable

@Parcelize
@JsonClass(generateAdapter = true)
data class STAllocatedShiftRM(
    val id: Int?,
    val shiftName: String?,
    val startTime: String?,
    val endTime: String?,
    val amountPerMonth: Double?
) : Parcelable

@Parcelize
@JsonClass(generateAdapter = true)
data class STPendingSeatRequestRM(
    val id: Int?,
    val requestType: String?, // BOOKING, CHANGE, REMOVE, CANCEL
    val status: String?, // PENDING, APPROVED, REJECTED, CANCELLED
    val requestedSeatNumber: Int?,
    val office: STAllocatedOfficeRM? = null,
    val studentId: Int? = null,
    val tenantId: String? = null
) : Parcelable

@Parcelize
@JsonClass(generateAdapter = true)
data class STPendingLockerRequestRM(
    val id: Int?,
    val requestType: String?, // BOOKING, CHANGE, REMOVE, CANCEL
    val status: String?, // PENDING, APPROVED, REJECTED, CANCELLED
    val requestedLockerNumber: Int?,
    val office: STAllocatedOfficeRM? = null,
    val studentId: Int? = null,
    val tenantId: String? = null
) : Parcelable
