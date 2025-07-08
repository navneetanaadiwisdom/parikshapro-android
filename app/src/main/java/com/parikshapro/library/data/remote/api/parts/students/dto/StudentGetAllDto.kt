package com.parikshapro.library.data.remote.api.parts.students.dto

import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 8/07/2025
 */
@JsonClass(generateAdapter = true)
data class StudentGetAllDto(
    var totalCount: Int,
    var data: List<StudentRM>
) {
}
