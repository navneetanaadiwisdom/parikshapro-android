package com.parikshapro.library.data.remote.api.parts.offices.dto

import com.parikshapro.library.types.shifts.ShiftRM
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi


/**
 * Created by Niraj on 29/06/2025
 */
@JsonClass(generateAdapter = true)
data class OfficeEditDto(
    val name: String?  =null, // "off1",
    val address: String? =null, // "Patna city",
    val city: String? =null, // "patna",
    val state: String? =null, // "Bihar",
    val zipcode: String? =null, // "800008",
    val country: String? =null, // "India",
    val officeManager: String? =null, // "off1M",
    val totalSeat: Int? =null, // 20,
    val isActive: Boolean? =null, // true,

    val totalLocker: Int? =null,// 32,
    val lockerFee: Double? =null,// null,
    val registrationFee: Double? =null,// null

    @Transient
    val exClearTotalLocker: Boolean = false
) {
    fun toJsonMap(moshi: Moshi): Map<String, Any?>? {
        val adapter = moshi.adapter(OfficeEditDto::class.java)
        val jsonMap = adapter.toJsonValue(this) as? MutableMap<String, Any?>


        if(jsonMap==null)return null;



        if (exClearTotalLocker) {
            jsonMap["totalLocker"] = null
            jsonMap["lockerFee"] = null
        }

        return jsonMap
    }
}
