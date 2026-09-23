package com.parikshapro.library.data.remote.api.branch.owner.lockers

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataLockerAllocation
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 01-09-2026
 */
class MockOWLockerRequestApiPoint @Inject constructor() : OWLockerRequestApiPoint {

    private val mockRequests = OWDummyDataLockerAllocation.LOCKER_REQUESTS.toMutableList()

    override suspend fun getPendingRequests(requestTypes: List<String>?): Response<List<OWLockerRequestRM>> {
        val filtered = if (requestTypes.isNullOrEmpty()) {
            mockRequests
        } else {
            mockRequests.filter { it.requestType in requestTypes }
        }
        return Response.success(filtered.toList())
    }

    override suspend fun approveRequest(id: Int): Response<OWLockerRequestRM> {
        val request = mockRequests.find { it.id == id }
        return if (request != null) {
            val updated = request.copy(status = DataConstants.SeatAllocationRequest.STATUS_APPROVED, updatedDate = "2026-09-01T13:00:00.000+0000")
            mockRequests.remove(request)
            Response.success(updated)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }

    override suspend fun rejectRequest(id: Int): Response<OWLockerRequestRM> {
        val request = mockRequests.find { it.id == id }
        return if (request != null) {
            val updated = request.copy(status = DataConstants.SeatAllocationRequest.STATUS_REJECTED, updatedDate = "2026-09-01T13:00:00.000+0000")
            mockRequests.remove(request)
            Response.success(updated)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }

    override suspend fun getRequestById(id: Int): Response<OWLockerRequestRM> {
        val request = mockRequests.find { it.id == id }
            ?: OWLockerRequestRM(
                id = id,
                tenantId = "demolib",
                studentId = 2619,
                requestType = "CHANGE",
                status = "PENDING",
                currentLockerNumber = 18,
                currentOfficeId = 4,
                requestedLockerNumber = 19,
                requestedOfficeId = 4,
                student = DummyDataStudent.STUDENT
            )
        return Response.success(request)
    }
}
