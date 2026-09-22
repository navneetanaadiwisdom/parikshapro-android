package com.parikshapro.library.data.remote.api.branch.owner.payments

import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 21-09-2026
 */
class OWPaymentRequestApi @Inject constructor(
    private val apiPoint: OWPaymentRequestApiPoint
) {

    suspend fun getPendingRequests(kind: String? = null, paymentType: String? = null) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getPendingRequests(kind, paymentType) }
    }

    suspend fun getRequestById(id: Int, kind: String? = null) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getRequestById(id, kind) }
    }

    suspend fun approveRequest(id: Int, kind: String? = null) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.approveRequest(id, kind) }
    }

    suspend fun rejectRequest(id: Int, kind: String? = null) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.rejectRequest(id, kind) }
    }
}
