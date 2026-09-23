package com.parikshapro.library.data.remote.api.branch.owner.payments

import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataPaymentRequest
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 21-09-2026
 */
class MockOWPaymentRequestApiPoint @Inject constructor() : OWPaymentRequestApiPoint {

    private val mockRequests = OWDummyDataPaymentRequest.PAYMENT_REQUESTS.toMutableList()

    override suspend fun getPendingRequests(kind: String?, paymentType: String?): Response<List<OWPaymentRequestRM>> {
        var filtered = mockRequests.toList()
        if (kind != null) filtered = filtered.filter { it.kind == kind }
        if (paymentType != null) filtered = filtered.filter { it.paymentType == paymentType }
        return Response.success(filtered)
    }

    override suspend fun getRequestById(id: Int, kind: String?): Response<OWPaymentRequestRM> {
        val request = mockRequests.find { it.id == id && (kind == null || it.kind == kind) }
        return if (request != null) {
            Response.success(request)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }

    override suspend fun approveRequest(id: Int, kind: String?): Response<OWPaymentRequestRM> {
        val index = mockRequests.indexOfFirst { it.id == id && (kind == null || it.kind == kind) }
        return if (index != -1) {
            val updated = mockRequests[index].copy(status = "APPROVED")
            mockRequests.removeAt(index)
            Response.success(updated)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }

    override suspend fun rejectRequest(id: Int, kind: String?): Response<OWPaymentRequestRM> {
        val index = mockRequests.indexOfFirst { it.id == id && (kind == null || it.kind == kind) }
        return if (index != -1) {
            val updated = mockRequests[index].copy(status = "REJECTED")
            mockRequests.removeAt(index)
            Response.success(updated)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }
}
