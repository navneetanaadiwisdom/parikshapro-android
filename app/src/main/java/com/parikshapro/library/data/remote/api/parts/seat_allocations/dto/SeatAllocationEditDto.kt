package com.parikshapro.library.data.remote.api.parts.seat_allocations.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 22-07-2025
 */
@JsonClass(generateAdapter = true)
data class SeatAllocationEditDto(
    val studentId: Int,// 962,
    val officeId: Int,// 92,
    val shiftId: String?,// "204,84",
    val seatNumber: Int,// 4,
    val validFrom: String?,
    val validTo: String?,
    val autoDeallocation: Boolean?
) {

    /*
    {"officeId":92,"seatNumber":4,"studentId":962,"shiftId":"204,205"}
    */
}
