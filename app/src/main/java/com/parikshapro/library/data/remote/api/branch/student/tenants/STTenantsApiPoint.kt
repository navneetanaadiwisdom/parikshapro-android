package com.parikshapro.library.data.remote.api.branch.student.tenants

import com.parikshapro.library.data.remote.api.branch.student.tenants.dto.STJoinLibraryRequestDto
import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.types.branch.student.STJoinLibraryRequestRM
import com.parikshapro.library.types.branch.student.STTenantRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 23-08-2026
 */
interface STTenantsApiPoint {

    @AuthorizedStudent
    @GET("v1/users/{userId}/tenants/{emailId}")
    suspend fun getTenants(
        @Path("userId") userId: Int,
        @Path("emailId") emailId: String
    ): Response<List<STTenantRM>>

    @AuthorizedStudent
    @GET("library/tenant/{tenantId}")
    suspend fun getTenantById(
        @Path("tenantId") tenantId: String
    ): Response<STTenantRM>

    @AuthorizedStudent
    @GET("v1/users/{userId}/tenants/{emailId}/{tenantId}")
    suspend fun getTenantDetails(
        @Path("userId") userId: Int,
        @Path("emailId") emailId: String,
        @Path("tenantId") tenantId: String
    ): Response<STTenantRM>

    @AuthorizedStudent
    @POST("v1/student/join-library-request")
    suspend fun joinLibraryRequest(
        @Body body: STJoinLibraryRequestDto,
        @Header("x-library-tenant") tenantHeader: String? = null
    ): Response<STJoinLibraryRequestRM>

    @AuthorizedStudent
    @PUT("v1/student/join-library-request/canceled")
    suspend fun cancelJoinLibraryRequest(
        @Query("joinLibraryId") joinLibraryId: Int,
        @Query("status") status: String = "CANCELLED"
    ): Response<STJoinLibraryRequestRM>

}
