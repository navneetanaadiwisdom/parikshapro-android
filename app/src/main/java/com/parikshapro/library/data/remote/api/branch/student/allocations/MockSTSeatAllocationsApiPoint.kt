package com.parikshapro.library.data.remote.api.branch.student.allocations

import com.parikshapro.library.data.dummy.branch.student.STDummyDataAllocation
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatCancelDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatRemoveDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatRequestDto
import com.parikshapro.library.data.remote.api.branch.student.tenants.MockSTTenantsApiPoint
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

    override suspend fun bookRequest(body: STSeatRequestDto): Response<STSeatRequestRM> {
        val request = STSeatRequestRM(
            id = 99,
            tenantId = body.tenantId,
            studentId = body.studentId,
            requestType = "BOOKING",
            status = "PENDING",
            requestedSeatNumber = body.requestedSeatNumber,
            requestedShiftId = body.requestedShiftId,
            requestedOfficeId = body.requestedOfficeId,
            validFrom = body.validFrom,
            validTo = body.validTo,
            createdDate = "2026-08-31T12:00:00.000+0000"
        )
        return Response.success(request)
    }

    override suspend fun changeRequest(body: STSeatRequestDto): Response<STSeatRequestRM> {
        val request = STSeatRequestRM(
            id = 100,
            tenantId = body.tenantId,
            studentId = body.studentId,
            requestType = "CHANGE",
            status = "PENDING",
            requestedSeatNumber = body.requestedSeatNumber,
            requestedShiftId = body.requestedShiftId,
            requestedOfficeId = body.requestedOfficeId,
            validFrom = body.validFrom,
            validTo = body.validTo,
            createdDate = "2026-08-27T16:30:00.000+0000"
        )
        return Response.success(request)
    }

    override suspend fun removeRequest(body: STSeatRemoveDto): Response<STSeatRequestRM> {
        val request = STSeatRequestRM(
            id = 101,
            tenantId = body.tenantId,
            studentId = body.studentId,
            requestType = "REMOVE",
            status = "PENDING",
            createdDate = "2026-08-27T16:30:00.000+0000"
        )
        return Response.success(request)
    }

    override suspend fun cancelRequest(id: Int, body: STSeatCancelDto): Response<STSeatRequestRM> {
        MockSTTenantsApiPoint.removePendingSeatRequest(body.tenantId, id)
        val request = STSeatRequestRM(
            id = id,
            tenantId = body.tenantId,
            studentId = body.studentId,
            requestType = "BOOKING",
            status = "CANCELLED",
            createdDate = "2026-10-17T04:30:00.000+0000",
            updatedDate = "2026-10-17T05:00:00.000+0000"
        )
        return Response.success(request)
    }
}
