package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequestEdit
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPendingLockerPaymentDto
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPendingSeatPaymentDto
import com.parikshapro.library.types.branch.student.STOfficePaymentSettingRM
import com.parikshapro.library.types.branch.student.STPaymentListRM
import com.parikshapro.library.types.branch.student.STPaymentRM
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
    ): Response<List<STPendingSeatPaymentDto>>

    @AuthorizedStudent
    @GET("v1/student/pending/payment/locker")
    suspend fun getPendingLockerPayments(
        @Query("emailId") emailId: String,
        @Query("dueDate") dueDate: String
    ): Response<List<STPendingLockerPaymentDto>>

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

    @Deprecated("Use STPaymentRequestApiPoint instead")
    @AuthorizedStudent
    @POST("v1/student/seat/payment-request/{studentId}")
    suspend fun requestSeatPayment(
        @Path("studentId") studentId: Int,
        @Body body: STPaymentRequestEdit
    ): Response<STStudentPendingPaymentRM>

    @Deprecated("Use STPaymentRequestApiPoint instead")
    @AuthorizedStudent
    @POST("v1/student/locker/payment-request/{studentId}")
    suspend fun requestLockerPayment(
        @Path("studentId") studentId: Int,
        @Body body: STPaymentRequestEdit
    ): Response<STStudentPendingPaymentRM>

    @AuthorizedStudent
    @GET("v1/student/payments")
    suspend fun getPayments(
        @Query("studentId") studentId: Int,
        @Query("text") text: String? = null,
        @Query("page") page: Int? = null,
        @Query("size") size: Int? = null,
        @Query("tenantId") tenantId: String? = null,
        @Query("startDate") startDate: String? = null,
        @Query("endDate") endDate: String? = null,
        @Query("month") month: Int? = null,
        @Query("year") year: String? = null
    ): Response<STPaymentListRM>

    @AuthorizedStudent
    @GET("v1/student/payments/{id}")
    suspend fun getPaymentById(
        @Path("id") id: Int,
        @Query("studentId") studentId: Int
    ): Response<STPaymentRM>

}
