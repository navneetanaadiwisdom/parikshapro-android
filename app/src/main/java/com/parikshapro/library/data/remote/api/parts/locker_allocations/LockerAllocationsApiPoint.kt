package com.parikshapro.library.data.remote.api.parts.locker_allocations

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationCheckDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAvailabilityReqDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAvailabilityResDto

import com.parikshapro.library.types.locker.LockerAllocationRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

/**
 * Created by Niraj on 6/07/2025
 */
interface LockerAllocationsApiPoint {


    @Authorized
    @POST("library/locker/allocation")
    suspend fun create(
        @Body() editDto: LockerAllocationEditDto
    ): Response<LockerAllocationRM>

    @Authorized
    @PUT("library/locker/allocation/{id}")
    suspend fun update(
        @Path("id") id: Int,
        @Body() editDto: LockerAllocationEditDto
    ): Response<LockerAllocationRM>


    @Authorized
    @DELETE("library/locker/allocation/{id}")
    suspend fun delete(
        @Path("id") id: Int,
    ): Response<Boolean>


    @Authorized
    @GET("library/locker/allocation/{id}")
    suspend fun byId(
        @Path("id") id: Int
    ): Response<LockerAllocationRM>


    @Authorized
    @PUT("library/locker/allocation/check/{officeId}")
    suspend fun check(
        @Path("officeId") officeId: Int,
        @Body() editDto: LockerAllocationCheckDto
    ): Response<Boolean>

    @Authorized
    @GET("library/locker/allocation")
    suspend fun getAllocations(): Response<List<LockerAllocationRM>>

    @Authorized
    @POST("library/locker/allocation/check/locker/availability")
    suspend fun checkAvailability(
        @Body editDto: LockerAvailabilityReqDto
    ): Response<LockerAvailabilityResDto>


}