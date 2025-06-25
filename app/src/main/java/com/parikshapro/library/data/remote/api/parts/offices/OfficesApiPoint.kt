package com.parikshapro.library.data.remote.api.parts.offices

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import com.parikshapro.library.types.offices.OfficeRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path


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
    ): Response<OfficeGetAllDto>

}