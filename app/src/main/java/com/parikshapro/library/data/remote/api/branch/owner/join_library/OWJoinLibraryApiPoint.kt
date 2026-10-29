package com.parikshapro.library.data.remote.api.branch.owner.join_library

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestRM
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestStatusRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 26-08-2026
 */
interface OWJoinLibraryApiPoint {

    @Authorized
    @GET("v1/admin/join-library-request/pending")
    suspend fun getPendingRequests(): Response<List<OWJoinLibraryRequestRM>>

    @Authorized
    @PUT("v1/admin/join-library-request/approved")
    suspend fun approveRequest(
        @Query("joinLibraryId") joinLibraryId: Int,
        @Query("status") status: String = "APPROVED"
    ): Response<OWJoinLibraryRequestStatusRM>

    @Authorized
    @PUT("v1/admin/join-library-request/rejected")
    suspend fun rejectRequest(
        @Query("joinLibraryId") joinLibraryId: Int,
        @Query("status") status: String = "REJECTED"
    ): Response<OWJoinLibraryRequestStatusRM>

}
