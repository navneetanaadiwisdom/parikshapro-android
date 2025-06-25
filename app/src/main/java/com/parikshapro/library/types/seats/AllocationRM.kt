package com.parikshapro.library.types.seats

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 24/06/2025
 */
@JsonClass(generateAdapter = true)
data class AllocationRM(
    val seatAllocationId: Int,// 753,
    val studentId: Int,// 962,
    val officeId: Int,// 92,
    val shiftId: String?,// "204,84",
    val seatNumber: Int,// 4,
    val validTo: String?,// null,
    val validFrom: String?,// null,
    val isActive: Boolean,// true
)
