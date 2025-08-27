package com.parikshapro.library.data.remote.api.parts.locker_allocations.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 27-08-2025
 */
@JsonClass(generateAdapter = true)
class LockerAvailabilityResDto(
    val availability: Boolean
) {
}