package com.parikshapro.library.data.remote.api.branch.owner.seats

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataSeatAllocation
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 28-08-2026
 */
class MockOWSeatRequestApiPoint @Inject constructor() : OWSeatRequestApiPoint {

    private val mockRequests = OWDummyDataSeatAllocation.SEAT_REQUESTS.toMutableList()

    override suspend fun getPendingRequests(requestTypes: List<String>?): Response<List<OWSeatRequestRM>> {
        val filtered = if (requestTypes.isNullOrEmpty()) {
            mockRequests
        } else {
            mockRequests.filter { it.requestType in requestTypes }
        }
        return Response.success(filtered.toList())
    }

    override suspend fun approveRequest(id: Int): Response<OWSeatRequestRM> {
        val request = mockRequests.find { it.id == id }
        return if (request != null) {
            val updated = request.copy(status = DataConstants.SeatAllocationRequest.STATUS_APPROVED, updatedDate = "2026-08-28T13:00:00.000+0000")
            mockRequests.remove(request)
            Response.success(updated)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }

    override suspend fun rejectRequest(id: Int): Response<OWSeatRequestRM> {
        val request = mockRequests.find { it.id == id }
        return if (request != null) {
            val updated = request.copy(status = DataConstants.SeatAllocationRequest.STATUS_REJECTED, updatedDate = "2026-08-28T13:00:00.000+0000")
            mockRequests.remove(request)
            Response.success(updated)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }

    override suspend fun getRequestById(id: Int): Response<OWSeatRequestRM> {
        val request = mockRequests.find { it.id == id }
            ?: OWSeatRequestRM(
                id = id,
                tenantId = "demolib",
                studentId = 2619,
                requestType = "CHANGE",
                status = "PENDING",
                currentSeatNumber = 23,
                currentOfficeId = 4,
                requestedSeatNumber = 12,
                requestedOfficeId = 4,
                student = DummyDataStudent.STUDENT
            )
        return Response.success(request)
    }
}
