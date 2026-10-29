package com.parikshapro.library.data.remote.api.branch.owner.join_library

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestRM
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestStatusRM
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 26-08-2026
 */
class OWJoinLibraryApiPointDispatcher(
    private val real: OWJoinLibraryApiPoint,
    private val mock: OWJoinLibraryApiPoint,
    private val preferenceStorage: PreferenceStorage
) : OWJoinLibraryApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getPendingRequests(): Response<List<OWJoinLibraryRequestRM>> {
        return if (isMock()) mock.getPendingRequests() else real.getPendingRequests()
    }

    override suspend fun approveRequest(joinLibraryId: Int, status: String): Response<OWJoinLibraryRequestStatusRM> {
        return if (isMock()) {
            mock.approveRequest(joinLibraryId, status)
        } else {
            real.approveRequest(joinLibraryId, status)
        }
    }

    override suspend fun rejectRequest(joinLibraryId: Int, status: String): Response<OWJoinLibraryRequestStatusRM> {
        return if (isMock()) {
            mock.rejectRequest(joinLibraryId, status)
        } else {
            real.rejectRequest(joinLibraryId, status)
        }
    }
}
