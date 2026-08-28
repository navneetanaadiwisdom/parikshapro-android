package com.parikshapro.library.data.remote.api.branch.student.allocations

import com.parikshapro.library.data.dummy.branch.student.STDummyDataAllocation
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
}
