package com.parikshapro.library.data.remote.api.parts.subscription_pay

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.subscription_pay.dto.SubscriptionPayCreateOrderDto
import com.parikshapro.library.data.remote.api.parts.subscription_pay.dto.SubscriptionPayCreateOrderReqDto
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.subscription_pay.SubscriptionPayPaymentRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query


/**
 * Created by Niraj on 08-12-2025
 */
interface SubscriptionPayApiPoint {

    @Authorized
    @POST("order")
    suspend fun createOrder(
        @Body() createOrderDto: SubscriptionPayCreateOrderReqDto
    ): Response<SubscriptionPayCreateOrderDto>


    @Authorized
    @GET("check-status")
    suspend fun checkStatus(
        @Query("merchantOrderId") merchantOrderId: String,
    ): Response<SubscriptionPayPaymentRM>


}