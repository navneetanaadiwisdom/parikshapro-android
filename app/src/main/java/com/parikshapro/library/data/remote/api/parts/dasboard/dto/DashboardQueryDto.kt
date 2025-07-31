package com.parikshapro.library.data.remote.api.parts.dasboard.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 31-07-2025
 */
@JsonClass(generateAdapter = true)
data class DashboardQueryDto(
    val year: Int?  =null,
    val officeId: Int? = null,
    val shiftIds: List<Int>? = null,
    val month: Int? = null
) {
}