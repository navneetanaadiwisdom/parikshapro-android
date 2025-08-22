package com.parikshapro.library.data.remote.api.parts.auth.dto

import com.squareup.moshi.JsonClass
import retrofit2.http.Query


/**
 * Created by Niraj on 22-08-2025
 */

@JsonClass(generateAdapter = true)
data class ResetPasswordDto(
    val username: String,
    val password: String,
    val randomToken: String
) {
}