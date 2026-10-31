package com.parikshapro.library.data.remote.api.branch.student.allocations

import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerCancelDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerRemoveDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerRequestDto
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 27-08-2026
 */
class STLockerAllocationsApi @Inject constructor(
    private val apiPoint: STLockerAllocationsApiPoint
) {

    suspend fun getLockerAllocationsByTenantId(tenantId: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getLockerAllocationsByTenantId(tenantId) }
    }

    suspend fun book(body: STLockerRequestDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.bookRequest(body) }
    }

    suspend fun change(body: STLockerRequestDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.changeRequest(body) }
    }

    suspend fun remove(body: STLockerRemoveDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.removeRequest(body) }
    }

    suspend fun cancel(id: Int, body: STLockerCancelDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.cancelRequest(id, body) }
    }

}
