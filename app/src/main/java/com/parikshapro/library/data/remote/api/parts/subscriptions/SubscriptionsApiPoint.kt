package com.parikshapro.library.data.remote.api.parts.subscriptions

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.subscription_pay.dto.SubscriptionPayCreateOrderReqDto
import com.parikshapro.library.data.remote.api.parts.subscriptions.dto.ClientPaymentReqDto
import com.parikshapro.library.types.subscriptions.ClientPaymentRM
import com.parikshapro.library.types.subscriptions.ClientSubscriptionRM
import com.parikshapro.library.types.subscriptions.SubscriptionPackageRM
import com.parikshapro.library.types.tenants.TenantRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path


/**
 * Created by Niraj on 05-09-2025
 */
interface SubscriptionsApiPoint {

    @Authorized
    @GET("library/subscription/list")
    suspend fun packages(
    ): Response<List<SubscriptionPackageRM>>

    @Authorized
    @GET("library/client/subscription/bytenant/{tenantId}")
    suspend fun clientSubscription(
        @Path("tenantId") tenantId: String
    ): Response<ClientSubscriptionRM>


    @Authorized
    @POST("library/client/payment")
    suspend fun clientPayment(
        @Body() body: ClientPaymentReqDto
    ): Response<ClientPaymentRM>





}