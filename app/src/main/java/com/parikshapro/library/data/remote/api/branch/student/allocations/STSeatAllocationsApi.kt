package com.parikshapro.library.data.remote.api.branch.student.allocations

import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 27-08-2026
 */
class STSeatAllocationsApi @Inject constructor(
    private val apiPoint: STSeatAllocationsApiPoint
) {

    suspend fun getSeatAllocationsByTenantId(tenantId: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getSeatAllocationsByTenantId(tenantId) }
    }

    suspend fun changeRequest(body: Map<String, Any?>) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.changeRequest(body) }
    }

    suspend fun removeRequest(body: Map<String, Any?>) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.removeRequest(body) }
    }

}
