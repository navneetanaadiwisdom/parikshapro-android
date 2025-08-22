package com.parikshapro.library.data.remote.api.parts.auth.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 22-08-2025
 */

@JsonClass(generateAdapter = true)
data class ChangePasswordDto(
    val oldPassword: String,
    val newPassword: String

) {
}