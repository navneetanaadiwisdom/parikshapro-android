package com.parikshapro.library.data.remote.api.parts.students.dto

import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.squareup.moshi.JsonClass
import retrofit2.http.Body
import retrofit2.http.Query


/**
 * Created by Niraj on 8/07/2025
 */
@JsonClass(generateAdapter = true)
data class StudentGetAllQueryDto(
    val status: String,
    val size: Int,
    val page: Int,
    val text: String? = null,
    var shiftId: String? = null,
    var officeId: Int? = null,
    var seatNumber: Int? = null,
    var lockerNumber: Int? = null,
    var createdFrom: String? = null,
    var createdTo: String? = null,

) {
}
