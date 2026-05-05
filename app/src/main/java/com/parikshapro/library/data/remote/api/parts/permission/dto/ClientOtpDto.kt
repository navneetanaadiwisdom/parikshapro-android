package com.parikshapro.library.data.remote.api.parts.permission.dto

import com.squareup.moshi.JsonClass

/**
 * Created by Niraj on 04-03-2025
 */
@JsonClass(generateAdapter = true)
data class ClientOtpDto(
    val affectedId: Int? = null,
    val createdDate: String? = null,
    val emailId: String? = null,
    val id: Int? = null,
    val otp: String? = null,
    val purpose: String? = null,
    val tenantId: String? = null
)
