package com.parikshapro.library.data.remote.api.parts.payments

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.payments.dto.PaymentGetAllDto
import com.parikshapro.library.data.remote.api.parts.payments.dto.PaymentGetAllQueryDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentGetAllDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentGetAllQueryDto
import com.parikshapro.library.types.payments.PaymentRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path


/**
 * Created by Niraj on 14/07/2025
 */
interface PaymentsApiPoint {


    @Authorized
    @GET("library/payment/last/{studentId}")
    suspend fun lastByStudentId(
        @Path("studentId") studentId: Int
    ): Response<PaymentRM>



    @Authorized
    @POST("library/payment/search")
    suspend fun searchAll(

        @Body() body: PaymentGetAllQueryDto,

        ): Response<PaymentGetAllDto>



}