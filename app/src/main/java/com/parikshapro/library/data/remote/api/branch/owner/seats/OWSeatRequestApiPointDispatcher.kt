package com.parikshapro.library.data.remote.api.branch.owner.seats

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 28-08-2026
 */
class OWSeatRequestApiPointDispatcher(
    private val real: OWSeatRequestApiPoint,
    private val mock: OWSeatRequestApiPoint,
    private val preferenceStorage: PreferenceStorage
) : OWSeatRequestApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getPendingRequests(requestTypes: List<String>?): Response<List<OWSeatRequestRM>> {
        return if (isMock()) mock.getPendingRequests(requestTypes) else real.getPendingRequests(requestTypes)
    }

    override suspend fun approveRequest(id: Int): Response<OWSeatRequestRM> {
        return if (isMock()) mock.approveRequest(id) else real.approveRequest(id)
    }

    override suspend fun rejectRequest(id: Int): Response<OWSeatRequestRM> {
        return if (isMock()) mock.rejectRequest(id) else real.rejectRequest(id)
    }

    override suspend fun getRequestById(id: Int): Response<OWSeatRequestRM> {
        return if (isMock()) mock.getRequestById(id) else real.getRequestById(id)
    }
}
