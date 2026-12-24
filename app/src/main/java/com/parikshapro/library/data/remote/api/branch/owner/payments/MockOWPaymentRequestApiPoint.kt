package com.parikshapro.library.data.remote.api.branch.owner.payments

import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataPaymentRequest
import com.parikshapro.library.data.remote.api.branch.owner.payments.dto.OWPaymentRequestEdit
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM
import okhttp3.ResponseBody.Companion.toResponseBody
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 21-09-2026
 */
class MockOWPaymentRequestApiPoint @Inject constructor() : OWPaymentRequestApiPoint {

    private val mockRequests = OWDummyDataPaymentRequest.PAYMENT_REQUESTS.toMutableList()

    override suspend fun getAllRequests(
        kind: String?,
        status: String?,
        paymentType: String?,
        officeId: Int?
    ): Response<List<OWPaymentRequestRM>> {
        var filtered = mockRequests.toList()
        if (kind != null) filtered = filtered.filter { it.kind.equals(kind, ignoreCase = true) }
        if (status != null) filtered = filtered.filter { it.status.equals(status, ignoreCase = true) }
        if (paymentType != null) filtered = filtered.filter { it.paymentType.equals(paymentType, ignoreCase = true) }
        if (officeId != null) filtered = filtered.filter { it.officeId == null || it.officeId == officeId }
        return Response.success(filtered)
    }

    override suspend fun getPendingRequests(
        kind: String?,
        paymentType: String?,
        officeId: Int?
    ): Response<List<OWPaymentRequestRM>> {
        var filtered = mockRequests.filter { it.status == "PENDING" }
        if (kind != null) filtered = filtered.filter { it.kind.equals(kind, ignoreCase = true) }
        if (paymentType != null) filtered = filtered.filter { it.paymentType.equals(paymentType, ignoreCase = true) }
        if (officeId != null) filtered = filtered.filter { it.officeId == null || it.officeId == officeId }
        return Response.success(filtered)
    }

    override suspend fun getRequestById(id: Int, kind: String?): Response<OWPaymentRequestRM> {
        val request = mockRequests.find { it.id == id && (kind == null || it.kind.equals(kind, ignoreCase = true)) }
        return if (request != null) {
            Response.success(request)
        } else {
            Response.error(404, "Not Found".toResponseBody(null))
        }
    }

    override suspend fun approveRequest(
        id: Int,
        kind: String?,
        body: OWPaymentRequestEdit?
    ): Response<OWPaymentRequestRM> {
        val index = mockRequests.indexOfFirst { it.id == id && (kind == null || it.kind.equals(kind, ignoreCase = true)) }
        return if (index != -1) {
            val current = mockRequests[index]
            val updated = current.copy(
                status = "APPROVED",
                validFrom = body?.validFrom ?: current.validFrom,
                validTo = body?.validTo ?: current.validTo,
            )
            mockRequests[index] = updated
            Response.success(updated)
        } else {
            Response.error(404, "Not Found".toResponseBody(null))
        }
    }

    override suspend fun rejectRequest(id: Int, kind: String?): Response<OWPaymentRequestRM> {
        val index = mockRequests.indexOfFirst { it.id == id && (kind == null || it.kind.equals(kind, ignoreCase = true)) }
        return if (index != -1) {
            val updated = mockRequests[index].copy(status = "REJECTED")
            mockRequests[index] = updated
            Response.success(updated)
        } else {
            Response.error(404, "Not Found".toResponseBody(null))
        }
    }

    @Deprecated("Use getAllRequests with kind=REGISTRATION instead")
    override suspend fun getRegistrationRequests(): Response<List<OWPaymentRequestRM>> {
        return getAllRequests(kind = "REGISTRATION")
    }

    @Deprecated("Use getPendingRequests with kind=REGISTRATION instead")
    override suspend fun getPendingRegistrationRequests(): Response<List<OWPaymentRequestRM>> {
        return getPendingRequests(kind = "REGISTRATION")
    }

    @Deprecated("Use getRequestById with kind=REGISTRATION instead")
    override suspend fun getRegistrationRequestById(id: Int): Response<OWPaymentRequestRM> {
        return getRequestById(id, kind = "REGISTRATION")
    }

    @Deprecated("Use approveRequest with kind=REGISTRATION instead")
    override suspend fun approveRegistrationRequest(
        id: Int,
        body: OWPaymentRequestEdit?
    ): Response<OWPaymentRequestRM> {
        return approveRequest(id, kind = "REGISTRATION", body = null)
    }

    @Deprecated("Use rejectRequest with kind=REGISTRATION instead")
    override suspend fun rejectRegistrationRequest(id: Int): Response<OWPaymentRequestRM> {
        return rejectRequest(id, kind = "REGISTRATION")
    }
}
