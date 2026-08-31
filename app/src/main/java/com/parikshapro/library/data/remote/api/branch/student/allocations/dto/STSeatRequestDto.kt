package com.parikshapro.library.data.remote.api.branch.student.allocations.dto

import com.squareup.moshi.JsonClass

/**
 * Created by Niraj Agent on 31-08-2026
 */
@JsonClass(generateAdapter = true)
data class STSeatRequestDto(
    val requestedOfficeId: Int? = null,
    val requestedSeatNumber: Int? = null,
    val requestedShiftId: String? = null,
    val studentId: Int? = null,
    val tenantId: String? = null,
    val validFrom: String? = null,
    val validTo: String? = null
)
