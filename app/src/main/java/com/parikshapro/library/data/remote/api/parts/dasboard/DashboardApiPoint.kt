package com.parikshapro.library.data.remote.api.parts.dasboard

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.dasboard.dto.DashboardQueryDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.types.dashboard.DashboardRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path


/**
 * Created by Niraj on 24/06/2025
 */
interface DashboardApiPoint {

    @Authorized
    @POST("library/dashboard")
    suspend fun dashboardDetails(@Body() queryDto: DashboardQueryDto): Response<DashboardRM>
}