package com.parikshapro.library.data.remote.api.branch.student.allocations

import com.parikshapro.library.data.dummy.branch.student.STDummyDataAllocation
import com.parikshapro.library.types.branch.student.STSeatRequestRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 27-08-2026
 */
class MockSTSeatAllocationsApiPoint @Inject constructor() : STSeatAllocationsApiPoint {

    override suspend fun getSeatAllocationsByTenantId(tenantId: String): Response<List<SeatAllocationRM>> {
        val allocation = STDummyDataAllocation.SEAT_2074
        return Response.success(listOfNotNull(allocation))
    }

    override suspend fun changeRequest(body: Map<String, Any?>): Response<STSeatRequestRM> {
        val request = STSeatRequestRM(
            id = 100,
            tenantId = body["tenantId"] as? String,
            studentId = body["studentId"] as? Int,
            requestType = "CHANGE",
            status = "PENDING",
            requestedSeatNumber = body["requestedSeatNumber"] as? Int,
            requestedShiftId = body["requestedShiftId"] as? String,
            requestedOfficeId = body["requestedOfficeId"] as? Int,
            validFrom = body["validFrom"] as? String,
            validTo = body["validTo"] as? String,
            createdDate = "2026-08-27T16:30:00.000+0000"
        )
        return Response.success(request)
    }

    override suspend fun removeRequest(body: Map<String, Any?>): Response<STSeatRequestRM> {
        val request = STSeatRequestRM(
            id = 101,
            tenantId = body["tenantId"] as? String,
            studentId = body["studentId"] as? Int,
            requestType = "REMOVE",
            status = "PENDING",
            createdDate = "2026-08-27T16:30:00.000+0000"
        )
        return Response.success(request)
    }
}
