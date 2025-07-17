package com.parikshapro.library.data.remote.api.parts.image_upload.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 17-07-2025
 */

@JsonClass(generateAdapter = true)
data class ImageUploadDto(
    val path: String,
)
