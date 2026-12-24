package com.parikshapro.library.data.remote.api.branch.owner.payments

import com.parikshapro.library.data.remote.api.branch.owner.payments.dto.OWPaymentRequestEdit
import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 21-09-2026
 */
interface OWPaymentRequestApiPoint {

    @Authorized
    @GET("v1/admin/payment-request")
    suspend fun getAllRequests(
        @Query("kind") kind: String? = null,
        @Query("status") status: String? = null,
        @Query("paymentType") paymentType: String? = null,
        @Query("officeId") officeId: Int? = null
    ): Response<List<OWPaymentRequestRM>>

    @Authorized
    @GET("v1/admin/payment-request/pending")
    suspend fun getPendingRequests(
        @Query("kind") kind: String? = null,
        @Query("paymentType") paymentType: String? = null,
        @Query("officeId") officeId: Int? = null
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
        @Query("kind") kind: String? = null,
        @Body body: OWPaymentRequestEdit? = null
    ): Response<OWPaymentRequestRM>

    @Authorized
    @PUT("v1/admin/payment-request/reject/{id}")
    suspend fun rejectRequest(
        @Path("id") id: Int,
        @Query("kind") kind: String? = null
    ): Response<OWPaymentRequestRM>

    @Deprecated("Use unified getAllRequests with kind=REGISTRATION instead")
    @Authorized
    @GET("v1/admin/registration/payment-request")
    suspend fun getRegistrationRequests(): Response<List<OWPaymentRequestRM>>

    @Deprecated("Use unified getPendingRequests with kind=REGISTRATION instead")
    @Authorized
    @GET("v1/admin/registration/payment-request/pending")
    suspend fun getPendingRegistrationRequests(): Response<List<OWPaymentRequestRM>>

    @Deprecated("Use unified getRequestById with kind=REGISTRATION instead")
    @Authorized
    @GET("v1/admin/registration/payment-request/{id}")
    suspend fun getRegistrationRequestById(
        @Path("id") id: Int
    ): Response<OWPaymentRequestRM>

    @Deprecated("Use unified approveRequest with kind=REGISTRATION instead")
    @Authorized
    @PUT("v1/admin/registration/payment-request/approved/{id}")
    suspend fun approveRegistrationRequest(
        @Path("id") id: Int,
        @Body body: OWPaymentRequestEdit? = null
    ): Response<OWPaymentRequestRM>

    @Deprecated("Use unified rejectRequest with kind=REGISTRATION instead")
    @Authorized
    @PUT("v1/admin/registration/payment-request/rejected/{id}")
    suspend fun rejectRegistrationRequest(
        @Path("id") id: Int
    ): Response<OWPaymentRequestRM>
}
