package com.parikshapro.library.data.remote.api.branch.owner.join_library

import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 26-08-2026
 */
class OWJoinLibraryApi @Inject constructor(
    private val apiPoint: OWJoinLibraryApiPoint
) {

    suspend fun getPendingRequests() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getPendingRequests() }
    }

    suspend fun approveRequest(joinLibraryId: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.approveRequest(joinLibraryId) }
    }

    suspend fun rejectRequest(joinLibraryId: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.rejectRequest(joinLibraryId) }
    }
}
