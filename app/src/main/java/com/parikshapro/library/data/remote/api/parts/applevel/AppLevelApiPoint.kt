package com.parikshapro.library.data.remote.api.parts.applevel

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.dasboard.dto.DashboardQueryDto
import com.parikshapro.library.data.remote.api.parts.dasboard.dto.StudentPendingPaymentGetAllDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.types.dashboard.DashboardRM
import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query


/**
 * Created by Niraj on 18/02/2026
 */
interface AppLevelApiPoint {



    @Authorized
    @GET("app/forceUpdate")
    suspend fun getForceUpdate(
        @Query("appVersion") appVersion: Int,
        @Query("appName") appName: String?
        ): Response<Boolean>



}