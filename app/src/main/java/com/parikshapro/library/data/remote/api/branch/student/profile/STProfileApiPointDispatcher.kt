package com.parikshapro.library.data.remote.api.branch.student.profile

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.types.branch.student.STProfileRM
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 16-09-2026
 */
class STProfileApiPointDispatcher(
    private val real: STProfileApiPoint,
    private val mock: STProfileApiPoint,
    private val preferenceStorage: PreferenceStorage
) : STProfileApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getProfile(): Response<STProfileRM> {
        return if (isMock()) mock.getProfile() else real.getProfile()
    }

    override suspend fun updateProfile(profile: STProfileRM): Response<STProfileRM> {
        return if (isMock()) mock.updateProfile(profile) else real.updateProfile(profile)
    }
}
