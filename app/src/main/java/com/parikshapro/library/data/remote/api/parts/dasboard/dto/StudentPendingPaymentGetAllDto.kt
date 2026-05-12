package com.parikshapro.library.data.remote.api.parts.dasboard.dto

import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import com.parikshapro.library.types.offices.OfficeRM
import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 25-08-2025
 */
@JsonClass(generateAdapter = true)
data class StudentPendingPaymentGetAllDto(
    var totalCount: Int,
    var data: List<StudentPendingPaymentRM>,
    var field: String?,// "amountDue",
    var total: Double?
) {
}