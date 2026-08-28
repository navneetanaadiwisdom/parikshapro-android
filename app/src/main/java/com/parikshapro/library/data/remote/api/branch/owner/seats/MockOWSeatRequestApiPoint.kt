package com.parikshapro.library.data.remote.api.branch.owner.seats

import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.students.OWSeatRequestRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 28-08-2026
 */
class MockOWSeatRequestApiPoint @Inject constructor() : OWSeatRequestApiPoint {

    private val mockRequests = mutableListOf(
        OWSeatRequestRM(
            id = 1,
            tenantId = "priya",
            studentId = 962,
            requestType = "BOOKING",
            status = "PENDING",
            requestedSeatNumber = 50,
            requestedShiftId = "665",
            requestedOfficeId = 96,
            createdDate = "2026-08-28T10:00:00.000+0000",
            student = DummyDataStudent.STUDENT
        ),
        OWSeatRequestRM(
            id = 2,
            tenantId = "priya",
            studentId = 962,
            requestType = "CHANGE",
            status = "PENDING",
            currentSeatNumber = 4,
            currentShiftId = "204",
            currentOfficeId = 92,
            requestedSeatNumber = 10,
            requestedShiftId = "205",
            requestedOfficeId = 92,
            createdDate = "2026-08-28T11:00:00.000+0000",
            student = DummyDataStudent.STUDENT
        ),
        OWSeatRequestRM(
            id = 3,
            tenantId = "priya",
            studentId = 962,
            requestType = "REMOVE",
            status = "PENDING",
            currentSeatNumber = 23,
            currentShiftId = "319",
            currentOfficeId = 96,
            createdDate = "2026-08-28T12:00:00.000+0000",
            student = DummyDataStudent.STUDENT
        )
    )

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
            val updated = request.copy(status = "APPROVED", updatedDate = "2026-08-28T13:00:00.000+0000")
            mockRequests.remove(request)
            Response.success(updated)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }

    override suspend fun rejectRequest(id: Int): Response<OWSeatRequestRM> {
        val request = mockRequests.find { it.id == id }
        return if (request != null) {
            val updated = request.copy(status = "REJECTED", updatedDate = "2026-08-28T13:00:00.000+0000")
            mockRequests.remove(request)
            Response.success(updated)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }
}
