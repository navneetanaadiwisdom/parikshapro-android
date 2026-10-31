package com.parikshapro.library.data.remote.api.branch.student.allocations

import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatCancelDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatRemoveDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatRequestDto
import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.types.branch.student.STSeatRequestRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

/**
 * Created by Niraj Agent on 27-08-2026
 */
interface STSeatAllocationsApiPoint {

    @AuthorizedStudent
    @GET("v1/student/seat-allocations/{tenantId}")
    suspend fun getSeatAllocationsByTenantId(
        @Path("tenantId") tenantId: String
    ): Response<List<SeatAllocationRM>>

    @AuthorizedStudent
    @POST("v1/student/seat-request/book")
    suspend fun bookRequest(
        @Body body: STSeatRequestDto
    ): Response<STSeatRequestRM>

    @AuthorizedStudent
    @POST("v1/student/seat-request/change")
    suspend fun changeRequest(
        @Body body: STSeatRequestDto
    ): Response<STSeatRequestRM>

    @AuthorizedStudent
    @POST("v1/student/seat-request/remove")
    suspend fun removeRequest(
        @Body body: STSeatRemoveDto
    ): Response<STSeatRequestRM>

    @AuthorizedStudent
    @PUT("v1/student/seat-request/cancel/{id}")
    suspend fun cancelRequest(
        @Path("id") id: Int,
        @Body body: STSeatCancelDto
    ): Response<STSeatRequestRM>

}
