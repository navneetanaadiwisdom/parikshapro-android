package com.parikshapro.library.types.offices

import android.os.Parcelable
import com.parikshapro.library.types.shifts.ShiftRM
import com.squareup.moshi.JsonClass

import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj on 24/06/2025
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class OfficeRM(

    val id: Int, // 92,
    val name: String?, // "off1",
    val address: String?, // "Patna city",
    val city: String?, // "patna",
    val state: String?, // "Bihar",
    val zipcode: String?, // "800008",
    val country: String?, // "India",
    val officeManager: String?, // "off1M",
    val totalSeat: Int?, // 20,
    val shiftIds: List<Int>?, // [
//204
//],
    val isActive: Boolean, // true,
    val shifts: List<ShiftRM>?, // [

    val totalLocker: Int?,// 32,
    val lockerFee: Double?,// null,
    val registrationFee: Double?,// null
) : Parcelable
