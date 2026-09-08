package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.types.branch.student.STStudentPendingSeatPaymentRM
import retrofit2.Response
import retrofit2.http.GET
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
    ): Response<List<STStudentPendingSeatPaymentRM>>

}
