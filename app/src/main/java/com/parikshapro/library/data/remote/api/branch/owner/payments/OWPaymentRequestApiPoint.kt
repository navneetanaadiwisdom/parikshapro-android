package com.parikshapro.library.data.remote.api.branch.owner.payments

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 21-09-2026
 */
interface OWPaymentRequestApiPoint {

    @Authorized
    @GET("v1/admin/payment-request/pending")
    suspend fun getPendingRequests(
        @Query("kind") kind: String? = null,
        @Query("paymentType") paymentType: String? = null
    ): Response<List<OWPaymentRequestRM>>

    @Authorized
    @GET("v1/admin/payment-request/{id}")
    suspend fun getRequestById(
        @Path("id") id: Int,
        @Query("kind") kind: String? = null
    ): Response<OWPaymentRequestRM>

    @Authorized
    @PUT("v1/admin/payment-request/approve/{id}")
    suspend fun approveRequest(
        @Path("id") id: Int,
        @Query("kind") kind: String? = null
    ): Response<OWPaymentRequestRM>

    @Authorized
    @PUT("v1/admin/payment-request/reject/{id}")
    suspend fun rejectRequest(
        @Path("id") id: Int,
        @Query("kind") kind: String? = null
    ): Response<OWPaymentRequestRM>
}
