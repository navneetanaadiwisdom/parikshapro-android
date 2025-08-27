package com.parikshapro.library.data.remote.api.parts.locker_allocations

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationCheckDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.PUT
import retrofit2.http.Path

/**
 * Created by Niraj on 6/07/2025
 */
interface LockerAllocationsApiPoint {

    @Authorized
    @PUT("library/locker/allocation/check/{officeId}")
    suspend fun check(
        @Path("officeId") officeId: Int,
        @Body() editDto: LockerAllocationCheckDto
    ): Response<Boolean>


}