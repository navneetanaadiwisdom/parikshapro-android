package com.parikshapro.library.data.remote.api.branch.owner.join_library

import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataSeatAllocation
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestRM
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestStatusRM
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

    override suspend fun approveRequest(joinLibraryId: Int, status: String): Response<OWJoinLibraryRequestStatusRM> {
        val request = mockRequests.find { it.id == joinLibraryId }
        return if (request != null) {
            mockRequests.remove(request)
            Response.success(
                OWJoinLibraryRequestStatusRM(
                    id = request.id,
                    userId = request.userId,
                    tenantId = request.tenantId,
                    status = status
                )
            )
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }

    override suspend fun rejectRequest(joinLibraryId: Int, status: String): Response<OWJoinLibraryRequestStatusRM> {
        val request = mockRequests.find { it.id == joinLibraryId }
        return if (request != null) {
            mockRequests.remove(request)
            Response.success(
                OWJoinLibraryRequestStatusRM(
                    id = request.id,
                    userId = request.userId,
                    tenantId = request.tenantId,
                    status = status
                )
            )
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }
}
