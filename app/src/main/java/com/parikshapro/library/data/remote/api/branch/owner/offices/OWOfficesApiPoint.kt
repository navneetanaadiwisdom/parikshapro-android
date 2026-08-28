package com.parikshapro.library.data.remote.api.branch.owner.offices

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 28-08-2026
 */
interface OWOfficesApiPoint {

    @Authorized
    @GET("library/office")
    suspend fun getAll(
        @Query("size") size: Int,
        @Query("page") page: Int,
    ): Response<OfficeGetAllDto>

}
