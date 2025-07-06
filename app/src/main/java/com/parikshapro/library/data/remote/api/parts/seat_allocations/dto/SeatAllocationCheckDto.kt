package com.parikshapro.library.data.remote.api.parts.seat_allocations.dto

import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi


/**
 * Created by Niraj on 6/07/2025
 */
@JsonClass(generateAdapter = true)
data class SeatAllocationCheckDto(
    val totalSeat: Int? = null,
    @Transient val exClearTotalSeat: Boolean = false
){

    fun toJsonMap(moshi: Moshi): Map<String, Any?>? {
        val adapter = moshi.adapter(SeatAllocationCheckDto::class.java)
        val jsonMap = adapter.toJsonValue(this) as? MutableMap<String, Any?>

        if(jsonMap==null)return null;

        if (exClearTotalSeat) {
            jsonMap["totalSeat"] = null
        }

        return jsonMap
    }
}
