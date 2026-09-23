package com.parikshapro.library.data.remote.api.branch.owner.seats

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 28-08-2026
 */
interface OWSeatRequestApiPoint {

    @Authorized
    @GET("v1/admin/seat-request/pending")
    suspend fun getPendingRequests(
        @Query("requestTypes") requestTypes: List<String>? = null
    ): Response<List<OWSeatRequestRM>>

    @Authorized
    @PUT("v1/admin/seat-request/approve/{id}")
    suspend fun approveRequest(
        @Path("id") id: Int
    ): Response<OWSeatRequestRM>

    @Authorized
    @PUT("v1/admin/seat-request/reject/{id}")
    suspend fun rejectRequest(
        @Path("id") id: Int
    ): Response<OWSeatRequestRM>

    @Authorized
    @GET("v1/admin/seat-request/{id}")
    suspend fun getRequestById(
        @Path("id") id: Int
    ): Response<OWSeatRequestRM>

}
