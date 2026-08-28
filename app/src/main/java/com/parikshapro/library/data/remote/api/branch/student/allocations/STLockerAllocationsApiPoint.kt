package com.parikshapro.library.data.remote.api.branch.student.allocations

import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.types.locker.LockerAllocationRM
import retrofit2.Response
import retrofit2.http.GET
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

}
