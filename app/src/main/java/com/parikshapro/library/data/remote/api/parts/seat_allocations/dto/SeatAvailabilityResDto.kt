package com.parikshapro.library.data.remote.api.parts.seat_allocations.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 22-07-2025
 */
@JsonClass(generateAdapter = true)
data class SeatAvailabilityResDto(
   val availability: Boolean
) {
}