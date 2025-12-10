package com.parikshapro.library.data.remote.api.parts.subscriptions

import com.parikshapro.library.data.remote.api.parts.subscriptions.dto.ClientPaymentReqDto
import com.parikshapro.library.data.remote.api.parts.tenants.TenantsApiPoint
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 05-09-2025
 */
class SubscriptionsApi  @Inject constructor(
    val apiPoint: SubscriptionsApiPoint,
) {

    suspend fun packages() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.packages() }
    }

    suspend fun clientSubscription(tenantId: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.clientSubscription(tenantId) }
    }

    suspend fun clientPayment(reqDto: ClientPaymentReqDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.clientPayment(reqDto) }
    }


}