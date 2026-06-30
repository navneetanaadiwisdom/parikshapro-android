package com.parikshapro.library.data.remote.api.parts.auth.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 10/08/2025
 */


@JsonClass(generateAdapter = true)
data class UserGoogleLoginDto(
    val idToken: String,
    val role: String?
)
