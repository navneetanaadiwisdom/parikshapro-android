package com.parikshapro.library.data.remote.api.parts.subscriptions

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.types.subscriptions.ClientSubscriptionRM
import com.parikshapro.library.types.subscriptions.SubscriptionPackageRM
import com.parikshapro.library.types.tenants.TenantRM
import retrofit2.Response
import retrofit2.http.GET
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





}