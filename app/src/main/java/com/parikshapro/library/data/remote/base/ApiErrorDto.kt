package com.parikshapro.library.data.remote.base

import com.squareup.moshi.JsonClass

/**
 *Created by Niraj on 29-02-2024
 */
@JsonClass(generateAdapter = true)
data class ApiErrorDto(val message: String? , val code: Int?) {
}