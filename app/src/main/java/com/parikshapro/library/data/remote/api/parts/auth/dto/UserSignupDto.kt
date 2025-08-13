package com.parikshapro.library.data.remote.api.parts.auth.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 8/06/2025
 */


@JsonClass(generateAdapter = true)
data class UserSignupDto(
    val firstName: String? = null,
    val lastName: String? = null,
    val gender: String = "OTHERS",
    val contact: String? = null,
    val whatsAppContact: String? = null,
    val emailId: String? = null,
    val username: String? = null,
    val password: String? = null,
    val confirmPassword: String? = null,
    val sameAsContact: Boolean? = null,
    val role: String = "LIBRARY_ADMIN",
    val tenantId: String? = null
)
