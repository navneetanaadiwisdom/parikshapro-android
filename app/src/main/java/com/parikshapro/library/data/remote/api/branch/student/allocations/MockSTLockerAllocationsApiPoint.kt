package com.parikshapro.library.data.remote.api.branch.student.allocations

import com.parikshapro.library.data.dummy.branch.student.STDummyDataAllocation
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerRemoveDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerRequestDto
import com.parikshapro.library.types.branch.student.STLockerRequestRM
import com.parikshapro.library.types.locker.LockerAllocationRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 27-08-2026
 */
class MockSTLockerAllocationsApiPoint @Inject constructor() : STLockerAllocationsApiPoint {

    override suspend fun getLockerAllocationsByTenantId(tenantId: String): Response<List<LockerAllocationRM>> {
        val allocation = STDummyDataAllocation.LOCKER_184
        return Response.success(listOfNotNull(allocation))
    }

    override suspend fun bookRequest(body: STLockerRequestDto): Response<STLockerRequestRM> {
        val request = STLockerRequestRM(
            id = 102,
            tenantId = body.tenantId,
            studentId = body.studentId,
            requestType = "BOOKING",
            status = "PENDING",
            requestedLockerNumber = body.requestedLockerNumber,
            requestedOfficeId = body.requestedOfficeId,
            validFrom = body.validFrom,
            validTo = body.validTo,
            createdDate = "2026-09-01T12:00:00.000+0000"
        )
        return Response.success(request)
    }

    override suspend fun changeRequest(body: STLockerRequestDto): Response<STLockerRequestRM> {
        val request = STLockerRequestRM(
            id = 103,
            tenantId = body.tenantId,
            studentId = body.studentId,
            requestType = "CHANGE",
            status = "PENDING",
            requestedLockerNumber = body.requestedLockerNumber,
            requestedOfficeId = body.requestedOfficeId,
            validFrom = body.validFrom,
            validTo = body.validTo,
            createdDate = "2026-09-01T12:00:00.000+0000"
        )
        return Response.success(request)
    }

    override suspend fun removeRequest(body: STLockerRemoveDto): Response<STLockerRequestRM> {
        val request = STLockerRequestRM(
            id = 104,
            tenantId = body.tenantId,
            studentId = body.studentId,
            requestType = "REMOVE",
            status = "PENDING",
            createdDate = "2026-09-01T12:00:00.000+0000"
        )
        return Response.success(request)
    }
}
