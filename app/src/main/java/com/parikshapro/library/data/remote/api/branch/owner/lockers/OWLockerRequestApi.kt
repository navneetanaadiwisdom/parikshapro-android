package com.parikshapro.library.data.remote.api.branch.owner.lockers

import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 01-09-2026
 */
class OWLockerRequestApi @Inject constructor(
    private val apiPoint: OWLockerRequestApiPoint
) {

    suspend fun getPendingRequests(requestTypes: List<String>? = null) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getPendingRequests(requestTypes) }
    }

    suspend fun approveRequest(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.approveRequest(id) }
    }

    suspend fun rejectRequest(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.rejectRequest(id) }
    }

    suspend fun getRequestById(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getRequestById(id) }
    }
}
