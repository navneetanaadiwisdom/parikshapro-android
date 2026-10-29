package com.parikshapro.library.data.remote.api.branch.student.users

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj on 29-10-2026
 */
class STUsersApiPointDispatcher(
    private val real: STUsersApiPoint,
    private val mock: STUsersApiPoint,
    private val preferenceStorage: PreferenceStorage
) : STUsersApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun changePassword(oldPassword: String, newPassword: String): Response<Boolean> {
        return if (isMock()) mock.changePassword(oldPassword, newPassword) else real.changePassword(oldPassword, newPassword)
    }
}
