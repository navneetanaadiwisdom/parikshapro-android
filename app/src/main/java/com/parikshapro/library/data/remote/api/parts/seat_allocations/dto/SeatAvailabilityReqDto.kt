package com.parikshapro.library.data.remote.api.parts.seat_allocations.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 22-07-2025
 */
@JsonClass(generateAdapter = true)
class SeatAvailabilityReqDto(

    val seatAllocationId: Int,// 962,
    val officeId: Int,// 92,
    val shiftIds: List<Int>,// "204,84",
    val seatNumber: Int,// 4,
) {


    /*
    {"seatAllocationId":753,"seatNumber":4,"officeId":92,"shiftIds":[204,205]}
    * */

}