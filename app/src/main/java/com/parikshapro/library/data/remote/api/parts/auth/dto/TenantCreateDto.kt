package com.parikshapro.library.data.remote.api.parts.auth.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 8/06/2025
 */
@JsonClass(generateAdapter = true)
data class TenantCreateDto(
    val tenantId: String
)

