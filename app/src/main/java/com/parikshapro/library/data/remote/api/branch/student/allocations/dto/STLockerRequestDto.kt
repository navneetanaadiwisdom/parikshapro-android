package com.parikshapro.library.data.remote.api.branch.student.allocations.dto

import com.squareup.moshi.JsonClass

/**
 * Created by Niraj Agent on 01-09-2026
 */
@JsonClass(generateAdapter = true)
data class STLockerRequestDto(
    val requestedLockerNumber: Int? = null,
    val requestedOfficeId: Int? = null,
    val studentId: Int? = null,
    val tenantId: String? = null,
    val validFrom: String? = null,
    val validTo: String? = null
)
