package com.parikshapro.library.data.remote.api.branch.owner.payments

import com.parikshapro.library.data.remote.api.branch.owner.payments.dto.OWPaymentRequestEdit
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

    suspend fun getAllRequests(
        kind: String? = null,
        status: String? = null,
        paymentType: String? = null,
        officeId: Int? = null
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getAllRequests(kind, status, paymentType, officeId) }
    }

    suspend fun getPendingRequests(
        kind: String? = null,
        paymentType: String? = null,
        officeId: Int? = null
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getPendingRequests(kind, paymentType, officeId) }
    }

    suspend fun getRequestById(id: Int, kind: String? = null) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getRequestById(id, kind) }
    }

    suspend fun approveRequest(
        id: Int,
        kind: String? = null,
        body: OWPaymentRequestEdit? = null
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.approveRequest(id, kind, body) }
    }

    suspend fun rejectRequest(id: Int, kind: String? = null) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.rejectRequest(id, kind) }
    }

    @Deprecated("Use getAllRequests with kind=REGISTRATION instead")
    suspend fun getRegistrationRequests() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getAllRequests(kind = "REGISTRATION") }
    }

    @Deprecated("Use getPendingRequests with kind=REGISTRATION instead")
    suspend fun getPendingRegistrationRequests() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getPendingRequests(kind = "REGISTRATION") }
    }

    @Deprecated("Use getRequestById with kind=REGISTRATION instead")
    suspend fun getRegistrationRequestById(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getRequestById(id, kind = "REGISTRATION") }
    }

    @Deprecated("Use approveRequest with kind=REGISTRATION instead")
    suspend fun approveRegistrationRequest(id: Int, body: OWPaymentRequestEdit? = null) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.approveRequest(id, kind = "REGISTRATION") }
    }

    @Deprecated("Use rejectRequest with kind=REGISTRATION instead")
    suspend fun rejectRegistrationRequest(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.rejectRequest(id, kind = "REGISTRATION") }
    }
}
