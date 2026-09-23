package com.parikshapro.library.data.remote.api.branch.owner.lockers

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 01-09-2026
 */
interface OWLockerRequestApiPoint {

    @Authorized
    @GET("v1/admin/locker-request/pending")
    suspend fun getPendingRequests(
        @Query("requestTypes") requestTypes: List<String>? = null
    ): Response<List<OWLockerRequestRM>>

    @Authorized
    @PUT("v1/admin/locker-request/approve/{id}")
    suspend fun approveRequest(
        @Path("id") id: Int
    ): Response<OWLockerRequestRM>

    @Authorized
    @PUT("v1/admin/locker-request/reject/{id}")
    suspend fun rejectRequest(
        @Path("id") id: Int
    ): Response<OWLockerRequestRM>

    @Authorized
    @GET("v1/admin/locker-request/{id}")
    suspend fun getRequestById(
        @Path("id") id: Int
    ): Response<OWLockerRequestRM>

}
