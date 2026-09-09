package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequest
import com.parikshapro.library.types.branch.student.STOfficePaymentSettingRM
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 08-09-2026
 */
interface STStudentPaymentsApiPoint {

    @AuthorizedStudent
    @GET("v1/student/pending/payment/seat")
    suspend fun getPendingSeatPayments(
        @Query("emailId") emailId: String,
        @Query("dueDate") dueDate: String
    ): Response<List<STStudentPendingPaymentRM>>

    @AuthorizedStudent
    @GET("v1/student/pending/payment/locker")
    suspend fun getPendingLockerPayments(
        @Query("emailId") emailId: String,
        @Query("dueDate") dueDate: String
    ): Response<List<STStudentPendingPaymentRM>>

    @AuthorizedStudent
    @GET("v1/student/office/payment/setting/seat")
    suspend fun getSeatPaymentSetting(
        @Query("seatAllocationId") seatAllocationId: Int
    ): Response<STOfficePaymentSettingRM>

    @AuthorizedStudent
    @GET("v1/student/office/payment/setting/locker")
    suspend fun getLockerPaymentSetting(
        @Query("lockerAllocationId") lockerAllocationId: Int
    ): Response<STOfficePaymentSettingRM>

    @AuthorizedStudent
    @POST("v1/student/seat/payment-request/{studentId}")
    suspend fun requestSeatPayment(
        @Path("studentId") studentId: Int,
        @Body body: STPaymentRequest
    ): Response<STStudentPendingPaymentRM>

    @AuthorizedStudent
    @POST("v1/student/locker/payment-request/{studentId}")
    suspend fun requestLockerPayment(
        @Path("studentId") studentId: Int,
        @Body body: STPaymentRequest
    ): Response<STStudentPendingPaymentRM>

}
