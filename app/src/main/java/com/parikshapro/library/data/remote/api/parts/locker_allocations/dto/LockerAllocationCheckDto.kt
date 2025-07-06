package com.parikshapro.library.data.remote.api.parts.locker_allocations.dto

import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi


/**
 * Created by Niraj on 6/07/2025
 */
@JsonClass(generateAdapter = true)
data class LockerAllocationCheckDto(
    val totalLocker: Int = 0
){


}
