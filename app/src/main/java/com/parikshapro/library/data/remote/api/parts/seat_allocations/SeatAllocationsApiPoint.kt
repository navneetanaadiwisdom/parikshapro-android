package com.parikshapro.library.data.remote.api.parts.seat_allocations

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAvailabilityReqDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAvailabilityResDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query


/**
 * Created by Niraj on 6/07/2025
 */
interface SeatAllocationsApiPoint {


    @Authorized
    @POST("library/seat/allocation")
    suspend fun create(
        @Body() editDto: SeatAllocationEditDto
    ): Response<SeatAllocationRM>

    @Authorized
    @PUT("library/seat/allocation/{id}")
    suspend fun update(
        @Path("id") id: Int,
        @Body() editDto: SeatAllocationEditDto
    ): Response<SeatAllocationRM>

    @Authorized
    @DELETE("library/seat/allocation/{id}")
    suspend fun delete(
        @Path("id") id: Int,
    ): Response<Boolean>


    @Authorized
    @GET("library/seat/allocation/{id}")
    suspend fun byId(
        @Path("id") id: Int
    ): Response<SeatAllocationRM>


    @Authorized
    @GET("library/seat/allocation")
    suspend fun getAllocations(): Response<List<SeatAllocationRM>>


    @Authorized
    @PUT("library/seat/allocation/check/{officeId}")
    suspend fun check(
        @Path("officeId") officeId: Int,
        @Body body: Map<String,@JvmSuppressWildcards Any?>
    ): Response<Boolean>

    @Authorized
    @POST("library/seat/allocation/check/seat/availability")
    suspend fun checkAvailability(
        @Body editDto: SeatAvailabilityReqDto
    ): Response<SeatAvailabilityResDto>

    @Authorized
    @GET("library/seat/allocation/asign")
    suspend fun isAssigned(
        @Query("officeId") officeId: Int,
        @Query("shiftId") shiftId: Int,
        ): Response<Boolean>


}