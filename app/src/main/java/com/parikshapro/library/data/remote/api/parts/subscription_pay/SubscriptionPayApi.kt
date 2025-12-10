package com.parikshapro.library.data.remote.api.parts.subscription_pay

import com.parikshapro.library.data.remote.api.parts.subscription_pay.dto.SubscriptionPayCreateOrderReqDto
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 10-12-2025
 */
class SubscriptionPayApi @Inject constructor(
    val apiPoint: SubscriptionPayApiPoint,
) {

    suspend fun createOrder(createOrderReqDto: SubscriptionPayCreateOrderReqDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.createOrder(createOrderReqDto) }
    }

    suspend fun checkStatus(merchantOrderId: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.checkStatus(merchantOrderId) }
    }

}