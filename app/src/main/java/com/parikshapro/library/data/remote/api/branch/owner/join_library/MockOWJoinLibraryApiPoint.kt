package com.parikshapro.library.data.remote.api.branch.owner.join_library

import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataSeatAllocation
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 26-08-2026
 */
class MockOWJoinLibraryApiPoint @Inject constructor() : OWJoinLibraryApiPoint {

    private val mockRequests = OWDummyDataSeatAllocation.JOIN_REQUESTS.toMutableList()

    override suspend fun getPendingRequests(): Response<List<OWJoinLibraryRequestRM>> {
        return Response.success(mockRequests.toList())
    }

    override suspend fun approveRequest(joinLibraryId: Int, status: String): Response<OWJoinLibraryRequestRM> {
        val request = mockRequests.find { it.id == joinLibraryId }
        return if (request != null) {
            val updated = request.copy(status = "APPROVED")
            mockRequests.remove(request)
            Response.success(updated)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }

    override suspend fun rejectRequest(joinLibraryId: Int, status: String): Response<OWJoinLibraryRequestRM> {
        val request = mockRequests.find { it.id == joinLibraryId }
        return if (request != null) {
            val updated = request.copy(status = "REJECTED")
            mockRequests.remove(request)
            Response.success(updated)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }
}
