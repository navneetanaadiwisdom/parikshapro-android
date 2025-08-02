package com.parikshapro.library.types.shifts

import android.os.Parcelable
import com.squareup.moshi.JsonClass

import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj on 24/06/2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class ShiftRM(
    val id: Int,// 204,
//    val officeId: Int?,// null,
    val shiftName: String?,// "dsds",
    val startTime: String?,// "09:53",
    val endTime: String?,// "04:53",
    val amountPerMonth: Double?,// 500.00,
    val isActive: Boolean,// true
) : Parcelable {
    fun getTimeRange(): String {
//        val name = shiftName ?: ""
        val timeRange = if (!startTime.isNullOrBlank() && !endTime.isNullOrBlank()) {
            " ($startTime - $endTime)"
        } else {
            ""
        }
//
//        return "$name$timeRange"
        return "$timeRange"
    }

    fun getDetailLine(): String {
        return listOfNotNull(shiftName, getTimeRange().takeIf { it.isNotBlank() })
            .joinToString(" ")
    }
}
