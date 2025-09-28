package com.parikshapro.library.types.seats

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 24/06/2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class SeatAllocationRM(
    val seatAllocationId: Int,// 753,
    val studentId: Int,// 962,
    val officeId: Int,// 92,
    val shiftId: String?,// "204,84",
    val seatNumber: Int,// 4,
    val validTo: String?,// null,
    val validFrom: String?,// null,
    val isActive: Boolean,// true
    val autoDeallocation: Boolean?
) : Parcelable {
    fun getShiftIds(): List<Int> {
        return shiftId?.split(",")?.mapNotNull { id ->
            id.toIntOrNull()
        } ?: emptyList()
    }

    fun containShift(pShiftId: Int): Boolean {
        return getShiftIds().contains(pShiftId)

    }
}
