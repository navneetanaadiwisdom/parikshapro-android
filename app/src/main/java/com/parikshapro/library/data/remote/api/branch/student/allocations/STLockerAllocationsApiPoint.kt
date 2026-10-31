package com.parikshapro.library.data.remote.api.branch.student.allocations

import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerCancelDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerRemoveDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerRequestDto
import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.types.branch.student.STLockerRequestRM
import com.parikshapro.library.types.locker.LockerAllocationRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

/**
 * Created by Niraj Agent on 27-08-2026
 */
interface STLockerAllocationsApiPoint {

    @AuthorizedStudent
    @GET("v1/student/locker-allocations/{tenantId}")
    suspend fun getLockerAllocationsByTenantId(
        @Path("tenantId") tenantId: String
    ): Response<List<LockerAllocationRM>>

    @AuthorizedStudent
    @POST("v1/student/locker-request/book")
    suspend fun bookRequest(
        @Body body: STLockerRequestDto
    ): Response<STLockerRequestRM>

    @AuthorizedStudent
    @POST("v1/student/locker-request/change")
    suspend fun changeRequest(
        @Body body: STLockerRequestDto
    ): Response<STLockerRequestRM>

    @AuthorizedStudent
    @POST("v1/student/locker-request/remove")
    suspend fun removeRequest(
        @Body body: STLockerRemoveDto
    ): Response<STLockerRequestRM>

    @AuthorizedStudent
    @PUT("v1/student/locker-request/cancel/{id}")
    suspend fun cancelRequest(
        @Path("id") id: Int,
        @Body body: STLockerCancelDto
    ): Response<STLockerRequestRM>

}
