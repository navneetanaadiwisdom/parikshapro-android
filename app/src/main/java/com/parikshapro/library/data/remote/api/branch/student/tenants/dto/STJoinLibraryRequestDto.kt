package com.parikshapro.library.data.remote.api.branch.student.tenants.dto

import com.squareup.moshi.JsonClass

/**
 * Created by Niraj Agent on 11-10-2026
 */
@JsonClass(generateAdapter = true)
data class STJoinLibraryRequestDto(
    val userId: Int? = null,
    val tenantId: String? = null
)
