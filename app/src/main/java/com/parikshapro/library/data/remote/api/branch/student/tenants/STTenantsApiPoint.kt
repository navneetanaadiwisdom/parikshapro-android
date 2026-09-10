package com.parikshapro.library.data.remote.api.branch.student.tenants

import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.types.branch.student.STStudentRequestNotificationRM
import com.parikshapro.library.types.branch.student.STTenantRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.POST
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
    @POST("v1/student/request")
    suspend fun joinLibraryRequest(
        @Query("userId") userId: Int,
        @Query("tenantId") tenantId: String,
        @Query("notificationType") notificationType: String = "JOIN_LIBRARY_REQUEST"
    ): Response<STStudentRequestNotificationRM>

}
