package com.parikshapro.library.data.remote.api.parts.shifts.dto

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 8/07/2025
 */
@JsonClass(generateAdapter = true)
data class ShiftEditDto(
    val shiftName: String?,// "dsds",
    val startTime: String?,// "09:53",
    val endTime: String?,// "04:53",
    val amountPerMonth: Double?,
    val officeId: Int? = null
) {

    /*
   {"id":204,"officeId":92,"shiftName":"dsds","startTime":"09:53","endTime":"04:53","amountPerMonth":400,"isActive":true}

    */
}