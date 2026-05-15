package com.parikshapro.library.data.remote.api.parts.dasboard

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
 * Created by Niraj on 24/06/2025
 */
interface DashboardApiPoint {

    @Authorized
    @POST("library/dashboard")
    suspend fun dashboardDetails(@Body() queryDto: DashboardQueryDto): Response<DashboardRM>


    @Authorized
    @GET("library/dashboard/pending/payment")
    suspend fun pendingPayments(
        @Query("size") size: Int,
        @Query("page") page: Int,
        @Query("dueDate") dueDate: String?,
        @Query("officeId") officeId: Int?,
        ): Response<StudentPendingPaymentGetAllDto>



    @Authorized
    @GET("library/dashboard/locker/pending/payment")
    suspend fun lockerPendingPayments(
        @Query("size") size: Int,
        @Query("page") page: Int,
        @Query("dueDate") dueDate: String?,
        @Query("officeId") officeId: Int?,
    ): Response<StudentPendingPaymentGetAllDto>
}