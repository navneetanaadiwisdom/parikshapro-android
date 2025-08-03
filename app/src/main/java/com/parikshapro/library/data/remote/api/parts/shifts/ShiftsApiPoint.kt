package com.parikshapro.library.data.remote.api.parts.shifts

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftGetAllDto
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query


/**
 * Created by Niraj on 25/06/2025
 */
interface ShiftsApiPoint {



    @Authorized
    @POST("library/shift")
    suspend fun create(
//        @Body body: Map<String,@JvmSuppressWildcards Any?>
        @Body() editDto: ShiftEditDto
    ): Response<ShiftRM>


    @Authorized
    @PUT("library/shift/{id}")
    suspend fun update(
        @Path("id") id: Int,
//        @Body body: Map<String,@JvmSuppressWildcards Any?>
        @Body() editDto: ShiftEditDto
    ): Response<ShiftRM>

    @Authorized
    @DELETE("library/shift/{id}")
    suspend fun delete(
        @Path("id") id: Int,
        @Query("officeId") officeId: Int,
    ): Response<Boolean>

    @Authorized
    @GET("library/shift/{id}")
    suspend fun byId(
        @Path("id") id: Int
    ): Response<ShiftRM>

    @Authorized
    @GET("library/shift/search/{officeId}")
    suspend fun getAll(

        @Path("officeId") officeId: Int,
        @Query("size") size: Int,
        @Query("page") page: Int,
    ): Response<ShiftGetAllDto>

}