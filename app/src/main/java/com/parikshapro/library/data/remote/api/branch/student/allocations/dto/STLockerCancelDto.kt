package com.parikshapro.library.data.remote.api.branch.student.allocations.dto

import com.squareup.moshi.JsonClass

/**
 * Created by Niraj Agent on 31-10-2026
 */
@JsonClass(generateAdapter = true)
data class STLockerCancelDto(
    val studentId: Int? = null,
    val tenantId: String? = null
)
