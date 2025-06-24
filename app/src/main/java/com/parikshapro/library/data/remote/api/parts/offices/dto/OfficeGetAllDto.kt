package com.parikshapro.library.data.remote.api.parts.offices.dto

import com.parikshapro.library.types.offices.OfficeRM
import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 24/06/2025
 */

@JsonClass(generateAdapter = true)
data class OfficeGetAllDto(
    var totalCount: Int,
    var data: List<OfficeRM>
) {
}