package com.parikshapro.library.data.remote.api.parts.seat_allocations

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.types.offices.OfficeRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.PUT
import retrofit2.http.Path


/**
 * Created by Niraj on 6/07/2025
 */
interface SeatAllocationsApiPoint {

    @Authorized
    @PUT("library/seat/allocation/check/{officeId}")
    suspend fun check(
        @Path("officeId") officeId: Int,
        @Body body: Map<String,@JvmSuppressWildcards Any?>
//        @Body() editDto: OfficeEditDto
    ): Response<Boolean>
}