package com.parikshapro.library.data.remote.api.branch.student.allocations

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.types.locker.LockerAllocationRM
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 27-08-2026
 */
class STLockerAllocationsApiPointDispatcher(
    private val real: STLockerAllocationsApiPoint,
    private val mock: STLockerAllocationsApiPoint,
    private val preferenceStorage: PreferenceStorage
) : STLockerAllocationsApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getLockerAllocationsByTenantId(tenantId: String): Response<List<LockerAllocationRM>> {
        return if (isMock()) mock.getLockerAllocationsByTenantId(tenantId) else real.getLockerAllocationsByTenantId(tenantId)
    }
}
