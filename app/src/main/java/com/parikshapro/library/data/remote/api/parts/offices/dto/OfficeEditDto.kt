package com.parikshapro.library.data.remote.api.parts.offices.dto

import com.parikshapro.library.types.shifts.ShiftRM
import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 29/06/2025
 */
@JsonClass(generateAdapter = true)
data class OfficeEditDto(
    val name: String?, // "off1",
    val address: String?, // "Patna city",
    val city: String?, // "patna",
    val state: String?, // "Bihar",
    val zipcode: String?, // "800008",
    val country: String?, // "India",
    val officeManager: String?, // "off1M",
    val totalSeat: Int, // 20,
    val isActive: Boolean, // true,

    val totalLocker: Int,// 32,
    val lockerFee: Double?,// null,
    val registrationFee: Double?,// null
)
