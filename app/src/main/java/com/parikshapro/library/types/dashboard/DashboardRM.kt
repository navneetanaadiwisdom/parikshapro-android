package com.parikshapro.library.types.dashboard

import com.squareup.moshi.JsonClass


/**
 * Created by Niraj on 24/06/2025
 */
@JsonClass(generateAdapter = true)
data class DashboardRM(
    val payment: Double,// 0.0,
    val registeredStudent: Int,// 0,
    val deregisteredStudent: Int,// 0,
    val vacantSeat: Int,// 0,
    val allocatedSeat: Int,// 0,
    val totalSeat: Int,// 0,
    val joiningStudents: Int,// 0,
    val leftStudents: Int,// 0
)
