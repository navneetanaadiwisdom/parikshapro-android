package com.parikshapro.library.data.remote.api.parts.shifts.dto

import com.parikshapro.library.types.shifts.ShiftRM
import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 25/06/2025
 */
@JsonClass(generateAdapter = true)
data class ShiftGetAllDto(
    var totalCount: Int,
    var data: List<ShiftRM>?
) {
    val safeData: List<ShiftRM>
        get() = data ?: emptyList()
}
