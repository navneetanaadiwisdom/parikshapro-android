package com.parikshapro.library.data.remote.api.branch.student.allocations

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

}
