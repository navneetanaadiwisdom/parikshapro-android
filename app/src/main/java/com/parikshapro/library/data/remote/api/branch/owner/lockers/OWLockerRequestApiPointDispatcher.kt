package com.parikshapro.library.data.remote.api.branch.owner.lockers

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 01-09-2026
 */
class OWLockerRequestApiPointDispatcher(
    private val real: OWLockerRequestApiPoint,
    private val mock: OWLockerRequestApiPoint,
    private val preferenceStorage: PreferenceStorage
) : OWLockerRequestApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getPendingRequests(requestTypes: List<String>?): Response<List<OWLockerRequestRM>> {
        return if (isMock()) mock.getPendingRequests(requestTypes) else real.getPendingRequests(requestTypes)
    }

    override suspend fun approveRequest(id: Int): Response<OWLockerRequestRM> {
        return if (isMock()) mock.approveRequest(id) else real.approveRequest(id)
    }

    override suspend fun rejectRequest(id: Int): Response<OWLockerRequestRM> {
        return if (isMock()) mock.rejectRequest(id) else real.rejectRequest(id)
    }

    override suspend fun getRequestById(id: Int): Response<OWLockerRequestRM> {
        return if (isMock()) mock.getRequestById(id) else real.getRequestById(id)
    }
}
