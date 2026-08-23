package com.parikshapro.library.data.remote.api.branch.student.tenants

import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.types.branch.student.STTenantRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Created by AI Agent on 23-08-2026
 */
interface STTenantsApiPoint {

    @AuthorizedStudent
    @GET("v1/users/{userId}/tenants/{emailId}")
    suspend fun getTenants(
        @Path("userId") userId: Int,
        @Path("emailId") emailId: String
    ): Response<List<STTenantRM>>

}
