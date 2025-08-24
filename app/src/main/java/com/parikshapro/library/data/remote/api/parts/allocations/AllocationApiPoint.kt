package com.parikshapro.library.data.remote.api.parts.allocations

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.types.allocations.AllocationRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path


/**
 * Created by Niraj on 24-08-2025
 */
interface AllocationApiPoint {

    @Authorized
    @GET("library/allocation/history/{studentId}")
    suspend fun getHistory(
        @Path("studentId") studentId: Int
    ): Response<List<AllocationRM>>

}