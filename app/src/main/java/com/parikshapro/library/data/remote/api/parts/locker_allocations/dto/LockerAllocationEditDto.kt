package com.parikshapro.library.data.remote.api.parts.locker_allocations.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 27-08-2025
 */
@JsonClass(generateAdapter = true)
data class LockerAllocationEditDto(
    val studentId: Int,// 962,
    val officeId: Int,// 92,
    val lockerNumber: Int,// 4,
    val validFrom: String?,
    val validTo: String?
) {
}