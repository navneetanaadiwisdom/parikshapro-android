package com.parikshapro.library.data.remote.api.branch.owner.join_library

import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.students.OWJoinLibraryRequestRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 26-08-2026
 */
class MockOWJoinLibraryApiPoint @Inject constructor() : OWJoinLibraryApiPoint {

    private val mockRequests = mutableListOf(
        OWJoinLibraryRequestRM(
            id = 1,
            userId = 1459,
            tenantId = "priya",
            status = "PENDING",
            student = DummyDataStudent.STUDENT.copy(
                firstName = "Sonu",
                lastName = "Nigam",
                emailId = "nigam@gmail.com",
                contact = "8581816866"
            )
        ),
        OWJoinLibraryRequestRM(
            id = 2,
            userId = 1460,
            tenantId = "priya",
            status = "PENDING",
            student = DummyDataStudent.STUDENT.copy(
                firstName = "Jitendra",
                lastName = "",
                emailId = "nigam@gmail.com",
                contact = "8581816866"
            )
        ),
        OWJoinLibraryRequestRM(
            id = 3,
            userId = 1461,
            tenantId = "priya",
            status = "PENDING",
            student = DummyDataStudent.STUDENT.copy(
                firstName = "Rama",
                lastName = "Gopi",
                emailId = "rama@gmail.com",
                contact = "9281816866"
            )
        ),
        OWJoinLibraryRequestRM(
            id = 4,
            userId = 1462,
            tenantId = "priya",
            status = "PENDING",
            student = DummyDataStudent.STUDENT.copy(
                firstName = "Ramesh",
                lastName = "",
                emailId = "rameshg@gmail.com",
                contact = "7681816866"
            )
        )
    )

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
