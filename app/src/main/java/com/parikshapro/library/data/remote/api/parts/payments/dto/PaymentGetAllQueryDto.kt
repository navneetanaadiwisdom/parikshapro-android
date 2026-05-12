package com.parikshapro.library.data.remote.api.parts.payments.dto

import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.squareup.moshi.JsonClass
import retrofit2.http.Body
import retrofit2.http.Query


/**
 * Created by Niraj on 14/07/2025
 */
@JsonClass(generateAdapter = true)
data class PaymentGetAllQueryDto(
//    val status: String,
    val size: Int,
    val page: Int,
    val text: String? = null,
    var officeId: Int? = null,
    var startDate: String? = null,
    var endDate: String? = null,
    var month: Int? = null,
    var year: String? = null,
    var shiftId: String? = null,
) {
}
