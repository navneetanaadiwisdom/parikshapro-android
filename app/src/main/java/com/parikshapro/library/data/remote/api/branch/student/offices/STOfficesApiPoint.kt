package com.parikshapro.library.data.remote.api.branch.student.offices

import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 27-08-2026
 */
interface STOfficesApiPoint {

    @AuthorizedStudent
    @GET("v1/student/offices/{tenantId}")
    suspend fun getOfficesByTenantId(
        @Path("tenantId") tenantId: String,
        @Query("page") page: Int? = null,
        @Query("size") size: Int? = null
    ): Response<OfficeGetAllDto>

}
