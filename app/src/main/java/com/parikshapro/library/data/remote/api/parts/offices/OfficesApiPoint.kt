package com.parikshapro.library.data.remote.api.parts.offices

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import com.parikshapro.library.types.offices.OfficeRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


/**
 * Created by Niraj on 24/06/2025
 */
interface OfficesApiPoint {

    @Authorized
    @GET("library/office/{id}")
    suspend fun byId(
        @Path("id") id: String
    ): Response<OfficeRM>

    @Authorized
    @GET("library/office")
    suspend fun getAll(

        @Query("size") size: Int,
        @Query("page") page: Int,
    ): Response<OfficeGetAllDto>

}