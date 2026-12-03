package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequestEdit
import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.types.branch.student.STPaymentRequestRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 26-09-2026
 */
interface STPaymentRequestApiPoint {

    @AuthorizedStudent
    @POST("v1/student/seat/payment-request/{studentId}")
    suspend fun requestSeatPayment(
        @Path("studentId") studentId: Int,
        @Body body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM>

    @AuthorizedStudent
    @POST("v1/student/locker/payment-request/{studentId}")
    suspend fun requestLockerPayment(
        @Path("studentId") studentId: Int,
        @Body body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM>

    @AuthorizedStudent
    @POST("v1/student/registration/payment-request/{userId}")
    suspend fun createRegistrationPaymentRequest(
        @Path("userId") userId: Int,
        @Body body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM>

    @AuthorizedStudent
    @GET("v1/student/registration/payment-request/{id}")
    suspend fun getRegistrationPaymentRequestById(
        @Path("id") id: Int
    ): Response<STPaymentRequestRM>

    @AuthorizedStudent
    @GET("v1/student/seat/payment-request/{id}")
    suspend fun getSeatPaymentRequestById(
        @Path("id") id: Int
    ): Response<STPaymentRequestRM>

    @AuthorizedStudent
    @GET("v1/student/locker/payment-request/{id}")
    suspend fun getLockerPaymentRequestById(
        @Path("id") id: Int
    ): Response<STPaymentRequestRM>

    @AuthorizedStudent
    @PUT("v1/student/seat/payment-request/{id}")
    suspend fun updateSeatPaymentRequest(
        @Path("id") id: Int,
        @Body body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM>

    @AuthorizedStudent
    @PUT("v1/student/locker/payment-request/{id}")
    suspend fun updateLockerPaymentRequest(
        @Path("id") id: Int,
        @Body body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM>

    @AuthorizedStudent
    @GET("v1/student/payment-request")
    suspend fun getStudentPaymentRequests(
        @Query("userId") userId: Int,
        @Query("status") status: String? = null,
        @Query("kind") kind: String? = null,
        @Query("paymentType") paymentType: String? = null
    ): Response<List<STPaymentRequestRM>>

    @AuthorizedStudent
    @GET("v1/student/payment-request/{id}")
    suspend fun getStudentPaymentRequestById(
        @Path("id") id: Int,
        @Query("userId") userId: Int,
        @Query("kind") kind: String? = null
    ): Response<STPaymentRequestRM>

    @AuthorizedStudent
    @PUT("v1/student/payment-request/{id}")
    suspend fun updateStudentPaymentRequestStatus(
        @Path("id") id: Int,
        @Query("userId") userId: Int,
        @Query("status") status: String,
        @Query("kind") kind: String? = null
    ): Response<STPaymentRequestRM>

    @AuthorizedStudent
    @PUT("v1/student/payment-request/{id}/screenshot")
    suspend fun updateStudentPaymentRequestScreenshot(
        @Path("id") id: Int,
        @Query("userId") userId: Int,
        @Query("kind") kind: String? = null,
        @Query("screenshotPath") screenshotPath: String
    ): Response<STPaymentRequestRM>

    @AuthorizedStudent
    @PUT("v1/student/payment-request/{id}/update")
    suspend fun updateStudentPaymentRequest(
        @Path("id") id: Int,
        @Query("userId") userId: Int,
        @Query("kind") kind: String? = null,
        @Body body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM>
}
