package com.parikshapro.library.data.remote.api.parts.shifts

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftGetAllDto
import com.parikshapro.library.types.offices.OfficeRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


/**
 * Created by Niraj on 25/06/2025
 */
interface ShiftsApiPoint {


    @Authorized
    @GET("library/shift/search/{officeId}")
    suspend fun getAll(

        @Path("officeId") officeId: String,
        @Query("size") size: Int,
        @Query("page") page: Int,
    ): Response<ShiftGetAllDto>

}