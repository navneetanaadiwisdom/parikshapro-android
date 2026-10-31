package com.parikshapro.library.data.remote.api.branch.student.allocations

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatCancelDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatRemoveDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatRequestDto
import com.parikshapro.library.types.branch.student.STSeatRequestRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 27-08-2026
 */
class STSeatAllocationsApiPointDispatcher(
    private val real: STSeatAllocationsApiPoint,
    private val mock: STSeatAllocationsApiPoint,
    private val preferenceStorage: PreferenceStorage
) : STSeatAllocationsApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getSeatAllocationsByTenantId(tenantId: String): Response<List<SeatAllocationRM>> {
        return if (isMock()) mock.getSeatAllocationsByTenantId(tenantId) else real.getSeatAllocationsByTenantId(tenantId)
    }

    override suspend fun bookRequest(body: STSeatRequestDto): Response<STSeatRequestRM> {
        return if (isMock()) mock.bookRequest(body) else real.bookRequest(body)
    }

    override suspend fun changeRequest(body: STSeatRequestDto): Response<STSeatRequestRM> {
        return if (isMock()) mock.changeRequest(body) else real.changeRequest(body)
    }

    override suspend fun removeRequest(body: STSeatRemoveDto): Response<STSeatRequestRM> {
        return if (isMock()) mock.removeRequest(body) else real.removeRequest(body)
    }

    override suspend fun cancelRequest(id: Int, body: STSeatCancelDto): Response<STSeatRequestRM> {
        return if (isMock()) mock.cancelRequest(id, body) else real.cancelRequest(id, body)
    }

}
